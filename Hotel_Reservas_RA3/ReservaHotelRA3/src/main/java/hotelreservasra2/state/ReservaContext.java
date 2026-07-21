package hotelreservasra2.state;

public class ReservaContext {

    private EstadoReserva estado;


    public ReservaContext() {
        this.estado = new PendienteState();
    }


    public void cambiarEstado(EstadoReserva nuevoEstado) {

        this.estado = nuevoEstado;

    }


    public String obtenerEstado() {

        return estado.getNombre();

    }


    public EstadoReserva getEstado() {

        return estado;

    }

}
