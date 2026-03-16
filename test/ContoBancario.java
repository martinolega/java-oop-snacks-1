public class ContoBancario {
    private int numeroConto;
    private double saldo;

    public ContoBancario(int numeroConto) {
        this.numeroConto = numeroConto;
        this.saldo = 0.0;
    }

    public void deposita(double importo) {
        if(importo > 0) {
            saldo += importo;
        }
        else {
            System.out.println("Importo non valido per il deposito.");
        }
    }

    public void preleva(double importo) {
        if(importo > 0 && importo <= saldo) {
            saldo -= importo;
        }
        else {
            System.out.println("Importo non valido per il prelievo.");
        }
    }

    public int getNumeroConto() {
        return numeroConto;
    }

    public double getSaldo() {
        return saldo;
    }
}
