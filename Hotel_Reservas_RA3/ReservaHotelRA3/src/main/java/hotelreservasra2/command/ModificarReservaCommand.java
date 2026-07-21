package hotelreservasra2.command;

public class ModificarReservaCommand implements Command {


    @Override
    public void ejecutar() {

        System.out.println("Reserva modificada.");

    }


    @Override
    public void deshacer() {

        System.out.println("Modificacion revertida.");

    }

}