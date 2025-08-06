package lachonete;

/**
 *
 * @author Matehus Vinicius 
 */


public class lanchonete {

    public static void main(String[] args) {
        
  Item item_1= new Item("Passaporte de carne de boi ", 21,45,1);
  Item item_2= new Item("Passaporte de carne de frango ", 21,45,2);
  Item item_3= new Item("Passaporte de bandeja de ovos ", 21,45,3);
  Item item_4= new Item("Passaporte de 1 litro de leite ", 21,45,4);
  Item item_5= new Item("Passaporte de Pesso  de pao ", 21,45,5);
  Item item_6= new Item("Passaporte de carne de boi ", 21,45,6);
   
  Carrinho c = new Carrinho();
  
 c.AdcionarItem(item_6);
  
 c.AdcionarItem(item_5);

 c.AdcionarItem(item_4);

 c.AdcionarItem(item_3);

 c.AdcionarItem(item_2);

 c.AdcionarItem(item_1);
 
 c.RemoverItem(5);
 c.RemoverItem(2);
 
 c.CalcularPreco();
        
    }
    
}

