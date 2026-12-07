public class CuentaBancaria {
    //Creamos las variables
    private String titular;
    private double saldoInicial;
    //Creamos los constructores y los getters y los setter
    //Nos aseguramos que mantenemos las variables en el rango que nos piden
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
    //Creamos los metodos para retirar, ingresar y el toString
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
