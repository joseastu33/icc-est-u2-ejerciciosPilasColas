package app.utils;
import java.util.ArrayDeque;

public class QueuePalindrome {
    public boolean isPalindrome(String texto){
        //modelo: radar = [r, a, d, a, r]
        //conversion de todo a minuscula
        texto = texto.toLowerCase();
        ArrayDeque<Character> cola = new ArrayDeque<>(); //pila
        //orden invertido
        for(int i = texto.length()-1; i >= 0 ; i--){
            char letra = texto.charAt(i);
            cola.add(letra); //se usan metodos de pila
        }
        for(int i = 0; i < texto.length(); i++){
            char caractOrigin = texto.charAt(i);
            char caractInv = cola.poll();
            if(caractOrigin != caractInv){
                return false;
            }
        }
        return true;
    }
}