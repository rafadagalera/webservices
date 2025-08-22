package br.com.fiap3espa;

import br.com.fiap3espa.stub_classes.NumberConversionSoapType;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;

public class Application {
    public static void main(String[] args) throws MalformedURLException {
        final String WSDL = "https://www.dataaccess.com/webservicesserver/NumberConversion.wso?WSDL";
        final String target = "http://www.dataaccess.com/webservicesserver/";
        final String name = "NumberConversion";

        URL url = new URL(WSDL);
        QName qname = new QName(target,name);
        Service service = Service.create(url,qname);

        NumberConversionSoapType numberConversion = service.getPort(NumberConversionSoapType.class);
        String converterNumber = numberConversion.numberToWords(BigInteger.valueOf(8932));
        System.out.println(converterNumber);

    }
}
