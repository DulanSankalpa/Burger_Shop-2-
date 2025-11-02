import java.util.*;
class Burger{
	
	public static final int BURGER=500;
	
	public static final int PREPARING=0;
	public static final int DELIVERED=1;
	public static final int CANCELED=2;
	
	private  String OrderID;
	private  String CustID;
	private  String CustNAME;
	private  int OrderQTY;
	private  int OrderSTATUS;
	
	public Burger(){
		
	}
	
	public Burger(String OrderID,String CustID,String CustNAME,int OrderQTY){
		
		this.OrderID=OrderID;
		this.CustID=CustID;
		this.CustNAME=CustNAME;
		this.OrderQTY=OrderQTY;
		this.OrderSTATUS=PREPARING;
		
	}
	public String getstatusname(int status){
		
		if(status==PREPARING){
			return "PREPARING";
		}
		else if(status==DELIVERED){
			return "DELIVERED";
		}else if(status==CANCELED){
			return "CANCELED";
		}else{
			return "UNKNOWN";
		}
		
	}
	public void setstatus(int status){
		OrderSTATUS=status;
	}
	public void setqty(int qty){
		OrderQTY=qty;
	}
	public String ToString(){
		
		return OrderID+"\t"+CustID+"\t"+CustNAME+"\t"+OrderID+"\t"+OrderQTY+"\t"+OrderSTATUS;
	}
	public String getOrderID(){
		return OrderID;
	}
	public String getCustID(){
		return CustID;
	}
	public String getCustName(){
		return CustNAME;
		
	}
	public int getOrderQty(){
		return OrderQTY;
	}
	public String getStatus(){
		return getstatusname(OrderSTATUS);
	}
	public int getstatuscode(){
		return OrderSTATUS;
	}
}
class BurgerShop{
	public static Burger[] shop=new Burger[]{
		
		new Burger("B0001","0769102749","Dulan",5),
		new Burger("B0002","0769102750","Sankalpa",6),
		new Burger("B0003","0769102755","Ashan",2),
		new Burger("B0004","0769102755","Ashan",2),
		
		};
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("---------------------------------------");
			System.out.println("|              iHungry Burger          |");
			System.out.println("---------------------------------------");
			System.out.println();
			System.out.println("[1] Place Order     [2]Search Best Customer");
			System.out.println("[3] Search Order    [4]Search Customer");
			System.out.println("[5] View Orders	    [6] Update Order Details");
			System.out.println("[7] Exit");
			System.out.println();
			System.out.print("Enter an option to continue > ");
			int op=input.nextInt();
			if(op==1){
				pleaceorder();
			}else if(op==2){
				bestcustomer();
			}else if(op==3){
				selectorderdetails();
			}else if(op==4){
				Searchcustomer();
			}else if(op==5){
				vieworder();
			}else if(op==6){
				updateorder();
			}else if(op==7){
				return;
			}else{
				System.out.println("Wrong Input....");
				continue L1;
			}
		}while(true);	
	}
	public static void bestcustomer(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("-------------------------------------------");
			System.out.println("|               BEST Customer              |");
			System.out.println("--------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.println("----------------------------------------------");
			System.out.println("CustomerID      Name                 Total");
			System.out.println("----------------------------------------------");
			
			String[] DoublicateRemoveName=new String[0];
			
			for (int i = 0; i < shop.length; i++)
			{
				if(!check(DoublicateRemoveName,shop[i].getCustName())&& shop[i].getstatuscode()==Burger.DELIVERED){
					String[] tempname=new String[DoublicateRemoveName.length+1];
					for (int j = 0; j < DoublicateRemoveName.length; j++)
					{
						tempname[j]=DoublicateRemoveName[j];
					}
					DoublicateRemoveName=tempname;
					DoublicateRemoveName[DoublicateRemoveName.length-1]=shop[i].getCustName();
				}
			}
			
			String[] DoublicateCustId=new String[0];
			
			for (int i = 0; i < shop.length; i++)
			{
				if(!checkCustId(DoublicateCustId,shop[i].getCustID())){
					String[] tempcust=new String[DoublicateCustId.length+1];
					for (int j = 0; j < DoublicateCustId.length; j++)
					{
						tempcust[j]=DoublicateCustId[j];
					}
					DoublicateCustId=tempcust;
					DoublicateCustId[DoublicateCustId.length-1]=shop[i].getCustID();
					
				}
			}
			
			int[] TotalAmount=new int[DoublicateRemoveName.length];
			
			for (int i = 0; i < DoublicateRemoveName.length; i++)
			{
				int total=0;
				for (int j = 0; j < shop.length; j++)
				{
					if(DoublicateRemoveName[i].equalsIgnoreCase(shop[j].getCustName())){
						total+=shop[j].getOrderQty()*Burger.BURGER;
					}
				}
				TotalAmount[i]=total;
			}
			
			for (int i = TotalAmount.length-1 ; i > 0; i--)
			{
				for (int j = 0; j < i; j++)
				{
					if(TotalAmount[j] < TotalAmount[j+1]){
						int temp = TotalAmount[j];
						TotalAmount[j]=TotalAmount[j+1];
						TotalAmount[j+1]=temp;
						
						
						String tempn =  DoublicateRemoveName[j];
						DoublicateRemoveName[j]=DoublicateRemoveName[j+1];
						DoublicateRemoveName[j+1]=tempn;
						
						String tempnum = DoublicateCustId[j];
						DoublicateCustId[j]=DoublicateCustId[j+1];
						DoublicateCustId[j+1]=tempnum;
					}
				}
				
			}
			
			for (int i = 0; i < TotalAmount.length; i++)
			{
				System.out.println(DoublicateCustId[i]+"\t"+DoublicateRemoveName[i]+"\t              "+TotalAmount[i]);
				System.out.println("----------------------------------------------");
			}
			
			
			L5:do{
					System.out.println();
					System.out.print("Do you want to Go to HomePage  (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						break L1;
					}else if(op=='N'|op=='n'){
						continue L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
			
			
			
		}while(true);
	}
	public static boolean checkCustId(String[] DoublicateCustId,String CustID){
		
		for (int i = 0; i < DoublicateCustId.length; i++)
		{
			if(DoublicateCustId[i].equals(CustID)){
				return true;
			}
		}
		return false;
		
		
	}
	public static boolean check(String[] DoublicateRemoveName,String name){
		
		for (int i = 0; i < DoublicateRemoveName.length; i++)
		{
			if(DoublicateRemoveName[i].equalsIgnoreCase(name)){
				return true;
			}
		}
		return false;
		
		
	}
	public static void updateorder(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("---------------------------------------");
			System.out.println("           UPDATE ORDER DETAILS        ");
			System.out.println("---------------------------------------");
			System.out.println();
			System.out.print("Enter order Id : ");
			String OrderId = input.next();
			int index = indexOfDetails(OrderId);
			String ORDERID="";
			String custID="";
			String custName="";
			int OrderQty;
			String OrderStatus;
			if(index!=-1){
				
				ORDERID=shop[index].getOrderID();
				custID=shop[index].getCustID();
				custName=shop[index].getCustName();
				OrderQty=shop[index].getOrderQty();
				OrderStatus=shop[index].getStatus();
				
				System.out.println();
				System.out.println("OrderID       : "+ORDERID);
				System.out.println("CustomerID    : "+custID);
				System.out.println("Name          : "+custName);
				System.out.println("Quantity      : "+OrderQty);
				System.out.println("OrderValue    : "+OrderQty*Burger.BURGER);
				System.out.println("OrderStatus   : "+OrderStatus);
				
				System.out.println();
				System.out.println("What do you want to update ? ");
				System.out.println("\t(01) Quantity");
				System.out.println("\t(02) Status");
				System.out.println();
				System.out.print("Enter your option : ");
				int op=input.nextInt();
				if(op==1){
					System.out.println();				
					System.out.println("Quantity Update");				
					System.out.println("================");				
					System.out.println();				
					System.out.println("OrderID      : "+ORDERID);				
					System.out.println("CustomerID   : "+custID);				
					System.out.println("Name         : "+custName);				
					System.out.println();				
					System.out.print("Enter your quantity update value  : ");
					int qty=input.nextInt();
					shop[index].setqty(qty);
					System.out.println("Added Sucessfull...");
				}else if(op==2){
					System.out.println();				
					System.out.println("Status Update");				
					System.out.println("================");				
					System.out.println();				
					System.out.println("OrderID      : "+ORDERID);				
					System.out.println("CustomerID   : "+custID);				
					System.out.println("Name         : "+custName);				
					System.out.println();	
						System.out.println("\t(0)Preparing");			
						System.out.println("\t(1)Delivered");			
						System.out.println("\t(2)Cancel");			
						System.out.println();			
						System.out.print("Enter new order status  : ");
					int status=input.nextInt();
					shop[index].setstatus(status);
					System.out.println("Added Sucessfull...");
				}else{
					System.out.println("Wrong Input Try Again...");
				}
			}
			
			L5:do{
					System.out.println();
					System.out.print("Do you want to Go to HomePage  (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						break L1;
					}else if(op=='N'|op=='n'){
						continue L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
			
	
			
		}while(true);
	}
	public static int indexOfDetails(String OrderId){
		
		for (int i = 0; i < shop.length; i++)
		{
			if(shop[i].getOrderID().equalsIgnoreCase(OrderId)){
				return i;
			}
		}
		return -1;
	}
	public static void vieworder(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("---------------------------------------");
			System.out.println("|           VIEW ORDER DETAILS         |");
			System.out.println("---------------------------------------");
			System.out.println();
			System.out.println("[1] Delivered Order");
			System.out.println("[2] Preparing Order");
			System.out.println("[3] Cancel Order");
			System.out.println("[4] Exit to Main Menu");
			System.out.println();
			System.out.println("Enter an option to continue > ");
			int select = input.nextInt();
			if(select==1){
				Delivered();
			}else if(select==2){
				PREPARING();
			}else if(select==3){
				CANCELED();
			}else if(select==4){
				break L1;
			}else{
				System.out.println("Wrong Input....");
				continue L1;
			}
		}while(true);		
	}
	public static void Delivered(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("------------------------------------------------------------------");
			System.out.println("|                             DELIVERED ORDER                     |");
			System.out.println("------------------------------------------------------------------");
			System.out.println();
			System.out.println("------------------------------------------------------------------");
			System.out.println(" OrderID    CustomerID       Name          Quantity    OrderValue");
			System.out.println("------------------------------------------------------------------");
			System.out.println();
			for (int i = 0; i < shop.length; i++)
			{
				if(shop[i].getstatuscode() == Burger.DELIVERED){
					System.out.println(shop[i].getOrderID()+"\t     "+shop[i].getCustID()+"\t     "+shop[i].getCustName()+"\t     "+shop[i].getOrderQty()+"\t        "+shop[i].getOrderQty()*Burger.BURGER);
					System.out.println("--------------------------------------------------------------");
				}
			}
			L5:do{
					System.out.println();
					System.out.print("Do you want to Go to HomePage  (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						break L1;
					}else if(op=='N'|op=='n'){
						continue L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
			
		}while(true);
	}
	public static void CANCELED(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("------------------------------------------------------------------");
			System.out.println("|                             CANCELED ORDER                     |");
			System.out.println("------------------------------------------------------------------");
			System.out.println();
			System.out.println("------------------------------------------------------------------");
			System.out.println(" OrderID    CustomerID       Name          Quantity    OrderValue");
			System.out.println("------------------------------------------------------------------");
			System.out.println();
			for (int i = 0; i < shop.length; i++)
			{
				if(shop[i].getstatuscode() == Burger.CANCELED){
					System.out.println(shop[i].getOrderID()+"\t     "+shop[i].getCustID()+"\t     "+shop[i].getCustName()+"\t     "+shop[i].getOrderQty()+"\t        "+shop[i].getOrderQty()*Burger.BURGER);
					System.out.println("--------------------------------------------------------------");
				}
			}
			L5:do{
					System.out.println();
					System.out.print("Do you want to Go to HomePage  (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						break L1;
					}else if(op=='N'|op=='n'){
						continue L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
			
		}while(true);
	}
	public static void PREPARING(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("------------------------------------------------------------------");
			System.out.println("|                             PREPARING ORDER                     |");
			System.out.println("------------------------------------------------------------------");
			System.out.println();
			System.out.println("------------------------------------------------------------------");
			System.out.println(" OrderID    CustomerID       Name          Quantity    OrderValue");
			System.out.println("------------------------------------------------------------------");
			System.out.println();
			for (int i = 0; i < shop.length; i++)
			{
				if(shop[i].getstatuscode() == Burger.PREPARING){
					System.out.println(shop[i].getOrderID()+"\t     "+shop[i].getCustID()+"\t     "+shop[i].getCustName()+"\t     "+shop[i].getOrderQty()+"\t        "+shop[i].getOrderQty()*Burger.BURGER);
					System.out.println("--------------------------------------------------------------");
				}
			}
			L5:do{
					System.out.println();
					System.out.print("Do you want to Go to HomePage  (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						break L1;
					}else if(op=='N'|op=='n'){
						continue L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
			
		}while(true);
	}
	public static void Searchcustomer(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("------------------------------------------");
			System.out.println("|         SEARCH CUSTOMER DETAILS         |");
			System.out.println("-------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.print("CustomerID : ");
			String custID = input.next();
			int index = indexOfCustID(custID);
			String custname="";
			String customerid="";
			if(index!=-1){
				
				custname=shop[index].getCustName();
				customerid=shop[index].getCustID();
				System.out.println();
				System.out.println("CustomerID    - "+customerid);
				System.out.println("Customet Name - "+custname);
				System.out.println();
				System.out.println("Customer Order details");
				System.out.println("=======================");
				System.out.println();
				System.out.println("---------------------------------------");
				System.out.println("Order_ID   Order_Quantity   Total_Value");
				System.out.println("---------------------------------------");
				
				for (int i = 0; i < shop.length; i++)
				{
					if(shop[i].getCustID().equalsIgnoreCase(custID)){
						System.out.println(shop[i].getOrderID()+"\t    "+shop[i].getOrderQty()+"\t\t    "+shop[i].getOrderQty()*Burger.BURGER);
						System.out.println("---------------------------------------");
					}
				}
				
			}
			L5:do{
					System.out.println();
					System.out.print("Do you want to Input Customer ID Again (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						continue L1;
					}else if(op=='N'|op=='n'){
						break L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
		}while(true);
	}
	public static int indexOfCustID(String custID){
		
		for (int i = 0; i < shop.length; i++)
		{
			if(shop[i].getCustID().equalsIgnoreCase(custID)){
				
				return i;
			}
		}
		return -1;
		
		
	}
	public static void selectorderdetails(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("------------------------------------------");
			System.out.println("|           SEARCH ORDER DETAILS          |");
			System.out.println("------------------------------------------");
			System.out.println();
			System.out.print("Enter Order ID : ");
			String orderId = input.next();
			System.out.println();
			int index = indexOfOrderId(orderId);
			if(index!=-1){
				System.out.println("----------------------------------------------------------------------");
				System.out.println("OrderID    CustomerID      Name     Quantity   OrderValue   Status    |");
				System.out.println("-----------------------------------------------------------------------");
				System.out.println(shop[index].getOrderID()+"\t   "+shop[index].getCustID()+"\t   "+shop[index].getCustName()+"\t"+shop[index].getOrderQty()+"\t"+shop[index].getOrderQty()*Burger.BURGER+"\t    "+shop[index].getStatus());
				System.out.println("-----------------------------------------------------------------------");
			}else{
				
				System.out.println("\tInvalid Order ID....");
			}
				L5:do{
					System.out.println();
					System.out.print("Do you want to Input Order ID Again (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						continue L1;
					}else if(op=='N'|op=='n'){
						break L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
		}while(true);
	}
	public static int  indexOfOrderId(String orderId){
		
		for (int i = 0; i < shop.length; i++)
		{
			if(shop[i].getOrderID().equalsIgnoreCase(orderId)){
				return i;
			}
		}
		return -1;
		
	}
	
	public static void pleaceorder(){
		Scanner input=new Scanner(System.in);
		L1:do{
			clearConsole();
			System.out.println("-------------------------------------------");
			System.out.println("|               Please Order               |");
			System.out.println("-------------------------------------------");
			System.out.println();
			System.out.println();
			String orderId = GenOrderId();
			System.out.println("Order ID : "+orderId);
			System.out.println("================");
			System.out.println();
			System.out.print("Enter Customer ID (phone no.) : " );
			String custID = input.next();
			if(!checkID(custID)){
				System.out.println();
				System.out.println("\tCannt Apply Customer Id...");
				System.out.println();
				L5:do{
					System.out.println();
					System.out.print("Do you want to Input Customer ID Again (Y/N) ");
					char op=input.next().charAt(0);
					if(op=='Y'|op=='y'){
						continue L1;
					}else if(op=='N'|op=='n'){
						break L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
			}
			int index = indexOfCustId(custID);
			String CustName = "";
			if(index!=-1){
				CustName = shop[index].getCustName();
				System.out.println("Enter Customer Name           : "+CustName);
			}else {
                System.out.print("Enter Customer Name : ");
                CustName = input.next();
            }
			System.out.print("Enter Burger Quantity         : ");
			int OrderQty = input.nextInt();
			System.out.print("Total Value                   : "+OrderQty*Burger.BURGER);
			System.out.println();
			
			
			L2:do{
				System.out.print("\t\tAre You confirm Order (Y/N )  :  ");
				char op =input.next().charAt(0);
				System.out.println();
				if(op=='y'|| op=='Y'){
					break L2;
				}else{
					L5:do{
					System.out.print("Do you want to retry :");					
					char opt=input.next().charAt(0);
					if(opt=='Y'|opt=='y'){
						continue L1;
					}else if(opt=='N'|opt=='n'){
						break L1;
					}else{
						System.out.println("Wrong Input...");
						continue L5;
					}
				}while(true);
				}
			}while(true);
			
			Burger addBurger=new Burger(orderId,custID,CustName,OrderQty);
			System.out.println();
			System.out.println("\t Added Suscessfull....");
			System.out.println();
			Extend();
			shop[shop.length-1]=addBurger;
			
			L3:do{
				System.out.print("Do you want to place another order (Y/N):");
				char option = input.next().charAt(0);
				System.out.println();
				if(option=='y'||option=='Y'){
					break L1;
				}else if(option=='N'||option=='n'){
					continue L1;
				}else{
					System.out.println("Wrong Input...");
					continue L3;
				}
			}while(true);
		}while(true);
	}
	public static void Extend(){
		Burger[] tempshop=new Burger[shop.length+1];
		for (int i = 0; i < shop.length; i++)
		{
			tempshop[i]=shop[i];			
		}
		shop=tempshop;
	}
	public static int indexOfCustId(String custID){
		
		for (int i = 0; i < shop.length; i++)
		{
			if(shop[i].getCustID().equalsIgnoreCase(custID)){
				return i ;
			}
		}
		return -1;
		
		
		
		
	}
	public static boolean checkID(String custID){
		
		if(custID.length()!=10){
			return false;
		}
		if(custID.charAt(0)!='0'){
			return false;
		}
		for (int i = 0; i < custID.length(); i++)
		{
			if(custID.charAt(i) < 48 || custID.charAt(i) > 57){
				return false;
			}
		}
		return true;
		
	}
	
	public static void clearConsole(){
		try{
			final String os=System.getProperty("os.name");
			if(os.contains("Windows")){
				new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		}catch(final Exception e){
			e.printStackTrace();
		}
	}
	public static String GenOrderId(){
		
		if(shop.length == 0){
			return "B0001";
		}
		String LastOrderId=shop[shop.length-1].getOrderID();
		int getnum = Integer.parseInt(LastOrderId.substring(1));
		String createorderID = String.format("B%04d",getnum+1);
		return createorderID;
	}	
}
