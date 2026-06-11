package com.its.studenti.service.serviceimpl;

import com.its.studenti.entity.Studente;
import com.its.studenti.service.StudenteService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudenteServiceimpl implements StudenteService {

    private List<Studente> studenti = new ArrayList<>();

    public StudenteServiceimpl(){
        Studente studente = new Studente();
        studente.setId(1);
        studente.setNome("Antonio");
        studente.setCorso("Spring-boot");
        studenti.add(studente);

        Studente studente2 = new Studente();
        studente2.setId(2);
        studente2.setNome("Franco");
        studente2.setCorso("Spring-boot");
        studenti.add(studente2);

        Studente studente3 = new Studente();
        studente3.setId(3);
        studente3.setNome("Maria");
        studente3.setCorso("Spring-boot");
        studenti.add(studente3);
    }

    @Override
    public List<Studente> getAll() {
        return studenti;
    }

    @Override
    public String create(Studente studente) {
        String msg = "";
        if (studente!=null);
        if (studente.getNome()!=null && studente.getCorso() != null && studente.getId()>0){
            studenti.add(studente);
            msg = "Studente registrato con successo";
        }
for(Studente studenteLista : studenti){
    if(studente.getId() == studenteLista.getId()){
        msg = "Impossibile registrare 2 studenti con lo stesso id";
        break;
     }

         else {
        msg = "impossbile registrare studente";

}
}
         return msg;
    }
}
