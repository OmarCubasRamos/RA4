package hotelreservasra2.observer;

import java.util.ArrayList;
import java.util.List;

public class ReservaSubject implements Subject {

    private final List<Observer> observers;


    public ReservaSubject() {
        observers = new ArrayList<>();
    }


    @Override
    public void agregarObserver(Observer observer) {

        observers.add(observer);

    }


    @Override
    public void eliminarObserver(Observer observer) {

        observers.remove(observer);

    }


    @Override
    public void notificarObservers(String mensaje) {

        for (Observer observer : observers) {

            observer.actualizar(mensaje);

        }

    }

}