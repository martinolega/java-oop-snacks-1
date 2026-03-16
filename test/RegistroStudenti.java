public class RegistroStudenti {
    private Studente[] arrayStudenti;

    public RegistroStudenti() {
        arrayStudenti = new Studente[100];
    }

    public void aggiungiStudente(Studente studente) {
        for(int i = 0; i < arrayStudenti.length; i++) {
            if(arrayStudenti[i] == null) {
                arrayStudenti[i] = studente;
                return;
            }
        }
        System.out.println("Registro pieno, impossibile aggiungere lo studente.");
    }

    public void stampaStudenti() {
        for(Studente studente : arrayStudenti) {
            if(studente != null) {
                System.out.println(studente);
            }
        }
    }
}
