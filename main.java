public class main {
    public static void main(String[] args) {
        lutador l[]=new lutador[6];
        l[0]=new lutador("pedro","franca",37,1.75f,98f,10,3,5);
        l[1]=new lutador("lucas", "brasil", 30, 1.90f, 99f, 7, 5, 0);
       Luta uec01=new Luta();
       uec01.marcarLuta(l[0],l[1]);
       uec01.lutar();
       l[0].status();
       l[1].status();

    }
}
