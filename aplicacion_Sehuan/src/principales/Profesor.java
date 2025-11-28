package principales;

import interfaces.Evaluable;

public class Profesor extends Empleado implements Evaluable{
	public Profesor(int salario, int ventas) {
		super(salario, ventas);
		// TODO Auto-generated constructor stub
	}

	public void CalcularSalario() {
		System.out.println("el salario del Sehuan es de chopenta millones de rublos");
	}
	
}
