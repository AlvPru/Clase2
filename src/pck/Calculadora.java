package pck;

public class Calculadora {
	public int suma(int operador1,int operador2) {
		return operador1+operador2;
	}
	public int resta(int operador1, int operador2) {
		return operador1 - operador2;
	}
	public int multiplicacion(int operador1,int operador2) {
		return operador1*operador2;
	}
	public float division(int dividendo,int divisor) {
		if(divisor==0)return -1;
		else return dividendo/divisor; 
	}
}
