public class TestCuentaBancaria {
    public static void main() {
        CuentaBancaria cuentaMaria = new CuentaBancaria("Maria",100);

        System.out.println(cuentaMaria);

        cuentaMaria.ingresar(200);
        System.out.println(cuentaMaria);
        cuentaMaria.retirar(100);
        System.out.println(cuentaMaria);

    }
}
