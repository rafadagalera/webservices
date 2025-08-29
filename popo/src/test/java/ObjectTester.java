import br.com.fiap_3espa.service.Mult;
import br.com.fiap_3espa.service.Sum;

public class ObjectTester {
    public static void main(String[] args) {
        Sum soma = new Sum();
        System.out.println(soma.displayMessage(9,27));
        System.out.println(soma.displayName());
        System.out.println(soma.calculate(2,99));
        System.out.println(soma.displaySymbol());
        Mult mult = new Mult();
        System.out.println(mult.calculate(11,2));
    }
}
