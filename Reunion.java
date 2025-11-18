package parcial_2.clases;

import java.util.ArrayList;

public class Reunion {

    private String motivo;
    private ArrayList<Amigo> amigos;
    private ArrayList<PropuestaReunion> propuestasExistentes;

    public Reunion(String motivo) {
        this.setMotivo(motivo);
        this.amigos = new ArrayList<>();	
        this.propuestasExistentes = new ArrayList<>();
    }

    public ResultadoOperacion anotarAmigo(String nombre, String domicilio) {
        if (buscarAmigo(nombre) != null)
            return ResultadoOperacion.AMIGO_YA_EXISTENTE;
        Amigo a = new Amigo(nombre, domicilio);
        amigos.add(a);
        return ResultadoOperacion.OPERACION_OK;
    }

    public Amigo buscarAmigo(String nombre) {
        for (Amigo a : amigos)
            if (a.mismoNombre(nombre))
                return a;
        return null;
    }

    public PropuestaReunion buscarPropuesta(DiaSemana d, MomentoDia m) {
        for (PropuestaReunion p : propuestasExistentes)
            if (p.mismaPropuesta(d, m))
                return p;
        return null;
    }

    public ResultadoOperacion crearPropuesta(String dia, String momento) {
        DiaSemana d = DiaSemana.valueOf(dia);
        MomentoDia m = MomentoDia.valueOf(momento);
        if (buscarPropuesta(d, m) != null)
            return ResultadoOperacion.PROPUESTA_YA_EXISTENTE;
        PropuestaReunion p = new PropuestaReunion(d, m);
        propuestasExistentes.add(p);
        return ResultadoOperacion.OPERACION_OK;
    }

    public ResultadoOperacion unirAPropuesta(DiaSemana d, MomentoDia m, String nombreAmigo) {
        Amigo a = buscarAmigo(nombreAmigo);
        if (a == null)
            return ResultadoOperacion.AMIGO_NO_EXISTENTE;

        PropuestaReunion p = buscarPropuesta(d, m);
        if (p == null)
            return ResultadoOperacion.PROPUESTA_NO_EXISTENTE;

        p.anotarAmigo(a);
        return ResultadoOperacion.OPERACION_OK;
    }

    public ResultadoOperacion unirAPropuesta(String dia, String momento, String nombreAmigo) {
        return unirAPropuesta(DiaSemana.valueOf(dia), MomentoDia.valueOf(momento), nombreAmigo);
    }

    public ResultadoOperacion bajarDePropuesta(Amigo a, DiaSemana d, MomentoDia m) {
        PropuestaReunion p = buscarPropuesta(d, m);
        if (p == null)
            return ResultadoOperacion.PROPUESTA_NO_EXISTENTE;

        p.borrarAmigo(a);

        if (p.sinAnotados())
            propuestasExistentes.remove(p);

        return ResultadoOperacion.OPERACION_OK;
    }

    public ResultadoOperacion bajarDePropuesta(String nombre, DiaSemana d, MomentoDia m) {
        Amigo a = buscarAmigo(nombre);
        if (a == null)
            return ResultadoOperacion.AMIGO_NO_EXISTENTE;
        return bajarDePropuesta(a, d, m);
    }

    public void listarAmigos() {
        for (Amigo a : amigos)
            System.out.println(a.getNombre());
    }

    public void listarPropuestas() {
        for (PropuestaReunion p : propuestasExistentes)
            System.out.println(p);
    }

    public void listarAmigosFaltantes() {
        for (Amigo a : amigos) {
            boolean estaEnAlgo = false;
            for (PropuestaReunion p : propuestasExistentes)
                if (p.estaAnotado(a))
                    estaEnAlgo = true;
            if (!estaEnAlgo)
                System.out.println(a.getNombre());
        }
    }

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
}