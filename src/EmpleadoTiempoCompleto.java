public class EmpleadoTiempoCompleto extends Empleado{

    public EmpleadoTiempoCompleto(double salario, String nombre) {
        super(salario, nombre);
    }


    @Override
    public double calcularSueldo() {
        return this.salario;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
