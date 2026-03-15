package com.biopark.alunos.controller;

import com.biopark.alunos.model.Aluno;
import com.biopark.alunos.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String filtro, Model model) {
        var todos    = alunoService.listarTodos();
        var ativos   = alunoService.listarAtivos();
        var inativos = alunoService.listarInativos();

        if ("ativos".equals(filtro)) {
            model.addAttribute("alunos", ativos);
        } else if ("inativos".equals(filtro)) {
            model.addAttribute("alunos", inativos);
        } else {
            model.addAttribute("alunos", todos);
        }

        model.addAttribute("filtroAtivo", filtro != null ? filtro : "todos");
        model.addAttribute("totalAlunos",   todos.size());
        model.addAttribute("totalAtivos",   ativos.size());
        model.addAttribute("totalInativos", inativos.size());

        return "alunos/lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("aluno", new Aluno());
        return "alunos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editarFormulario(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return alunoService.buscarPorId(id)
                .map(aluno -> {
                    model.addAttribute("aluno", aluno);
                    return "alunos/formulario";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("mensagemErro", "Aluno não encontrado!");
                    return "redirect:/alunos";
                });
    }

    @PostMapping("/salvar")
    public String salvar(@Valid Aluno aluno, BindingResult result,
                         RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            return "alunos/formulario";
        }

        if (alunoService.emailJaCadastrado(aluno.getEmail(), aluno.getId())) {
            result.rejectValue("email", "email.duplicado", "Este e-mail já está cadastrado.");
            return "alunos/formulario";
        }

        boolean isNovo = aluno.getId() == null;

        if (!isNovo) {
            alunoService.buscarPorId(aluno.getId()).ifPresent(existente -> {
                aluno.setDataCadastro(existente.getDataCadastro());
            });
        }

        alunoService.salvar(aluno);

        String mensagem = isNovo ? "Aluno cadastrado com sucesso!" : "Aluno atualizado com sucesso!";
        redirectAttributes.addFlashAttribute("mensagem", mensagem);
        return "redirect:/alunos";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        alunoService.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Aluno excluído com sucesso!");
        return "redirect:/alunos";
    }

    @GetMapping("/status/{id}")
    public String alternarStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        alunoService.alternarStatus(id);
        redirectAttributes.addFlashAttribute("mensagem", "Status do aluno atualizado!");
        return "redirect:/alunos";
    }

    @GetMapping("/detalhes/{id}")
    public String detalhes(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return alunoService.buscarPorId(id)
                .map(aluno -> {
                    model.addAttribute("aluno", aluno);
                    return "alunos/detalhes";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("mensagemErro", "Aluno não encontrado!");
                    return "redirect:/alunos";
                });
    }
}
