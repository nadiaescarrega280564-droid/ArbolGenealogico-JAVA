package pruebas;



import implementaciones.BinaryTree;
import implementaciones.Familiar;
import java.util.Iterator;

public class ArbolGenealogicoMain {

    public static void main(String[] args) {
        // 1. Crear objetos de cada familiar
        Familiar yo = new Familiar("Nadia Samara Escarrega Galvan", 20, "Estudiante", false, "Navojoa, Sonora");
        
        Familiar papa = new Familiar("Juventino Escarrega Garcia", 74, "Comerciante", false, "Guasave, Sinaloa");
        Familiar mama = new Familiar("Maribel Galvan Morales", 59, "Contadora", false, "Guasave, Sinaloa");
        
        Familiar abueloPat = new Familiar("Ceferino Escarrega", 45, "Agricultor", true, "Guasave, Sinaloa");
        Familiar abuelaPat = new Familiar("Pánfila Garcia", 99, "Ama de casa", true, "Guasave, Sinaloa");
        
        Familiar abueloMat = new Familiar("Miguel Angel Galvan", 65, "Policía", true, "Huatabampo, Sonora");
        Familiar abuelaMat = new Familiar("Zenaida Morales", 88, "Ama de casa", false, "Huatabampo, Sonora");

    
        // Hojas: Abuelos paternos
        BinaryTree<Familiar> arbolAbueloPat = new BinaryTree<>(abueloPat);
        BinaryTree<Familiar> arbolAbuelaPat = new BinaryTree<>(abuelaPat);
        
        // Hojas: Abuelos maternos
        BinaryTree<Familiar> arbolAbueloMat = new BinaryTree<>(abueloMat);
        BinaryTree<Familiar> arbolAbuelaMat = new BinaryTree<>(abuelaMat);

        // Subárbol izquierdo
        BinaryTree<Familiar> arbolPapa = new BinaryTree<>(papa, arbolAbueloPat, arbolAbuelaPat);

        // Subárbol derecho
        BinaryTree<Familiar> arbolMama = new BinaryTree<>(mama, arbolAbueloMat, arbolAbuelaMat);

        // Raíz: yo
        BinaryTree<Familiar> arbolGenealogico = new BinaryTree<>(yo, arbolPapa, arbolMama);

        System.out.println(" DATOS DEL ÁRBOL GENEALÓGICO ");
        System.out.println("Persona raíz: " + arbolGenealogico.getRootData().getNombre());
        System.out.println("Total de familiares en el árbol: " + arbolGenealogico.getNumberNodes());
        System.out.println("Generaciones (Altura): " + arbolGenealogico.getHeight());
        System.out.println();

        System.out.println(" RECORRIDO EN PREORDEN:");
        Iterator<Familiar> itPreorden = arbolGenealogico.getPreorderIterator();
        while (itPreorden.hasNext()) {
            System.out.println("- " + itPreorden.next());
        }
        System.out.println();

        System.out.println("RECORRIDO EN POSTORDEN:");
        Iterator<Familiar> itPostorden = arbolGenealogico.getPostorderIterator();
        while (itPostorden.hasNext()) {
            System.out.println("- " + itPostorden.next());
        }
    }
}