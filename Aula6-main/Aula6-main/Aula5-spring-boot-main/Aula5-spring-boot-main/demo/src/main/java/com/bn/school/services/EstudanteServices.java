package com.bn.school.services;

import com.bn.school.models.EstudanteModel;
import com.bn.school.repositories.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudanteServices {

    @Autowired
    private EstudanteRepository estudanteRepository;

    public List<EstudanteModel> findAll(){
        return estudanteRepository.findAll();
    }

    public EstudanteModel criarEstudante(EstudanteModel estudanteModel){
        return estudanteRepository.save(estudanteModel);
    }

    public void deletarEstudante(Long id) {
        estudanteRepository.deleteById(id);
    }

    public EstudanteModel buscarPorId(Long id){
        return estudanteRepository.findById(id).get();
    }

    public EstudanteModel atualizarEstudante(Long id, EstudanteModel estudanteModel){
        EstudanteModel newEstudanteModel = estudanteRepository.findById(id).get();
        newEstudanteModel.setNome(estudanteModel.getNome());
        return estudanteRepository.save(estudanteModel);
    }
}