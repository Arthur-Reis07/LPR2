package br.edu.ifsp.cubatao.lpii.academia.dao;

import br.edu.ifsp.cubatao.lpii.academia.model.AlunoAcademia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Data Access Object (DAO) para persistência de AlunoAcademia no banco de dados.
 */
public class AlunoAcademiaDAO {

    public void incluir(AlunoAcademia aluno) throws SQLException {
        String sql = "INSERT INTO tbalunos (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.setFloat(3, aluno.getPeso());
            stmt.setFloat(4, aluno.getAltura());
            stmt.setString(5, aluno.getObjetivo());

            stmt.executeUpdate();
        }
    }
}
