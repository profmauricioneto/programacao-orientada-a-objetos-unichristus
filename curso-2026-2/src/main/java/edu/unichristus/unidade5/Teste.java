package edu.unichristus.unidade5;


import edu.unichristus.unidade5.dao.UsuariosDAO;
import edu.unichristus.unidade5.model.Usuarios;

import java.sql.Date;

public class Teste {
    public static void main(String[] args) {
        Usuarios user1 = new Usuarios();
        user1.setNome("mauricio neto");
        user1.setEmail("mauricio@email.com");
        user1.setEndereco("Rua blablabla, 1234 - blaaaa");
        user1.setDataEntrada(new Date(2026));

        UsuariosDAO userDAO = new UsuariosDAO();
//        userDAO.addUsuarios(user1);
//        userDAO.mostrarTodosUsuarios();
//        userDAO.deletarUsuario(1);

        Usuarios user2 = new Usuarios();
        user2.setNome("Mauricio Moreira Neto");
        user2.setEmail("mauricio.moreira@email.com");
        user2.setEndereco("rua nãoteinteressa, 123 - algumcanto");
        userDAO.atualizarUsuario(user2, 2);

        userDAO.mostrarTodosUsuarios();
    }
}
