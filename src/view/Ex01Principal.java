package view;
import controller.Ex01Controller;
import javax.swing.JOptionPane;

public class Ex01Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = -1, b = -1;
		while(a<0 || b<0) {
			a = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o 1° número: "));
			b = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o 2° número: "));
		}
		Ex01Controller ex = new Ex01Controller();
		System.out.print("Resultado da multiplicação: "+ex.fMultiplica(a, b));
	}

}
