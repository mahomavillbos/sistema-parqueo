package com.parqueo.model;

import java.time.LocalDateTime;
import java.util.Random;

public class Ticket {
    private String placa;
    private LocalDateTime horaIngreso;
    private String codigoOperacion;
    private boolean pagado;
    
    public Ticket(String placa) {
        this.placa = placa;
        this.horaIngreso = LocalDateTime.now();
        this.codigoOperacion = generarCodigoAleatorio(); // Genera el código de 5 caracteres
        this.pagado = false;
    }
    
    // Lógica para generar código de 5 caracteres (letras y números)
    private String generarCodigoAleatorio() {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        Random rnd = new Random();
        while (sb.length() < 5) {
            int index = (int) (rnd.nextFloat() * caracteres.length());
            sb.append(caracteres.charAt(index));
        }
        return sb.toString();
    }
    
    // Getters
    public String getPlaca() { return placa; }
    public LocalDateTime getHoraIngreso() { return horaIngreso; }
    public String getCodigoOperacion() { return codigoOperacion; }
    public boolean isPagado() { return pagado; }
    public void setPagado(boolean pagado) { this.pagado = pagado; }


}