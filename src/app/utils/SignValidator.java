package app.utils;
import java.util.ArrayDeque;

public class SignValidator {
    public boolean isValid(String s) {
        //"{()}";
        char[] sChArr = s.toCharArray(); //['{', '(', ')', '}']
        ArrayDeque<Integer> pila = new ArrayDeque<>();
 
        for(int i = 0; i < sChArr.length; i++){
            int codigoAscii = (int) sChArr[i]; //como debe ser cualquier simbolo, los codigos ASCII facilitan saber si estan antes o despues
            if (codigoAscii == 40 || codigoAscii == 91 || codigoAscii == 123){//son los codigos de simbolos de apertura
                pila.push(codigoAscii);
            }
            else if (codigoAscii == 41 || codigoAscii == 93 || codigoAscii == 125){ //son los codigos de simbolos de cierre
                if(pila.isEmpty()) 
                    return false;
                int apert = pila.pop(); //sacar los del último
                int diff = codigoAscii-apert;
                if(!(diff > 0 && diff <= 2)){
                    return false;
                }
            }
        }
        return pila.isEmpty();
    }
}
