import java.util.Random;

public class Luta {
    private lutador desafiado;
    private lutador desafiante;
    private int rounds;
    private boolean aprovado;

    public void marcarLuta(lutador l0,lutador l1){
        if(l0.getCartegoria().equals(l1.getCartegoria())
        && l0!=l1){
            this.aprovado=true;
            this.desafiado=l0;
            this.desafiante=l1;

        }else{
            this.aprovado=false;
            this.desafiado=null;
            this.desafiante=null;
        }
    }
    public void lutar(){
        if(this.aprovado){
            System.out.println("-------deafiado-----");
            this.desafiado.apresentar();
            System.out.println("-------desafiante------");
            this.desafiante.apresentar();

            Random aleatorio=new Random();
            int vencedor=aleatorio.nextInt(3);
            switch (vencedor) {
                case 0:
                    System.out.println("-----empatou----");
                    this.desafiado.empatarLuta();
                    this.desafiante.empatarLuta();
                    break;
                case 1:
                    System.out.println("vitoria de "+this.desafiado.getNome());
                    this.desafiado.ganharLuta();
                    this.desafiante.perderLuta();
                
                    break;

                case 2:
                    System.out.println("vitoria de "+this.desafiante.getNome());
                    this.desafiante.ganharLuta();
                    this.desafiado.perderLuta();


                    break;


            }

        }else{
            System.out.println("a luta nao pode acontecer");
        }

    }
    public lutador getDesafiado() {
        return desafiado;
    }
    public void setDesafiado(lutador desafiado) {
        this.desafiado = desafiado;
    }
    public lutador getDesafiante() {
        return desafiante;
    }
    public void setDesafiante(lutador desafiante) {
        this.desafiante = desafiante;
    }
    public int getRounds() {
        return rounds;
    }
    public void setRounds(int rounds) {
        this.rounds = rounds;
    }
    public boolean isAprovado() {
        return aprovado;
    }
    public void setAprovado(boolean aprovado) {
        this.aprovado = aprovado;
    }
    
}
