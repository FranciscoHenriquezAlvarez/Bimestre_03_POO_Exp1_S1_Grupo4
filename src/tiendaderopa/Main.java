package tiendaderopa;

import java.text.NumberFormat;

public class Main {
    
    public static void main(String[] args) {
        /*Aquí voy a llamar dos veces a la instancia para este ejercicio, las razones son las siguientes:
        * 1- la primera va a crear una instancia que está inexistente (null) y la segúnda vez va a utilizar
        * la instancia que se creó.
        * 2- la segunda es para demostrar que se está utilizando la misma instancia mediante el uso de
        * un hashCode que si bien es cierto no se pide en el ejercicio, permite demostrar que se está
        * usando la misma instancia, esto quiere decir que los dos metodos apuntan al mismo objeto*/

        System.out.println("Llamando a la primera ☝ instancia");
        DiscountManager gestor1 = DiscountManager.getInstance();

        System.out.println("\nLlamando a la segunda ✌ instancia");
        DiscountManager gestor2 = DiscountManager.getInstance();

        /*Aquí aplicaremos un verificador para saber si las instancias han sido creadas de
        * forma correcta y si estas son iguales, ya que si es así van a tener el mísmo código*/
        // El resultado esperado es 'true' si el patrón está bien implementado.

        System.out.println("\n¿Las dos instancias son la misma? " + (gestor1 == gestor2));
        System.out.println("Hash de gestor1: " + gestor1.hashCode());
        System.out.println("Hash de gestor2: " + gestor2.hashCode());

        /*Aplicaré una única instancia para aplicar el descuento gracias a Singleton
        * el primer ejemplo entregará el valor original mediante una variable al igual que el
        * porcentaje de descuento.
        * El segundo ejemplo se entregarán los valores de forma directa*/
        double precioOriginal = 100.0;
        double descuentoAplicado1 = 0.15;
        double descuentoAplicado2 = 0.10;
        NumberFormat porcentaje = NumberFormat.getPercentInstance();
        NumberFormat valor = NumberFormat.getCurrencyInstance();
        double precioConDescuento = gestor1.aplicacionDescuento(precioOriginal, descuentoAplicado1);
        System.out.println("\nvalor del producto : " + valor.format(precioOriginal));
        System.out.println("Precio con " + porcentaje.format(descuentoAplicado1)+" de descuento: " + valor.format(precioConDescuento));

        // También podemos usar la segunda referencia (que es la misma instancia).
        double precioConDescuento2 = gestor2.aplicacionDescuento(precioOriginal, descuentoAplicado2);
        System.out.println("valor del segúndo producto: "+ valor.format(precioOriginal));
        System.out.println("Precio con "+ porcentaje.format(descuentoAplicado2)+" de descuento: " + valor.format(precioConDescuento2));


    }
    
}
