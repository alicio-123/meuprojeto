public class lutador {
    private String nome;
    private String nacionalidade;
    private int idade;
    private float altura;
    private float peso;
    private String cartegoria;
    private int vitorias,derrotas,empates;
    

    public lutador(String no, String na, int id, float al, float pe, int vi, int de,
            int em) {
        this.nome = no;
        this.nacionalidade = na;
        this.idade = id;
        this.altura = al;
        this.setPeso(pe);
        this.vitorias = vi;
        this.derrotas = de;
        this.empates = em;
    }

    
    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getNacionalidade() {
        return nacionalidade;
    }


    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }


    public int getIdade() {
        return idade;
    }


    public void setIdade(int idade) {
        this.idade = idade;
    }


    public float getAltura() {
        return altura;
    }


    public void setAltura(float altura) {
        this.altura = altura;
    }


    public float getPeso() {
        return peso;
    }


    public void setPeso(float peso) {
        this.peso = peso;
        this.setCartegoria();
    }


    public String getCartegoria() {
        return cartegoria;
    }


    private void setCartegoria() {
        if(this.peso<53.6){
            this.cartegoria="invalido";
        }else if(this.peso<80.5){
            this.cartegoria="leve";
        }else if(this.peso<100){
            this.cartegoria="medio";
        }else if(this.peso<130){
            this.cartegoria="pesado";
        }else{
            this.cartegoria="imensso";
        }
    }


    public int getVitorias() {
        return vitorias;
    }


    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }


    public int getDerrotas() {
        return derrotas;
    }


    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }


    public int getEmpates() {
        return empates;
    }


    public void setEmpates(int empates) {
        this.empates = empates;
    }


    public void apresentar(){
        System.out.println("---------------------------");
        System.out.println("vamos apresentar o lutador:"+this.getNome());
        System.out.println("nacionalidade:"+this.getNacionalidade());
        System.out.println("idade:"+this.getIdade());
        System.out.println("altura:"+this.getAltura());
        System.out.println("peso"+this.getPeso()+"KG");
        System.out.println(this.getVitorias()+"vitorias");
        System.out.println(this.getDerrotas()+"derrotas");
        System.out.println(this.getEmpates()+"empates:");


    }
    public void status(){
        System.out.println("nome:  "+this.getNome()+"  he um peso:"+this.getCartegoria());
        System.out.println("ganhou:  "+this.getVitorias()+"  vitorias");
        System.out.println("teve  "+this.getEmpates()+"  empates");
        System.out.println("teve   "+this.getDerrotas()+"  derrotas");

    }
    public void ganharLuta(){
        this.setVitorias(this.getVitorias()+1);

    }
    public void empatarLuta(){
        this.setEmpates(this.getEmpates()+1);

    }
    public void perderLuta(){
        this.setDerrotas(this.getDerrotas()+1);
    }
}
