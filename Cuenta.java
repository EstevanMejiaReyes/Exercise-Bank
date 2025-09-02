public class Cuenta {
    protected float saldo;
    protected int NumeroDeConsignaciones=0;
    protected int NumeroDeRetiro=0;
    protected float ComisionMensual=0;
    protected float tasaAnual=0;

    public Cuenta(float saldoInicial, float tasaAnualPorcentaje) {
        this.saldo = saldoInicial;
        this.tasaAnual = tasaAnualPorcentaje;
    }
    public void consignar(float valor) {
        if (valor <= 0) return;
        this.saldo += valor;
        this.NumeroDeConsignaciones++;
    }
    public boolean retirar(float valor) {
        if (valor <= 0) return false;
        if (valor > this.saldo) {
            System.out.println("No se puede retirar: valor supera el saldo.");
            return false;
        }
        this.saldo -= valor;
        this.NumeroDeRetiro++;
        return true;
    }

    public float calcularInteresMensual() {
         ComisionMensual = (this.tasaAnual / 100) / 12;
        float interes = this.saldo * ComisionMensual;
        this.saldo += interes;
        return interes;
    }

    public void extractoMensual() {
        this.saldo -= this.ComisionMensual;
        calcularInteresMensual();
    }

    public void setComisionMensual(float comisionMensual) {
        if (comisionMensual < 0) return;
        this.ComisionMensual = comisionMensual;
    }
    public void imprimir() {
        System.out.println("---- Cuenta ----");
        System.out.println("Saldo: " + this.saldo);
        System.out.println("Consignaciones: " + this.NumeroDeConsignaciones);
        System.out.println("Retiros: " + this.NumeroDeRetiro);
        System.out.println("Tasa anual (%): " + this.tasaAnual);
        System.out.println("Comisión mensual: " + this.ComisionMensual);
        System.out.println("----------------");
    }
}

    