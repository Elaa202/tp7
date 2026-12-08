package Partie2_4;
public class TestChaines {
        public static void main(String[] args){
            String ville = "Mahdia";
            String activite = "Visite guidée";
            String texte = "Java et la POO";
            
            //length
            System.out.println(ville.length());
            System.out.println(activite.length());
            System.out.println(texte.length());
            
            //charAt(index)
            System.out.println(ville.charAt(0));
            System.out.println(texte.charAt(0));
            
            //substring(debut, fin)
            System.out.println(ville.substring(0, 3));
            
            //concat()
            System.out.println(ville.concat(" ").concat(activite));
            
            //equals()
            System.out.println(ville.equals(activite));
            System.out.println(ville.equals("Mahdia"));
            
            //String.valueOf()
            int n=123;
            System.out.println(String.valueOf(n));
            
            //Integer.parseInt()
            String nb="123";
            System.out.println(Integer.parseInt(nb));
            
            //toUpperCase()
            System.out.println(ville.toUpperCase());
            //Affectation
            String c=ville;
            System.out.println(c);
        }
}
