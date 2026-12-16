package com.senai.cantina.cantina.config;

import com.senai.cantina.cantina.exception.AcessoNegadoException;
import com.senai.cantina.cantina.model.Pedido;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class ControleAcesso {

    public void verificarAcesso(Pedido pedido, Authentication authentication) {
        if (possuiPermissao(authentication, "ROLE_FUNCIONARIO")
                || possuiPermissao(authentication, "ROLE_GERENTE")) {
            return;
        }

        String emailPedido = pedido.getUsuario().getEmail();

        if (!emailPedido.equalsIgnoreCase(authentication.getName())) {
            throw new AcessoNegadoException(
                    "Você não possui permissão para acessar este pedido."
            );
        }
    }

    public boolean possuiPermissao(Authentication authentication, String permissao) {
        return authentication.getAuthorities()
                .stream()
                .anyMatch(autoridade -> autoridade.getAuthority().equals(permissao));
    }
}