package com.finance.traker.controller;

import com.finance.traker.dto.UserResponse;
import com.finance.traker.dto.UserUpdate;
import com.finance.traker.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }
    @GetMapping("/me")
    public ResponseEntity<UserResponse> perfil(){
        return ResponseEntity.ok(userService.obtenerUsuario());
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponse> actualizar(@RequestBody UserUpdate userUpdate){
        return ResponseEntity.ok(userService.actualizarUsuario(userUpdate));
    }
    @DeleteMapping("/me")
    public ResponseEntity<String> eliminar(){
        userService.eliminarUsuario();
        return ResponseEntity.ok("Cuenta eliminada correctamente");
    }
}
