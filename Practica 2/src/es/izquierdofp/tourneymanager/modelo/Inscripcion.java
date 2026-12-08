package es.izquierdofp.tourneymanager.modelo;

/**
 *
 * @author 2DAM
 */
public class Inscripcion {

    protected int id;
    protected int equipoId;
    protected int torneoId;
    protected Integer posicion; 
    
    public Inscripcion(int id, int equipoId, int torneoId, Integer posicion) {
        this.id = id;
        this.equipoId = equipoId;
        this.torneoId = torneoId;
        this.posicion = posicion;
    }

    public Inscripcion(int equipoId, int torneoId, Integer posicion) {
        this.equipoId = equipoId;
        this.torneoId = torneoId;
        this.posicion = posicion;
    }

    public Inscripcion() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEquipoId() {
        return equipoId;
    }

    public void setEquipoId(int equipoId) {
        this.equipoId = equipoId;
    }

    public int getTorneoId() {
        return torneoId;
    }

    public void setTorneoId(int torneoId) {
        this.torneoId = torneoId;
    }

    public Integer getPosicion() {
        return posicion;
    }

    public void setPosicion(Integer posicion) {
        this.posicion = posicion;
    }

    @Override
    public String toString() {
        return "Inscripcion{" + "id=" + id + ", equipoId=" + equipoId + ", torneoId=" + torneoId + ", posicion=" + posicion + '}';
    }
}