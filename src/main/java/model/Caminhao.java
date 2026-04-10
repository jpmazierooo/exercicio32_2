package model;

import javax.swing.JOptionPane;

public class Caminhao extends CarroPasseio {

    private int cargamax;
    private int alturamax;
    private int comprimento;

    public Caminhao() {
        cargamax = 0;
        alturamax = 0;
        comprimento = 0;
    }

    public Caminhao(int cargamax, int alturamax, int comprimento) {
        this.cargamax = cargamax;
        this.alturamax = alturamax;
        this.comprimento = comprimento;
    }

    public int getCargamax() {
        return cargamax;
    }

    public void setCargamax(int cargamax) {
        this.cargamax = cargamax;
    }

    public int getAlturamax() {
        return alturamax;
    }

    public void setAlturamax(int alturamax) {
        this.alturamax = alturamax;
    }

    public int getComprimento() {
        return comprimento;
    }

    public void setComprimento(int comprimento) {
        this.comprimento = comprimento;
    }

    @Override
    public void lerDados() {
        super.lerDados();
        cargamax = Integer.parseInt(JOptionPane.showInputDialog(null, "Insira a Carga Máxima: "));
        alturamax = Integer.parseInt(JOptionPane.showInputDialog(null, "Insira a Altura Máxima: "));
        comprimento = Integer.parseInt(JOptionPane.showInputDialog(null, "Insira a Comprimento: "));
    }

    @Override
    public void mostrarDados() {
        JOptionPane.showMessageDialog(null,
                "Peso: " + getPeso()
                + "\nVelocidade Máxima: " + getVelomax()
                + "\nPreço: " + getPreco()
                + "\nCor: " + getCor()
                + "\nModelo: " + getModelo()
                + "\nCarga Máxima: " + cargamax + "kg"
                + "\nAltura Máxima: " + alturamax + "m"
                + "\nComprimento: " + comprimento + "m");
    }

}
