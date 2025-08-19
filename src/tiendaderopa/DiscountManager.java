package tiendaderopa;

public class DiscountManager {
    /*Esta es la clase encargada de aplicar el descuento*/
    //Creo una instancia estática y privada de clase Singleton
    private static DiscountManager instance;

    //Se crea un constructo vacío para usarlo cuando sea necesario
    private DiscountManager() {
        System.out.println("Se ha creado una instancia para gestionar el descuento");
    }

    /*Método estático para y público que es el punto de acceso global para obtener una instancia única
    * La primera vez que se llama a la instancia la va a crear y la segunda vez utilizará la instancia
    * que se ha creado*/
    public static DiscountManager getInstance(){
        if (instance==null){
            instance= new DiscountManager();
        }
        return instance;
    }

    public double aplicacionDescuento(double precio, double porcentaje){
        if (porcentaje<0|| porcentaje >100){
            throw new IllegalArgumentException("El porcentaje de descuento debe ser de 0 a 100 no superior");
        }
        return precio - (precio*porcentaje);
    }
    
}
