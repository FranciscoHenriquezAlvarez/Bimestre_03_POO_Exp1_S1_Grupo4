package tiendaderopa;

public class Singleton {
    
    private static Singleton instance;

    //Constructor privado para evitar instancias directas
    private Singleton(){
    }

    public static Singleton getInstance() {
        if (instance==null){
            instance = new Singleton();
        }
        return instance;
    }
    
}
