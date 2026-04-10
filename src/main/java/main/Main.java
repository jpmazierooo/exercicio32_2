package main;
import javax.swing.JOptionPane;
import model.Caminhao;
import model.CarroPasseio;
import model.Veiculo;

public class Main {

    public static void main(String[] args) {
        int opcao;
        opcao =  Integer.parseInt(JOptionPane.showInputDialog(null, "Escolha seu veículo:\n" + "1 - Carro de Passeio\n" + "2 - Caminhão\n"));
        Caminhao truck = new Caminhao();
        CarroPasseio car = new CarroPasseio();
        Veiculo veh = new Veiculo();
        switch(opcao){
            case 1:
                car.lerDados();
                car.mostrarDados();
                break;
            case 2:
                truck.lerDados();
                truck.mostrarDados();
                break;
            
        }
    }
}
