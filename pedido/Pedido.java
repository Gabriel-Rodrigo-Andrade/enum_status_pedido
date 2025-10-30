package pedido;

public class Pedido {
  private int id;
  private StatusPedido status;

  public Pedido(int id, StatusPedido status) {
    this.id = id;
    this.status = status;
  }

  public void atualizarStatus(StatusPedido novoStatus) {
    this.status = novoStatus;
  }

  public void exibirStatus() {
    System.out.println("Pedido #" + id + " está " + status);
  }
}
