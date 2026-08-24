//exercício 10 lista 2
package exercicio04;

import javax.swing.JOptionPane;

public class main {
	public static void main(String[] args) {
		int a = Integer.parseInt(JOptionPane.showInputDialog("primeiro numero do intervalo:"));
		int b = Integer.parseInt(JOptionPane.showInputDialog("numero final do intervalo:"));
		
		if (a > b) {
			JOptionPane.showMessageDialog(null, "o numero de inicio é maior que o final."
					+ " O programa não sera executado");
		} else {
			for (int i = a; i <=  b; i++) {
				JOptionPane.showMessageDialog(null, i);
			}
		}
	}
}
