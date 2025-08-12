// Shopping Cart System
// Maintain a list of products in a cart using ArrayList<Integer> .
// write methods to: -Add products (no duplicates).
// remove products
// display all products in alphabteucal order.
// Count the number of produvcts starting with a specific letter. 
import java.util.ArrayList;

public class ShoppingCart {
    public static void main(String[] args){
        ArrayList<String> cart = new ArrayList<>();

        cart.add("apple");
        cart.add("ball");
        cart.add("smartPhone");
        cart.add("shoes");
        // cart.add("apple");
        cart.add("banana");

        System.out.println(cart);
        addProduct(cart , "apple");
        System.out.println(cart);
        addProduct(cart , "watch");
        System.out.println(cart);
        removeProduct(cart , "ball");
        System.out.println(cart);
         int cnt = countProductStartingWithLetter(cart , 'a');
        System.out.println(cnt);


    }
        public static void addProduct(ArrayList<String> cart, String product) {
            if (!cart.contains(product)) {
                cart.add(product);
            } else {
                System.out.println("product already exist");
            }
        }

        public static void removeProduct(ArrayList<String> cart , String product){
            if(cart.contains(product)){
                cart.remove(product);
            }
            else{
                System.out.println("cart does not have the product");
            }
            }

        public void displayProductsAlphabetically(ArrayList<String> cart) {
         
        }

        public static int countProductStartingWithLetter(ArrayList<String> cart , char letter){
            int count = 0 ;
            for(String product : cart){
                if(product.charAt(0) == letter){
                    count++;
                }            
            }
        return count;
        }
    }
    

