package service;

import model.Alumno;
import model.Nota;
import repository.AlumnoRepository;

import java.util.List;

public class AlumnoService {

    private final AlumnoRepository repository;

    public AlumnoService(AlumnoRepository repository) {
        this.repository = repository;
    }

    public void guardar(Alumno alumno) {
        repository.guardar(alumno);
    }

    public List<Alumno> listarTodos() {
        return repository.listarTodos();
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        return repository.buscarPorNombre(nombre);
    }

    public void cargarDatosIniciales() {
        if (!repository.listarTodos().isEmpty()) {
            return;
        }

        Alumno ana = new Alumno("Ana");
        ana.addNota(new Nota("Matemáticas", 9.0));
        ana.addNota(new Nota("Historia", 8.5));
        ana.addNota(new Nota("Programación", 9.5));

        Alumno luis = new Alumno("Luis");
        luis.addNota(new Nota("Matemáticas", 6.5));
        luis.addNota(new Nota("Historia", 7.0));

        Alumno marta = new Alumno("Marta");
        marta.addNota(new Nota("Programación", 10.0));
        marta.addNota(new Nota("Inglés", 8.0));

        Alumno carlos = new Alumno("Carlos");
        carlos.addNota(new Nota("Historia", 5.5));
        carlos.addNota(new Nota("Inglés", 7.5));
        carlos.addNota(new Nota("Programación", 8.0));

        guardar(ana);
        guardar(luis);
        guardar(marta);
        guardar(carlos);
    }
}