
import pedido.*;

public class Main {
  public static void main(String[] args) {
    Pedido p = new Pedido(1, StatusPedido.NOVO);
    p.exibirStatus();

    p.atualizarStatus(StatusPedido.ENVIADO);
    p.exibirStatus();
  }
}