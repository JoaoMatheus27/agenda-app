package com.joaomatheus.agenda.servico;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Serviços", description = "Cadastro e gestão dos serviços oferecidos")
@RestController 
@RequestMapping("/servicos") 

public class ServicoController {
    private final ServicoService servicoService;

    public ServicoController(ServicoService servicoService){
        this.servicoService = servicoService;
    }

    @Operation(summary = "Lista os serviços ativos")
    @GetMapping 
    public List<ServicoResponse> listar(){
        return servicoService.listar();
    }

    @Operation(summary = "Cria um serviço")
    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED)
    public ServicoResponse criar(@RequestBody @Valid  ServicoRequest servicoRequest){
        return servicoService.criar(servicoRequest); 
    }
    
    @Operation(summary = "Busca um serviço pelo id")
    @GetMapping("/{id}")
    public ServicoResponse buscarPorId(@PathVariable Long id){
        return servicoService.buscarPorId(id);
    }

    @Operation(summary = "Atualiza um serviço")
    @PutMapping("/{id}")
    public ServicoResponse atualizar(@PathVariable Long id, @RequestBody @Valid  ServicoRequest servicoRequest){
        return servicoService.atualizar(id, servicoRequest);
    }

    @Operation(summary = "Desativa um serviço")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desativar(@PathVariable Long id){
        servicoService.desativar(id);
    }

}