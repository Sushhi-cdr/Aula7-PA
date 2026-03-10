package com.bn.school.controllers;

import com.bn.school.models.EstudanteModel;
import com.bn.school.services.EstudanteServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController // Controlador
@RequestMapping("/estudantes") // Mapear
public class EstudanteController {

    @Autowired
    private EstudanteServices estudanteServices;

    @GetMapping
    public ResponseEntity<List<EstudanteModel> > findAll(){
        List<EstudanteModel> requeste = estudanteServices.findAll();
        return ResponseEntity.ok().body(requeste);
    }

    @PostMapping
    public ResponseEntity<EstudanteModel> criarPessoa(@RequestBody EstudanteModel estudanteModel){
    EstudanteModel requeste = estudanteServices.criarEstudante(estudanteModel);
    URI uri = ServletUriComponentsBuilder.fromCurrentRequest().
            path("/{id}").buildAndExpand().toUri();
        return ResponseEntity.created(uri).body(requeste);
}
    @DeleteMapping("/{id}") //URL basicamente
    public ResponseEntity<?> deletar(@PathVariable Long id){
        estudanteServices.deletarEstudante(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public EstudanteModel buscarId(@PathVariable Long id){
        return estudanteServices.buscarPorId(id);
    }
}

