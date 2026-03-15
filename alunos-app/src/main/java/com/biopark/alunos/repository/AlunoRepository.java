package com.biopark.alunos.repository;

import com.biopark.alunos.model.Aluno;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;

@Repository
public class AlunoRepository {

    private final Map<Long, Aluno> alunos = new LinkedHashMap<>();
    private Long nextId = 1L;

    public AlunoRepository() {
        save(new Aluno("Ana Paula Ferreira", "ana.paula@email.com", "Engenharia de Software", LocalDate.of(2002, 4, 15)));
        save(new Aluno("Bruno Costa Lima", "bruno.lima@email.com", "Ciência da Computação", LocalDate.of(2001, 8, 22)));
        save(new Aluno("Carla Mendes", "carla.mendes@email.com", "Sistemas de Informação", LocalDate.of(2003, 1, 10)));

        // Deixar um inativo para demonstrar o filtro
        Aluno inativo = new Aluno("Diego Souza", "diego.souza@email.com", "Análise e Desenvolvimento", LocalDate.of(2000, 11, 5));
        inativo.setAtivo(false);
        save(inativo);
    }

    public Aluno save(Aluno aluno) {
        if (aluno.getId() == null) {
            aluno.setId(nextId++);
        }
        alunos.put(aluno.getId(), aluno);
        return aluno;
    }

    public List<Aluno> findAll() {
        return new ArrayList<>(alunos.values());
    }

    public Optional<Aluno> findById(Long id) {
        return Optional.ofNullable(alunos.get(id));
    }

    public void deleteById(Long id) {
        alunos.remove(id);
    }

    public boolean existsByEmailAndIdNot(String email, Long id) {
        return alunos.values().stream()
                .anyMatch(a -> a.getEmail().equalsIgnoreCase(email) && !a.getId().equals(id));
    }
}
