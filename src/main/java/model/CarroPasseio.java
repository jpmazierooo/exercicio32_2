package model;

import javax.swing.JOptionPane;

public class CarroPasseio extends Veiculo {

    private String cor;
    private String modelo;

    public CarroPasseio() {
        this.cor = "";
        this.modelo = "";
    }

    public CarroPasseio(String cor, String modelo) {
        this.cor = cor;
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void lerDados() {
        super.lerDados();
        cor = JOptionPane.showInputDialog(null, "Insira a cor do veículo: ");
        modelo = JOptionPane.showInputDialog(null, "Insira o modelo do veículo: ");

    }

    @Override
    public void mostrarDados() {
        JOptionPane.showMessageDialog(null,
                "Peso: " + getPeso()
                + "\nVelocidade Máxima: " + getVelomax()
                + "\nPreço: " + getPreco()
                + "\nCor: " + cor
                + "\nModelo: " + modelo);
    }

}
