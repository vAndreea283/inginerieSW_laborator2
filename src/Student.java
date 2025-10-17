import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Student {
    private String nume;
    private String grupa;
    private List<Integer> note = new ArrayList<>();

    public Student(String nume, String grupa) {
        this.nume = nume;
        this.grupa = grupa;
    }

    public String getNume() {
        return nume;
    }
    public String getGrupa() {
        return grupa;
    }
//    public void adaugaNota(int nota){
//    }
//    public boolean esteIntegralist(){
//    }
//    public Integer medie(){
//    }

    public void genereazaNoteAleatorii() {
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            note.add(rand.nextInt(7) + 4);
        }
    }
}
