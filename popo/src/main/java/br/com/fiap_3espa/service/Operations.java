package br.com.fiap_3espa.service;

import com.oracle.xmlns.webservices.jaxws_databinding.SoapBindingStyle;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

@WebService
// linha necessária quando consumir de outra linguagem de programação
@SOAPBinding(style = SOAPBinding.Style.RPC)
public interface Operations {
    @WebMethod
    String displayName();

    @WebMethod
    String displaySymbol();

    @WebMethod
    double calculate(double a, double b);

    @WebMethod
    String displayMessage(double a, double b);

}
