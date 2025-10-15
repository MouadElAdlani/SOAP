package service;


import entities.Student;
import enumes.Genre;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;
@WebService(serviceName = "serviceWeb")
public class EtudiantWebService {
        @WebMethod(operationName = "listStudents")
        public List<Student>listEtudiants(){
            return List.of(
                    new Student(1,"Ait el haj","Zakaria", Genre.Homme),
                    new Student(2 ,"Talbany","Nizar", Genre.Femme),
                    new Student(3 ,"El adlani","Mouad", Genre.Homme)
            );
        }
    }

