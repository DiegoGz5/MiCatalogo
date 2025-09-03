import java.util.ArrayList;

public class Catalogo
{
    // instance variables - replace the example below with your own
    private ArrayList<Pelicula> peliculas;
    /**
     * Constructor for objects of class Catalogo
     */
    public Catalogo()
    {
        peliculas=new ArrayList<>();
    }

  
    public void agregarPelicula(Pelicula pelicula)
    {
       peliculas.add(pelicula);
    }
    
    public String getPeliculas() {
        String info = "";
        for (Pelicula p : peliculas) {
            info += p.getInformacion() + "\n\n";
        }
        
        return info;
        }
        public String buscarPeliculaPorTitulo(String titulo) {
    for (int i = 0; i < peliculas.size(); i++) {
        Pelicula p = peliculas.get(i);
        
        if (p.getTitulo().equals(titulo)) {  
            return p.getInformacion(); 
        }
    }
    
    return "No se encontró la película.";
}

public String toString() {
    String info = "";
    
    for (Pelicula p : peliculas) {
        info += p.getInformacion() + "\n\n"; 
    }
    
    return info;
}
        
}
    

