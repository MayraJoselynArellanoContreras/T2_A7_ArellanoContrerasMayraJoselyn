public class PruebaMemoriaDinamica {

    public static void main(String[] args) {
        
        RegistroAspirantes ra = new RegistroAspirantes();
        
        System.out.println("=== AGREGANDO PRIMER ASPIRANTE ===");
        ra.agregarAspirante(new Aspirante("Luke",
                "Skywalker",
                "-",
                (byte)50,
                "Aldeeran",
                "5678904321",
                "FB, X",
                "ISC, IM",
                "Prepa FGS",
                "FM"));
        
        System.out.println("\n=== AGREGANDO SEGUNDO ASPIRANTE ===");
        ra.agregarAspirante(new Aspirante("Leia",
                "Organa",
                "Skywalker",
                (byte)48,
                "Aldeeran",
                "5678904322",
                "IG, FB",
                "IIA, CP",
                "Prepa Real",
                "FM"));
        
        System.out.println("\n=== AGREGANDO TERCER ASPIRANTE ===");
        ra.agregarAspirante(new Aspirante("Han",
                "Solo",
                "-",
                (byte)52,
                "Corellia",
                "5678904323",
                "X, TW",
                "IM, LA",
                "Prepa Espacial",
                "FM"));
        
        System.out.println("\n=== AGREGANDO CON MÉTODO SOBRECARGADO ===");
        ra.agregarAspirante("Darth",
                "Vader",
                "Skywalker",
                (byte)55,
                "Estrella de la Muerte",
                "5678904324",
                "No tiene",
                "ISC, IIA",
                "Prepa Sith",
                "FM");
        
        System.out.println("\n=== MOSTRANDO LISTA COMPLETA ===");
        ra.mostrarListaAspirantes();
        
        System.out.println("\n=== BUSCANDO POR FOLIO ===");
        ra.mostrarAspirantePorFolio(2);
        ra.mostrarAspirantePorFolio(10); 
        
        System.out.println("\n=== RESUMEN DEL REGISTRO ===");
        ra.mostrarResumenFolios();
        
        
    }
}