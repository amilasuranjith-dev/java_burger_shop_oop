import java.util.*;
class Burger{
	public static final double BURGERPRICE = 500;
	public static final int PREPARING = 0; 
	public static final int DELIVERED = 1; 
	public static final int CANCEL = 2;
	
	//Attributes
	private String orderId;
	private String customerId;
	private String customerName;
	private int quantity;
	private int orderStatus;
	
	public Burger(){
		
	}
	public Burger(String orderId, String customerId, String customerName, int quantity){
		this.orderId = orderId;
		this.customerId = customerId;
		this.customerName = customerName;
		this.quantity = quantity;
		this.orderStatus = PREPARING;
	}	
	public Burger(String orderId, String customerId, String customerName, int quantity, int orderStatus){
		this.orderId = orderId;
		this.customerId = customerId;
		this.customerName = customerName;
		this.quantity = quantity;
		this.orderStatus = orderStatus;
	}
	public String getOrderId(){
		return this.orderId;
	}
	public String getCustomerId(){
		return this.customerId;
	}
	public String getCustomerName(){
		return this.customerName;
	}
	public int getQuantity(){
		return this.quantity;
	}
	public int getOrderStatus(){
		return this.orderStatus;
	}
	public void setQuantity(int quantity){
		this.quantity = quantity;
	}
	public void setOrderStatus(int orderStatus){
		this.orderStatus = orderStatus;
	}	
}
class BurgerShopOOP{
	public static Burger[] burgerArray = new Burger[]{
			new Burger("B0001", "0770000001", "Sanath", 5, 1),
			new Burger("B0002", "0770000002", "Malan", 10, 1), 
			new Burger("B0003", "0770000003", "Sujith", 15, 1),
			new Burger("B0004", "0770000001", "Sanath", 10, 2),
			new Burger("B0005", "0770000004", "Nimal", 4, 1),
			new Burger("B0006", "0770000003", "Sujith", 5, 0),
			new Burger("B0007", "0770000001", "Sanath", 15, 1),
			new Burger("B0008", "0770000003", "Sujith", 3, 2),
			new Burger("B0009", "0770000005", "Aravinda", 6, 1),
			new Burger("B0010", "0770000004", "Nimal", 8, 0)
		};
	
	public static void main(String args[]){
		L1:do{
			clearConsole();
			Scanner input = new Scanner(System.in);
			System.out.println("=======================================================================");
			System.out.println("|                            iHungry Burger                           |");
			System.out.println("=======================================================================");
			System.out.println();
			//ASCII art genarate by patorjk.com			
			System.out.println("       )          )        (       )              (               (     \r\n    ( /(       ( /( (      )\\ ) ( /(     (        )\\ ) (          )\\ )  \r\n (  )\\())   (  )\\()))\\ )  (()/( )\\())  ( )\\    ( (()/( )\\ )   (  (()/(  \r\n )\\((_)\\    )\\((_)\\(()/(   /(_)|(_)\\   )((_)   )\\ /(_)|()/(   )\\  /(_)) \r\n((_)_((_)_ ((_)_((_)/(_))_(_))__ ((_) ((_)_ _ ((_|_))  /(_))_((_)(_))   \r\n (_) || | | | | \\| (_)) __| _ \\ \\ / /  | _ ) | | | _ \\(_)) __| __| _ \\  \r\n | | __ | |_| | .` | | (_ |   /\\ V /   | _ \\ |_| |   /  | (_ | _||   /  \r\n |_|_||_|\\___/|_|\\_|  \\___|_|_\\ |_|    |___/\\___/|_|_\\   \\___|___|_|_\\  \r\n                                                                        ");
			System.out.println();
			System.out.println();
			System.out.println("[1] Place Order  \t\t [2] Search Best Customer");
			System.out.println("[3] Search Order \t\t [4] Search Customer");
			System.out.println("[5] View Orders  \t\t [6] Update Order Details");
			System.out.println("[7] Exit");
			System.out.println();
			System.out.print("Enter an option to cotinue > ");
			String opStr = input.next();
			boolean validOption = validOptionCharacter(opStr);
			
			if(!validOption){
				do{
					System.out.println();
					System.out.println("\t Invalid option input...");
					System.out.println();
					System.out.print("Do you want to input option again (Y/N) ? ");
					char op = input.next().charAt(0);
					if(op=='Y' || op=='y'){
						continue L1;
					}else if(op=='N' || op=='n'){
						exit();
					}else{
						continue;
					}
				}while(true);
			}else{
				switch(opStr.charAt(0)){
					case '1': 
						placeOrder(); break;
					case '2': 
						searchBestCustomer(); break;
					case '3': 
						searchOrder(); break;
					case '4': 
						searchCustomer(); break;
					case '5': 
						viewOrders(); break;
					case '6': 
						updateOrderDetails(); break;
					case '7': 
						exit(); 
					default: 
						do{
							System.out.println();
							System.out.println("\t Invalid option input...");
							System.out.println();
							System.out.print("Do you want to input option again (Y/N) ? ");
							char op = input.next().charAt(0);
							if(op=='Y' || op=='y'){
								continue L1;
							}else if(op=='N' || op=='n'){
								exit();
							}else{
								continue;
							}
						}while(true);				
				}			
			}	
		}while(true);		
	}
	
	//---[01] PLACE ORDER
	public static void placeOrder(){
		L1:do{
			clearConsole();
			Scanner input = new Scanner(System.in);
			System.out.println("----------------------------------------------------------------");
			System.out.println("|                        PLACE ORDER                           |");
			System.out.println("----------------------------------------------------------------");
			
			//genarate order ID
			String orderId = orderIdGenerator();
			System.out.println("\nORDER ID - "+orderId);
			System.out.println("====================");
			L2:do{
				System.out.println();
				System.out.print("Enter Customer ID(Phone no.) : ");
				String custId = input.next();
				
				//check is valid customer ID
				boolean validCustId = isValidCustomerId(custId);
				if(!validCustId){
					System.out.println("Invalid customer ID input...");
					continue L2;
				}else{
					//check the customer ID is already added to a Order
					int index = indexOfCustomerId(custId);
					String custName = "";
					if(index!=-1){
						custName = burgerArray[index].getCustomerName();
						System.out.println("Customer Name                : "+custName);
					}else{
						System.out.print("Enter Customer Name          : ");						
						custName = input.next();
					}
					L3:do{
						System.out.print("Enter Burger Quantity        : ");
						int qty = input.nextInt();
						if(!(qty>0)){
							System.out.println("\t Invalid quantity input...");
							continue L3;
						}else{
							System.out.printf("Total value : %6.2f%n",(double)qty*Burger.BURGERPRICE);
							L4:do{
								System.out.println();
								System.out.print("\t Are you confirm order (Y/N) - ");
								char op = input.next().charAt(0);
								if(op=='Y' || op=='y'){
									extendArray();
									Burger burger = new Burger(orderId, custId, custName, qty);
									burgerArray[burgerArray.length-1] = burger;
									
									System.out.println();
									System.out.println("\t Your order is enter to the system successfully...");	
									break L4;							
								}else if(op=='N' || op=='n'){
									System.out.println();
									System.out.println("\t Your order details are not added to the system...");
									break L4;
								}else{
									System.out.println("\t Invalid input...");
									continue L4;
								} 								
							}while(true);
							do{
								System.out.println();
								System.out.print("Do you want to place another order (Y/N) : ");
								char op = input.next().charAt(0);
								if(op=='Y' || op=='y'){
									continue L1;
								}else if(op=='N' || op=='n'){
									break L1;
								}else{
									System.out.println("\t Invalid input...");
									continue;
								}	
							}while(true);
						}
					}while(true);
				}
			}while(true);
		}while(true);
	}
	
	//---[02] SEARCH BEST CUSTOMER
	public static void searchBestCustomer(){
		L1:do{
			clearConsole();
			Scanner input = new Scanner(System.in);
			System.out.println("----------------------------------------------------------------");
			System.out.println("|                         BEST CUSTOMER                        |");
			System.out.println("----------------------------------------------------------------");
			System.out.println();
			//Create duplicate removed 1.custIdArray, 2.custNameArray, 3.totalQtyArray(Status==delivered) ignoring cancelled and preparing orders
			String[] drCIDArray = new String[0];
			String[] drCNameArray = new String[0];			
			
			for(int i=0; i<burgerArray.length; i++){
				if(!searcIsExsist(drCIDArray,burgerArray[i].getCustomerId()) && burgerArray[i].getOrderStatus()==1){
					String[] tempCIDArray = new String[drCIDArray.length+1];
					String[] tempCNameArray = new String[drCNameArray.length+1];
					for(int j=0; j<drCIDArray.length; j++){
						tempCIDArray[j] = drCIDArray[j];
						tempCNameArray[j] = drCNameArray[j];
					}
					tempCIDArray[tempCIDArray.length-1] = burgerArray[i].getCustomerId();
					tempCNameArray[tempCNameArray.length-1] = burgerArray[i].getCustomerName();
					drCIDArray = tempCIDArray;
					drCNameArray = tempCNameArray;
				}
			}
			int[] totalQtyArray = new int[drCIDArray.length];
			for(int i=0; i<totalQtyArray.length; i++){
				int total = 0;
				for(int j=0; j<burgerArray.length; j++){
					if(burgerArray[j].getCustomerId().equalsIgnoreCase(drCIDArray[i]) && burgerArray[j].getOrderStatus()==1){
						total+=burgerArray[j].getQuantity();
					}						
				}
				totalQtyArray[i] = total;
			}
			//Sort 3 arrays(using bubble sort->descending order)
			for(int j=totalQtyArray.length-1; j>0; j--){
				for(int i=0; i<j; i++){
					if(totalQtyArray[i]<totalQtyArray[i+1]){
						int temp = totalQtyArray[i];
						totalQtyArray[i] = totalQtyArray[i+1];
						totalQtyArray[i+1] = temp;
						
						String temp1 = drCIDArray[i];
						drCIDArray[i] = drCIDArray[i+1];
						drCIDArray[i+1] = temp1;
						
						String temp2 = drCNameArray[i];
						drCNameArray[i] = drCNameArray[i+1];
						drCNameArray[i+1] = temp2;
					}
				}
			}
			//print details(Best>lowest)
			System.out.println();
			System.out.println("------------------------------------------------");
			System.out.println(" CustomerID          Name           TotalValue  ");
			System.out.println("------------------------------------------------");
			for(int i=0; i<totalQtyArray.length; i++){
				System.out.printf (" %-20s%-15s%10.2f  %n",drCIDArray[i], drCNameArray[i], totalQtyArray[i]*Burger.BURGERPRICE);
				System.out.println("------------------------------------------------");
			}		
			
			L2:do{
				System.out.println();
				System.out.print("Do you want to go back to Homepage ? (Y/N) >");
				char op = input.next().charAt(0);
				if(op=='Y' || op=='y'){
					break L1;
				}else if(op=='N' || op=='n'){
					continue L1;
				}else{
					System.out.println("\t Invalid input...");
					continue L2;
				}	
			}while(true);
		}while(true);			
	}
		
	//---[03] SEARCH ORDER
	public static void searchOrder(){
		L1:do{
			clearConsole();
			Scanner input = new Scanner(System.in);
			System.out.println("----------------------------------------------------------------");
			System.out.println("|                   SEARCH ORDER DETAILS                       |");
			System.out.println("----------------------------------------------------------------");
			System.out.println();
			System.out.print("Enter order ID : ");
			String orderId = input.next();
			//search entered orderId is available in existing orderIdArray
			int index = indexOfOrderId(orderId);
			if(index==-1){
				L2:do{
					System.out.println();
					System.out.print("Invalid order ID. Do you want to enter again? (Y/N) >");
					char op = input.next().charAt(0);
					if(op=='Y' || op=='y'){
						continue L1;
					}else if(op=='N' || op=='n'){
						break L1;
					}else{
						System.out.println("\t Invalid input...");
						continue L2;
					}	
				}while(true);
			}else{
				double orderValue = burgerArray[index].getQuantity()*Burger.BURGERPRICE;
				String orderStatus = burgerArray[index].getOrderStatus()==0? "Preparing": burgerArray[index].getOrderStatus()==1? "Delivered" : "Cancelled";
				System.out.println();
				System.out.println("------------------------------------------------------------------------");
				System.out.println("| OrderID   CustomerID  Name        Quantity  OrderValue  OrderStatus  |");
				System.out.println("------------------------------------------------------------------------");
				System.out.printf ("| %-10s%-12s%-12s%-10d%-12.2f%-12s |%n",burgerArray[index].getOrderId(), burgerArray[index].getCustomerId(), burgerArray[index].getCustomerName(), burgerArray[index].getQuantity(), orderValue, orderStatus);
				System.out.println("------------------------------------------------------------------------");				
			}		
			L2:do{
				System.out.println();
				System.out.print("Do you want to search another order details ? (Y/N) >");
				char op = input.next().charAt(0);
				if(op=='Y' || op=='y'){
					continue L1;
				}else if(op=='N' || op=='n'){
					break L1;
				}else{
					System.out.println("\t Invalid input...");
					continue L2;
				}	
			}while(true);	
		}while(true);
	}
	
	//---[04] SEARCH CUSTOMER
	public static void searchCustomer(){
		L1:do{
			clearConsole();
			Scanner input = new Scanner(System.in);
			System.out.println("----------------------------------------------------------------");
			System.out.println("|                 SEARCH CUSTOMER DETAILS                      |");
			System.out.println("----------------------------------------------------------------");			
			L2:do{
				System.out.println();
				System.out.print("Enter customer ID : ");
				String custId = input.next();
				//check validation
				boolean validCustId = isValidCustomerId(custId);
				if(!validCustId){
					System.out.println();
					System.out.println("Invalid customer ID input...");
					continue L2;
				}else{			
					//search entered custId is available in existing custIdArray
					int index = indexOfCustomerId(custId);
					if(index==-1){	
						System.out.println();			
						System.out.println("\t This customer ID is not added yet...");
					}else{
						//Print customer ID & Name
						System.out.println();
						System.out.println("Customer ID   : "+burgerArray[index].getCustomerId());
						System.out.println("Customer Name : "+burgerArray[index].getCustomerName());
						System.out.println();
						//Print Customer's order details
						System.out.println("Customer Order Details");
						System.out.println("======================");
						System.out.println();
						System.out.println("------------------------------------------------");
						System.out.println("| OrderID   Quantity  OrderValue  OrderStatus  |");
						System.out.println("------------------------------------------------");					
						for(int i=0; i<burgerArray.length; i++){
							if(burgerArray[i].getCustomerId().equalsIgnoreCase(custId)){
								String orderStatus = burgerArray[i].getOrderStatus()==0? "Preparing": burgerArray[i].getOrderStatus()==1? "Delivered" : "Cancelled";
								System.out.printf("| %-10s%-10d%-12.2f%-12s |%n",burgerArray[i].getOrderId(), burgerArray[i].getQuantity(), (double)burgerArray[i].getQuantity()*Burger.BURGERPRICE, orderStatus);
							}
						}
						System.out.println("------------------------------------------------");				
					}
					L3:do{
						System.out.println();
						System.out.print("Do you want to search another customer details ? (Y/N) >");
						char op = input.next().charAt(0);
						if(op=='Y' || op=='y'){
							continue L1;
						}else if(op=='N' || op=='n'){
							break L1;
						}else{
							System.out.println("\t Invalid input...");
							continue L3;
						}	
					}while(true);
				}
			}while(true);
		}while(true);
	}
	
	//---[05] VIEW ORDERS
	public static void viewOrders(){
		L1:do{
			clearConsole();
			Scanner input = new Scanner(System.in);
			System.out.println("----------------------------------------------------------------");
			System.out.println("|                      VIEW ORDER LIST                         |");
			System.out.println("----------------------------------------------------------------");
			System.out.println();
			System.out.println("\t[1] Delivered Orders");
			System.out.println("\t[2] Preparing Orders");
			System.out.println("\t[3] Canceled Orders");
			System.out.println("\t[4] All Order details");
			System.out.println();
			System.out.print("Enter can option to continue > ");
			String opStr = input.next();
			boolean validOption = validOptionCharacter(opStr);
			
			if(!validOption){
				L2:do{
					System.out.println();
					System.out.println("\t Invalid option input...");
					System.out.println();
					System.out.print("Do you want to input option again (Y/N) ? ");
					char op = input.next().charAt(0);
					if(op=='Y' || op=='y'){
						continue L1;
					}else if(op=='N' || op=='n'){
						break L1;
					}else{
						continue L2;
					}
				}while(true);
			}else{
				char op = opStr.charAt(0);
				if(op=='1'){
					clearConsole();
					System.out.println("----------------------------------------------------------------");
					System.out.println("|                    DELIVERED ORDERS                          |");
					System.out.println("----------------------------------------------------------------");
					System.out.println();
					System.out.println("--------------------------------------------------------------");
					System.out.println("  OrderID   CustomerID     Name        Quantity   OrderValue  ");
					System.out.println("--------------------------------------------------------------");				
					for(int i=0; i<burgerArray.length; i++){
						if(burgerArray[i].getOrderStatus()==1){
							System.out.printf ("  %-10s%-15s%-12s  %-8d%10.2f  %n",burgerArray[i].getOrderId(), burgerArray[i].getCustomerId(), burgerArray[i].getCustomerName(), burgerArray[i].getQuantity(), (double)burgerArray[i].getQuantity()*Burger.BURGERPRICE);
							System.out.println("--------------------------------------------------------------");	
						}
					}
				}else if(op=='2'){
					clearConsole();
					System.out.println("----------------------------------------------------------------");
					System.out.println("|                    PREPARING ORDERS                          |");
					System.out.println("----------------------------------------------------------------");
					System.out.println();
					System.out.println("--------------------------------------------------------------");
					System.out.println("  OrderID   CustomerID     Name        Quantity   OrderValue  ");
					System.out.println("--------------------------------------------------------------");				
					for(int i=0; i<burgerArray.length; i++){
						if(burgerArray[i].getOrderStatus()==0){							
							System.out.printf ("  %-10s%-15s%-12s  %-8d%10.2f  %n",burgerArray[i].getOrderId(), burgerArray[i].getCustomerId(), burgerArray[i].getCustomerName(), burgerArray[i].getQuantity(), (double)burgerArray[i].getQuantity()*Burger.BURGERPRICE);
							System.out.println("--------------------------------------------------------------");	
						}
					}
				}else if(op=='3'){
					clearConsole();
					System.out.println("----------------------------------------------------------------");
					System.out.println("|                     CANCELLED ORDERS                         |");
					System.out.println("----------------------------------------------------------------");
					System.out.println();
					System.out.println("--------------------------------------------------------------");
					System.out.println("  OrderID   CustomerID     Name        Quantity   OrderValue  ");
					System.out.println("--------------------------------------------------------------");				
					for(int i=0; i<burgerArray.length; i++){
						if(burgerArray[i].getOrderStatus()==2){
							System.out.printf ("  %-10s%-15s%-12s  %-8d%10.2f  %n",burgerArray[i].getOrderId(), burgerArray[i].getCustomerId(), burgerArray[i].getCustomerName(), burgerArray[i].getQuantity(), (double)burgerArray[i].getQuantity()*Burger.BURGERPRICE);
							System.out.println("--------------------------------------------------------------");	
						}
					}
				}else if(op=='4'){
					clearConsole();
					System.out.println("----------------------------------------------------------------------------");
					System.out.println("|                           All ORDER DETAILS                              |");
					System.out.println("----------------------------------------------------------------------------");
					System.out.println();
					System.out.println("----------------------------------------------------------------------------");
					System.out.println("  OrderID   CustomerID     Name        Quantity   OrderValue    OrderStatus");
					System.out.println("----------------------------------------------------------------------------");				
					for(int i=0; i<burgerArray.length; i++){
						String orderStatus = burgerArray[i].getOrderStatus()==0? "Preparing": burgerArray[i].getOrderStatus()==1? "Delivered" : "Cancelled";
						System.out.printf ("  %-10s%-15s%-12s  %-8d%10.2f  %14s%n",burgerArray[i].getOrderId(), burgerArray[i].getCustomerId(), burgerArray[i].getCustomerName(), burgerArray[i].getQuantity(), (double)burgerArray[i].getQuantity()*Burger.BURGERPRICE, orderStatus);
						System.out.println("----------------------------------------------------------------------------");
					}
				}else{
					System.out.println();
					System.out.println("\t Invalid option input...");
				}				
			}
			L2:do{				
				System.out.println();
				System.out.print("Do you want to go to Homepage ? (Y/N) > ");
				char op = input.next().charAt(0);
				if(op=='Y' || op=='y'){
					break L1;
				}else if(op=='N' || op=='n'){
					continue L1;
				}else{
					System.out.println("\t Invalid option input...");
					continue L2;
				}
			}while(true);
		}while(true);
	}
	
	//---[06] UPDATE ORDER DETAILS
	public static void updateOrderDetails(){
		L1:do{
			clearConsole();
			Scanner input = new Scanner(System.in);
			System.out.println("----------------------------------------------------------------");
			System.out.println("|                   UPDATE ORDER DETAILS                       |");
			System.out.println("----------------------------------------------------------------");
			System.out.println();
			System.out.print("Enter order ID : ");
			String orderId = input.next();
			//search entered orderId is available in existing orderIdArray
			int index = indexOfOrderId(orderId);
			if(index==-1){
				System.out.println();
				System.out.println("Invalid order ID...");
			}else{
				if(burgerArray[index].getOrderStatus()==1){
					System.out.println("\nThis order is already delivered...You can not update this order...");
				}else if(burgerArray[index].getOrderStatus()==2){
					System.out.println("\nThis order is already cancelled...You can not update this order...");
				}else{
					//Display the current details(If entered orderID is valid and status==prepairing
					System.out.println();
					System.out.println("Order ID     : "+burgerArray[index].getOrderId());
					System.out.println("Customer ID  : "+burgerArray[index].getCustomerId());
					System.out.println("Name         : "+burgerArray[index].getCustomerName());
					System.out.println("Quantity     : "+burgerArray[index].getQuantity());
					System.out.println("Order Value  : "+(double)burgerArray[index].getQuantity()*Burger.BURGERPRICE);
					System.out.println("Order Status : "+(burgerArray[index].getOrderStatus()==0? "Preparing": burgerArray[index].getOrderStatus()==1? "Delivered" : "Cancelled"));
					System.out.println();
					System.out.println("What do you want to update > ");
					System.out.println("\t (01) Quantity");
					System.out.println("\t (02) Status");
					L2:do{
						System.out.println();
						System.out.print("Enter an option > ");
						int op = input.nextInt();
						if(op==1){
							//UPDATE QUANTITY
							clearConsole();
							System.out.println("Quantity update");
							System.out.println("===============");
							System.out.println();
							System.out.println("Order ID     : "+burgerArray[index].getOrderId());
							System.out.println("Customer ID  : "+burgerArray[index].getCustomerId());
							System.out.println("Name         : "+burgerArray[index].getCustomerName());
							L3:do{
								System.out.println();
								System.out.print("Enter your quantity update value : ");
								int qty = input.nextInt();
								if(!(qty>0)){
									System.out.println();
									System.out.println("\t Invalid quantity input...");	
									continue L3;							
								}else{
									burgerArray[index].setQuantity(qty);
									System.out.println();
									System.out.println("\t Update order quantity successfully...!");
									System.out.println();
									System.out.println("new order quantity : "+burgerArray[index].getQuantity());
									System.out.println("new order value    : "+(double)burgerArray[index].getQuantity()*Burger.BURGERPRICE);								
									break L3;
								}
							}while(true);							
							break L2;
						}else if(op==2){
							//UPDATE STATUS
							clearConsole();
							System.out.println("Status update");
							System.out.println("===============");
							System.out.println();
							System.out.println("Order ID     : "+burgerArray[index].getOrderId());
							System.out.println("Customer ID  : "+burgerArray[index].getCustomerId());
							System.out.println("Name         : "+burgerArray[index].getCustomerName());
							System.out.println();
							System.out.println("\t (0) Cancel");
							System.out.println("\t (1) Preparing");
							System.out.println("\t (2) Delivered");							
							L3:do{
								System.out.println();
								System.out.print("Enter new order status : ");
								int status = input.nextInt();
								if(status==0){
									burgerArray[index].setOrderStatus(Burger.CANCEL);
								}else if(status==1){
									burgerArray[index].setOrderStatus(Burger.PREPARING);														
								}else if(status==2){
									burgerArray[index].setOrderStatus(Burger.DELIVERED);																
								}else{
									System.out.println();
									System.out.println("\t Invalid status input...");	
									continue L3;							
								}
								System.out.println();
								System.out.println("\t Update order status successfully...\n");
								System.out.println("new order status - "+(burgerArray[index].getOrderStatus()==0? "Preparing": burgerArray[index].getOrderStatus()==1? "Delivered" : "Cancelled"));
								break L3;
							}while(true);							
							break L2;
						}else{
							System.out.println();
							System.out.println("\t Invalid option....");
							continue L2;
						}		
					}while(true);			
				}				
			}			
			L2:do{
				System.out.println();
				System.out.print("Do you want update another order details ? (Y/N) >");
				char op = input.next().charAt(0);
				if(op=='Y' || op=='y'){
					continue L1;
				}else if(op=='N' || op=='n'){
					break L1;
				}else{
					System.out.println("\t Invalid input...");
					continue L2;
				}	
			}while(true);
		}while(true);
	}
	
	//--- search isExsisting
	public static boolean searcIsExsist(String[] ar, String data){
		for(int i=0; i<ar.length; i++){
			if(ar[i].equalsIgnoreCase(data)){
				return true;
			}
		}
		return false;
	}
	
	//--- Extend Array
	public static void extendArray(){
		Burger[] tempBurgerArray  = new Burger[burgerArray.length+1];	
		
		//copy elements
		for(int i=0; i<burgerArray.length; i++){
			tempBurgerArray[i] = burgerArray[i];			
		}
		burgerArray = tempBurgerArray;
	}
	
	//--- search Index (orderId)
	public static int indexOfOrderId(String orderId){
		for(int i=0; i<burgerArray.length; i++){
			if(burgerArray[i].getOrderId().equalsIgnoreCase(orderId)){
				return i;
			}
		}
		return -1;
	}
	
	//--- search Index (customerId)
	public static int indexOfCustomerId(String custId){
		for(int i=0; i<burgerArray.length; i++){
			if(burgerArray[i].getCustomerId().equalsIgnoreCase(custId)){
				return i;
			}
		}
		return -1;
	}
	
	//--- customerId Validation
	public static boolean isValidCustomerId(String custId){
		// get confirmation all are numbers
		for(int i=0; i<custId.length(); i++){
			if(!(custId.charAt(i)>=48 && custId.charAt(i)<=57)){
				return false;
			}
		}		
		// all digits are number -> check length must be 10 & 1st digit is 0
		if(!(custId.length()==10 && custId.charAt(0)=='0')){
			return false;
		}
		//check code(1st 3 digit) is Sri lankan network numbers
		String code = custId.substring(0,3);
		if(code.equals("077")||code.equals("074")||code.equals("076")||code.equals("071")||code.equals("070")||code.equals("072")||code.equals("078")||code.equals("075")){
			return true; //valid cutsomer ID
		}else{
			return false;
		}
	}
	
	//--- orderID generator
	public static String orderIdGenerator(){
		if(burgerArray.length==0){
			return "B0001";
		}else{
			int num = Integer.parseInt(burgerArray[burgerArray.length-1].getOrderId().substring(1));
			return String.format("B%04d",++num);
		}
	}
	
	//--- Valid Option Character
	public static boolean validOptionCharacter(String opStr){
		// check it is a numaric character
		if(opStr.length()==1 && (opStr.charAt(0)>=48 && opStr.charAt(0)<=57)){
			return true;
		}else{
			return false;
		}
	}	
	
	//--- EXIT METHOD
	public static void exit(){
		clearConsole();
		System.out.println("\n\t\tYou left the program...\n");
		System.exit(0);
	}	
	
	//--- CLEAR CONSOLE METHOD
	public final static void clearConsole() {
		try{
			final String os =
			System.getProperty("os.name");
			if(os.contains("Windows")){
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		}catch(final Exception e) {
			e.printStackTrace();
			// Handle any exceptions
		}
	}
}
