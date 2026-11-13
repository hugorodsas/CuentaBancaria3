public class CuentaBancaria {
    private String titular;
    private double saldoInicial;

    public CuentaBancaria(String titular, double saldoInicial) {
        if (titular==null||titular.trim().isEmpty()){
            throw new IllegalArgumentException("El titular no puede estar en blanco");
        }
        if (saldoInicial <0){
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
        this.titular = titular;
        this.saldoInicial = saldoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public void retirar(double cantidad){
        if (cantidad<=0){
            throw new IllegalArgumentException("La cantidad a retirar no puede ser negativa ni cero");
        }
        if(cantidad>saldoInicial){
            throw new IllegalArgumentException("No tienes saldo");
        }
        saldoInicial-=cantidad;
    }
    public void ingresar(double cantidad){
        if (cantidad<0){
            throw new IllegalArgumentException("No puedes ingresar algo en negastivo");
        }
        saldoInicial+=cantidad;
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "titular='" + titular + '\'' +
                ", saldoInicial=" + saldoInicial +
                '}';
    }
}
