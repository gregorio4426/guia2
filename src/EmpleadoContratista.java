public class EmpleadoContratista extends Empleado{

    double horasTrabajadas;
    double tarifaProyecto;

    public EmpleadoContratista(double salario, String nombre, double tarifaProyecto, double horasTrabajadas) {
        super(salario, nombre);
        this.tarifaProyecto = tarifaProyecto;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getTarifaProyecto() {
        return tarifaProyecto;
    }

    public void setTarifaProyecto(double tarifaProyecto) {
        this.tarifaProyecto = tarifaProyecto;
    }

    @Override
    public double calcularSueldo() {
       return this.salario = this.horasTrabajadas * this.tarifaProyecto;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
