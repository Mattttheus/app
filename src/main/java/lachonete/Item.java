package lachonete;

class Item {
 
        private int codigo;
    private String nome;
    private double preco;
    
    public Item (String nome, double preco, int codigo ){
         this.nome = nome;
         this.preco = preco;
        this.codigo = codigo;
    }


    public Item(String string, int i, int j, int k) {
        //TODO Auto-generated constructor stub
    }


    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    
    
    public void apresentar (){
    
        System.out.println("Nome do item :" +nome+",Preço:R$"+preco+",Codigo do item "+codigo);
    }
}

