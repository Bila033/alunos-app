package com.biopark.alunos.service;

import com.biopark.alunos.model.Aluno;
import com.biopark.alunos.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public Aluno salvar(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }

    public List<Aluno> listarAtivos() {
        return alunoRepository.findAll().stream()
                .filter(Aluno::getAtivo)
                .toList();
    }

    public List<Aluno> listarInativos() {
        return alunoRepository.findAll().stream()
                .filter(a -> !a.getAtivo())
                .toList();
    }

    public Optional<Aluno> buscarPorId(Long id) {
        return alunoRepository.findById(id);
    }

    public void excluir(Long id) {
        alunoRepository.deleteById(id);
    }

    public void alternarStatus(Long id) {
        alunoRepository.findById(id).ifPresent(aluno -> {
            aluno.setAtivo(!aluno.getAtivo());
            alunoRepository.save(aluno);
        });
    }

    public boolean emailJaCadastrado(String email, Long idAtual) {
        Long id = idAtual != null ? idAtual : -1L;
        return alunoRepository.existsByEmailAndIdNot(email, id);
    }
}
