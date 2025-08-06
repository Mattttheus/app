package lachonete;


import java.util.ArrayList;


 class Carrinho {

    private ArrayList<Item>items;
    
public Carrinho(){
    items = new ArrayList<>();
}
 public void AdcionarItem( Item item){
     items.add(item);
 }

 public void RemoverItem(int codigo){
 
    for( int i=0; i < items.size(); i++){
        
        if (items.get(i).getCodigo()==codigo){
             System.out.println(items.get(i).getNome()+"Foi removido do carrinho");
        items.remove(i);
           
        
        }
 }

 }
     public void CalcularPreco(){
    double valor =0;
    for (int i=0;i<items.size();i++){
    valor=items.get(i).getPreco();
    
    }
         System.out.println("Total a pagara : "+valor);
    
    }
}
