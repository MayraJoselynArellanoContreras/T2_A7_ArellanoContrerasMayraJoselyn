import java.util.ArrayList;

public class RegistroAspirantes {

    private ArrayList<Aspirante> listaAspirantes;
    
    public RegistroAspirantes(){
        listaAspirantes = new ArrayList<Aspirante>();
    }

    public ArrayList<Aspirante> getListarAspirantes() {
        return listaAspirantes;
    }


    private int generarFolio() {
        if (listaAspirantes.isEmpty()) {
  
            return 1;
        } else {

            Aspirante ultimoAspirante = listaAspirantes.get(listaAspirantes.size() - 1);
            return ultimoAspirante.getFolio() + 1;
        }
    }

    public void agregarAspirante(Aspirante aspirante){

        int nuevoFolio = generarFolio();
        aspirante.setFolio(nuevoFolio);
        listaAspirantes.add(aspirante);
        System.out.println("Aspirante registrado con folio: " + nuevoFolio);
    }
    

    public void agregarAspirante(String nombre, String primerAp, String segundoAp, byte edad, 
                                String direccion, String telefonos, String redesSociales, 
                                String carrerasInteres, String escuelaDeProcedencia, String bachillerato) {
        int nuevoFolio = generarFolio();
        Aspirante aspirante = new Aspirante(nuevoFolio, nombre, primerAp, segundoAp, edad, 
                                          direccion, telefonos, redesSociales, 
                                          carrerasInteres, escuelaDeProcedencia, bachillerato);
        listaAspirantes.add(aspirante);
        System.out.println("Aspirante registrado con folio: " + nuevoFolio);
    }
    
   
    public Aspirante buscarPorFolio(int folio) {
        for (Aspirante aspirante : listaAspirantes) {
            if (aspirante.getFolio() == folio) {
                return aspirante;
            }
        }
        return null; 
    }
    
    public void mostrarAspirantePorFolio(int folio) {
        Aspirante aspirante = buscarPorFolio(folio);
        if (aspirante != null) {
            System.out.println("Aspirante encontrado:");
            System.out.println(aspirante);
        } else {
            System.out.println("No se encontró aspirante con folio: " + folio);
        }
    }
    
    public void mostrarListaAspirantes() {
        if (listaAspirantes.isEmpty()) {
            System.out.println("No hay aspirantes registrados.");
            return;
        }
        
        //forma 3 - FOREACH
        System.out.println("\nFORMA 3 - FOREACH");
        System.out.println("=================================");
        int cont = 1;
        for (Aspirante aspirante : listaAspirantes) {
            System.out.printf("Aspirante %d - Folio: %d\n", cont, aspirante.getFolio());
            System.out.println("\tRedes sociales: " + aspirante.getRedesSociales());
            System.out.println("\tBachillerato: " + aspirante.getBachillerato());
            System.out.println("---------------------------------");
            cont++;
        }
    }
    
    public void mostrarResumenFolios() {
        if (listaAspirantes.isEmpty()) {
            System.out.println("No hay aspirantes registrados.");
            return;
        }
        
        System.out.println("\nRESUMEN DE FOLIOS");
        System.out.println("=================================");
        System.out.println("Total de aspirantes: " + listaAspirantes.size());
        System.out.println("Folio inicial: " + listaAspirantes.get(0).getFolio());
        System.out.println("Folio final: " + listaAspirantes.get(listaAspirantes.size() - 1).getFolio());
        System.out.println("Próximo folio: " + generarFolio());
    }
}