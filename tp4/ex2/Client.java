import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            EtudiantInterface e = (EtudiantInterface) Naming.lookup("etud");
            Scanner sc = new Scanner(System.in);
            Etudiant e1 = new Etudiant(1, "chahbani1", "mohamed1", 11, 10);
            Etudiant e2 = new Etudiant(3, "chahbani3", "mohamed2", 13, 10);
            Etudiant e3 = new Etudiant(2, "chahbani2", "mohamed3", 12, 10);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
