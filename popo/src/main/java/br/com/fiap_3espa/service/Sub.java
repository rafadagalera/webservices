package br.com.fiap_3espa.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap_3espa.service.Operations")
public class Sub implements Operations {
    @Override
    public String displayName() {
        return "SUBTRAÇÃO";
    }

    @Override
    public String displaySymbol() {
        return "-";
    }

    @Override
    public double calculate(double a, double b) {
        return a-b;
    }

    @Override
    public String displayMessage(double a, double b) {
        return "O resultado da " + displayName() + " (" + a + " " + displaySymbol() + " " + b + ") é: " + calculate(a,b) + "!";
    }
}
