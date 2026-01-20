/**
 * @author Pedro Ferreira
 */

package br.com.pedroFerreira;

public class Caminhao {

  private int cavalos;
  private String carga;
  private int peso;

  //construtor
  public Caminhao( int cavalos, String carga, int peso){
    this.carga = carga;
    this.cavalos = cavalos;
    this.peso = peso;
  }

  //getters e setters
  public int getCavalos() {
    return cavalos;
  }
  public void setCavalos(int cavalos) {
    this.cavalos = cavalos;
  }

  public String getCarga() {
    return carga;
  }
  public void setCarga(String carga) {
    this.carga = carga;
  }

  public int getPeso(){
    return peso;
  }
  public void setPeso(int peso){
    this.peso = peso;
  }

  //metodos(funções)
  public void escolherCaminhao(){
    System.out.println("Seu caminhão escolhido tem: " + cavalos +"cv");
  }

  public void carregarCaminhao(){
    System.out.println("Seu caminhão foi carregado com: "+ carga);
  }

  public void pesoTotal(){
    System.out.println("Seu caminhão esta pesando: "+ peso+"kg");
  }


  public static void main(String args[]){
    //instanciamento
    Caminhao caminhao = new Caminhao(500, "Bicicletas",10000);

    caminhao.escolherCaminhao();
    caminhao.carregarCaminhao();
    caminhao.pesoTotal();

  }
}
