public class TestCuentaBancaria {
    public static void main() {
        //Hacemos el main
        CuentaBancaria cuentaMaria = new CuentaBancaria("Maria",101);

        System.out.println(cuentaMaria);

        cuentaMaria.ingresar(200);
        System.out.println(cuentaMaria);
        cuentaMaria.retirar(100);
        System.out.println(cuentaMaria);

    }
}
