package parcial_2.clases;

import java.util.ArrayList;

public class PropuestaReunion {

    private DiaSemana diaSemana;
    private MomentoDia momentoDia;
    private ArrayList<Amigo> anotados;

    public PropuestaReunion(DiaSemana d, MomentoDia m) {
        this.diaSemana = d;
        this.momentoDia = m;
        this.anotados = new ArrayList<>();
    }

    public ResultadoOperacion anotarAmigo(Amigo a) {
        if (!anotados.contains(a)) {
            anotados.add(a);
            return ResultadoOperacion.OPERACION_OK;
        }
        return ResultadoOperacion.AMIGO_YA_EXISTENTE;
    }

    public ResultadoOperacion borrarAmigo(Amigo a) {
        if (anotados.contains(a)) {
            anotados.remove(a);
            return ResultadoOperacion.OPERACION_OK;
        }
        return ResultadoOperacion.AMIGO_NO_EXISTENTE;
    }

    public boolean estaAnotado(Amigo a) {
        return anotados.contains(a);
    }

    public boolean mismaPropuesta(DiaSemana d, MomentoDia m) {
        return this.diaSemana == d && this.momentoDia == m;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }

    public MomentoDia getMomentoDia() {
        return momentoDia;
    }

    public boolean sinAnotados() {
        return anotados.isEmpty();
    }
}