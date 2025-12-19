package com.finance.traker.service;

import com.finance.traker.dto.AccountRequest;
import com.finance.traker.dto.AccountResponse;
import com.finance.traker.dto.RegisterRequest;
import com.finance.traker.entity.Account;
import com.finance.traker.entity.User;
import com.finance.traker.entity.enums.AccountType;
import com.finance.traker.exception.DuplicateResourceException;
import com.finance.traker.exception.IllegalOperationException;
import com.finance.traker.exception.ResourceNotFoundException;
import com.finance.traker.exception.UnauthorizedActionException;
import com.finance.traker.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    public AccountService (AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    private AccountResponse mapToResponse(Account account){
        return new AccountResponse(
                account.getId(),
                account.getName(),
                account.getAccountType(),
                account.getBalance(),
                account.getCreatedAt()
        );
    }

    //crear cuenta
    @Transactional
    public AccountResponse createAccount(AccountRequest request, User user){
        //nombre duplicado no va
        if(accountRepository.existsByNameAndUserId(request.getName(), user.getId())){
            throw new DuplicateResourceException("Ya tienes una cuenta con ese nombre");
        }
        Account account = new Account(
                request.getName(),
                request.getAccountType(),
                request.getBalance(),
                user
        );
        accountRepository.save(account);
        return mapToResponse(account);

    }

    //listar cuentas
    @Transactional(readOnly = true)
    public List<AccountResponse> listAccount(User user){
        return accountRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //Actualizar cuentas
    @Transactional
    public Optional<AccountResponse> updateAccount(Long id, AccountRequest request, User user){
        Account account = accountRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Cuenta no encontrada"));

        //validar propiedad
        if(!account.getUser().getId().equals(user.getId())){
            throw new UnauthorizedActionException("No puedes modificar una cuenta que no te pertence");

        }
        //validar la duplicidad
        if(request.getName()!=null && !request.getName().equals(account.getName())){
            if(accountRepository.existsByNameAndUserId(request.getName(),user.getId())){
                throw new DuplicateResourceException("Ya tienes una cuenta con ese nombre");
            }
            account.setName(request.getName());
        }
        if(request.getAccountType()!=null){
            account.setAccountType(request.getAccountType());
        }
        if(request.getBalance()!=null){
            account.setBalance(request.getBalance());
        }
        accountRepository.save(account);
        return Optional.of(mapToResponse(account));

    }

    //eliminar cuenta
    @Transactional
    public boolean deleteAccount(Long id, User user){
        Account account = accountRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Cuenta no encontrada"));
        //validar la propiedad
        if(!account.getUser().getId().equals(user.getId())){
            throw new UnauthorizedActionException("No puedes eliminar una cuenta que no te pertenece");

        }
        //validar cuenta 0
        if(account.getBalance()!=null && account.getBalance().compareTo(BigDecimal.ZERO)!=0){
            throw new IllegalOperationException("No se puede eliminar una cuenta con slado distinto de 0");
        }

        accountRepository.delete(account);
        return true;
    }
}
