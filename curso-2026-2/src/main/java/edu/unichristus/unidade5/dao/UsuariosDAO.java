package edu.unichristus.unidade5.dao;

import com.mysql.cj.xdevapi.PreparableStatement;
import edu.unichristus.unidade5.jdbc.ConnectionDB;
import edu.unichristus.unidade5.model.Usuarios;

import java.sql.*;

public class UsuariosDAO {
    private Connection conn;
    public UsuariosDAO() {
        try {
            this.conn = new ConnectionDB().getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // adicionar usuarios
    public void addUsuarios(Usuarios usuarios) {
        String query = "INSERT INTO usuarios(nome, email, endereco, dataentrada) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, usuarios.getNome());
            pstmt.setString(2, usuarios.getEmail());
            pstmt.setString(3, usuarios.getEndereco());
            pstmt.setDate(4, usuarios.getDataEntrada());
            int linhasAfetadas = pstmt.executeUpdate();
            System.out.println("Quantidade de linhas afetadas: " + linhasAfetadas);
            pstmt.close();
        }catch(SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    public void mostrarTodosUsuarios() {
        String query = "SELECT * FROM usuarios";
        try{
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()) {
                System.out.println("ID: " + rs.getLong("id"));
                System.out.println("Nome: " + rs.getString("nome"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Endereço: " + rs.getString("endereco"));
                System.out.println("Data: " + rs.getDate("dataEntrada"));
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deletarUsuario(long id) {
        String query = "DELETE FROM usuarios WHERE id = ?";
        PreparedStatement pstmt;
        try {
            pstmt = conn.prepareStatement(query);
            pstmt.setLong(1, id);
            int linhasAfetadas = pstmt.executeUpdate();
            System.out.println("Quantidade de linhas afetadas = " + linhasAfetadas);
            pstmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizarUsuario(Usuarios usuarios, long id) {
        String query = "UPDATE usuarios SET nome = ?, email = ?, endereco = ? WHERE id = ?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, usuarios.getNome());
            pstmt.setString(2, usuarios.getEmail());
            pstmt.setString(3, usuarios.getEndereco());
            pstmt.setLong(4, id);
            int linhasAfetadas = pstmt.executeUpdate();
            System.out.println("Quantidade de linhas afetadas: " + linhasAfetadas);
            pstmt.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
