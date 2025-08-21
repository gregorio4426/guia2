public class EmpleadoPorHora extends Empleado {
    private int horastrabajadas;

    public EmpleadoPorHora(double salario, String nombre, int horastrabajadas) {
        super(salario, nombre);
        this.horastrabajadas = horastrabajadas;
    }

    public int getHorastrabajadas() {
        return horastrabajadas;
    }

    public void setHorastrabajadas(int horastrabajadas) {
        this.horastrabajadas = horastrabajadas;
    }

    @Override
    public double calcularSueldo() {
        return this.salario = 200 * horastrabajadas;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
