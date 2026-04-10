package model;

import javax.swing.JOptionPane;

public class Veiculo {

    private int peso;
    private int velomax;
    private float preco;

    public Veiculo() {
        this.peso = 0;
        this.velomax = 0;
        this.preco = 0;
    }

    public Veiculo(int peso, int velomax, float preco) {
        this.peso = peso;
        this.velomax = velomax;
        this.preco = preco;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int getVelomax() {
        return velomax;
    }

    public void setVelomax(int velomax) {
        this.velomax = velomax;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public void lerDados() {
        peso = Integer.parseInt(JOptionPane.showInputDialog(null, "Insira o Peso: "));
        velomax = Integer.parseInt(JOptionPane.showInputDialog(null, "Insira o Velocidade Máxima: "));
        preco = Float.parseFloat(JOptionPane.showInputDialog(null, "Insira o Preço: "));
    }

    public void mostrarDados() {
          JOptionPane.showMessageDialog(null,"Peso: " + peso + "kg" + "\nVelocidade Máxima: " + velomax + "km/h" + "\nPreço: " +"R$" + preco); 
    }
            
}
