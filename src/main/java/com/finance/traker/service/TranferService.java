package com.finance.traker.service;

import com.finance.traker.dto.TranferRequest;
import com.finance.traker.dto.TranferResponse;
import com.finance.traker.entity.Account;
import com.finance.traker.entity.Transaction;
import com.finance.traker.entity.User;
import com.finance.traker.entity.Transfer;
import com.finance.traker.exception.InsufficientBalanceException;
import com.finance.traker.exception.ResourceNotFoundException;
import com.finance.traker.exception.SameAccountTransferException;
import com.finance.traker.exception.UnauthorizedActionException;
import com.finance.traker.repository.AccountRepository;
import com.finance.traker.repository.TranferRepository;
import com.finance.traker.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TranferService {
    private final TranferRepository tranferRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TranferService(TranferRepository tranferRepository, AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.tranferRepository = tranferRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public TranferResponse makeTranfer(User user, TranferRequest request){
        Account source = accountRepository.findById(request.getSourceAccountId())
                .orElseThrow(()->new ResourceNotFoundException("Cuenta origen no encontrada"));
        Account destination = accountRepository.findById(request.getDestinationAccountId())
                .orElseThrow(()-> new ResourceNotFoundException("Cuenta destino no encontrada"));

        //validar que ambas cuentas pertenezcan al mismo usuario
        if(!source.getUser().getId().equals(user.getId()) || !destination.getUser().getId().equals(user.getId())){
            throw new UnauthorizedActionException("Las cuentas no pertenecen al usuario actual");
        }

        // no permitir la tranferencia a la misma cuenta
        if(source.getId().equals(destination.getId())){
            throw new SameAccountTransferException("No se puede tranferir entre la misma cuenta");
        }


        //monto positivo
        BigDecimal amount = request.getAmount();
        if(amount == null || amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("El monto debe ser mayor que cero");
        }

        //fondos suficientes
        if(source.getBalance().compareTo(amount)<0){
            throw new InsufficientBalanceException(("No tienes fondos suficientes "));
        }

        //actualizar balances
        source.setBalance(source.getBalance().subtract(amount));
        destination.setBalance(destination.getBalance().add(amount));

        accountRepository.save(source);
        accountRepository.save(destination);

        //registrar transaccion
        Transaction outgoing  = Transaction.transfer(
                request.getAmount().negate(),
                "Tranferencia a: " + destination.getName(),
                source,
                user
        );
        Transaction incoming = Transaction.transfer(
                request.getAmount(),
                "Tranferencia desde: " + source.getName(),
                destination,
                user
        );


        //registrar tranferencia
        transactionRepository.save(outgoing);
        transactionRepository.save(incoming);

        //tranferencia global
        Transfer transfer = new Transfer();
        transfer.setSourceAccount(source);
        transfer.setDestinationAccount(destination);
        transfer.setAmount(request.getAmount());
        transfer.setCreatedAt(LocalDateTime.now());
        tranferRepository.save(transfer);

        return new TranferResponse(
                transfer.getId(),
                source.getName(),
                destination.getName(),
                transfer.getAmount(),
                transfer.getCreatedAt()
        );

    }
}
