    // declare the variables
    //itemprice shippingcost totalprice
    //setup information "output",input
    //output"enter price of item"
    //input itemprice
    // if then
    //if itemprice >=100 then
    // shippingcost =0
    // else
    //shippingcost= itemprice = 0.02
    //end if
    //equation
    //totalprice=itemprice+shippingcost
    //outputs
    //output shippingcost
    //output totalprice



    import java.util.Scanner;

      public class ShipCostCalculator
          public static void main(String[] args) {
              //Declarations
              double itemPrice;
              double shippingCost;
              double totalPrice;

              //Create a scanner object
              Scanner in = new Scanner(System.in);

              //Prompt the user for data entry
              System.out.println("Enter the price of the item: ");

              //Accept input from the user
              itemPrice = in.nextDouble();

              //Calculate and display shippingCost
              if (itemPrice >= 100)
                      shippingCost = 0;
                else
                    shippingCost = itemPrice * 0.02;
              //Calculate and display the total price
              totalPrice = shippingCost + itemPrice;
              System.out.println("shippingcost is " + shippingCost + ".");
              System.out.println("totalprice is " + totalPrice + ".");

          }
      }