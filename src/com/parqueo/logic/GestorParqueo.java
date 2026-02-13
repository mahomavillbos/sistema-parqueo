package com.parqueo.logic;

import com.parqueo.model.Ticket;
import java.util.ArrayList;
import java.time.Duration;
import java.time.LocalDateTime;

public class GestorParqueo {
    
    private final int CAPACIDAD = 10; // Límite de tu parking
    private ArrayList<Ticket> listaTickets = new ArrayList<>();
    private final double TARIFA_HORA = 2.00;
    
    public void registrarIngresoDirecto(Ticket nuevoTicket) {
        listaTickets.add(nuevoTicket);
    }
    
    public Ticket obtenerTicketPorCodigo(String codigo) {
    for (Ticket t : listaTickets) {
        if (t.getCodigoOperacion().equalsIgnoreCase(codigo)) {
            return t;
        }
    }
    return null;
}
    
    // Modificamos el cálculo de cobro para que reciba el objeto Ticket directamente
public double calcularCobroTicket(Ticket t) {
    long minutos = java.time.Duration.between(t.getHoraIngreso(), java.time.LocalDateTime.now()).toMinutes();
    
    // Ejemplo: $1.00 cada 30 min.
    if (minutos <= 1) return 0.0; // Gracia
    double fracciones = Math.ceil(minutos / 30.0); 
    return fracciones * 1.50; 
}
//CALCULAR COBRO 
public double calcularCobro(String placa) {
    for (Ticket t : listaTickets) {
        if (t.getPlaca().equalsIgnoreCase(placa)) {
            long minutos = Duration.between(t.getHoraIngreso(), LocalDateTime.now()).toMinutes();
            
            // Lógica: Mínimo cobramos 1 hora, o fraccionamos
            if (minutos <= 15) return 0.0; // Tiempo de gracia inicial
            
            double horas = Math.ceil(minutos / 60.0); // Redondea hacia arriba
            return horas * TARIFA_HORA;
        }
    }
    return -1; // No se encontró el vehículo
}

public boolean procesarSalida(String placa) {
    // Busca el ticket, lo elimina de la lista y libera el espacio
    return listaTickets.removeIf(t -> t.getPlaca().equalsIgnoreCase(placa));
}

    public boolean hayEspacio() {
        return listaTickets.size() < CAPACIDAD;
    }

    public void registrarIngreso(String placa) {
        if (hayEspacio()) {
            listaTickets.add(new Ticket(placa));
        }
    }
    
    public int getEspaciosDisponibles() {
        return CAPACIDAD - listaTickets.size();
    }
}