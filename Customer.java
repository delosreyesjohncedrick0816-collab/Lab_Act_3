package lab_act_3;

public class Customer {
	String name;
	int points;
	
	static int totalCustomer;
	
	Customer(){
		this.name="Unknown";
		this.points=0;
		totalCustomer++;
		
		
	}
	Customer(String name) {
		this.name=name;
		this.points=0;
		totalCustomer++;
	}
	
	Customer(String name, int points) {
		this.name=name;
		this.points=points;
		totalCustomer++;
	}
		
	void addPoints(int newpoints) {
		points += newpoints;
		System.out.println(name+" earned "+newpoints+" Total points: "+points);
	}
		
	void redeemReward() {
		if (points>=100) {
			points-=100;
			System.out.println("Congratulations! "+name+" you redeem a free drink!");
			System.out.println("Remaining points: "+points);
					
		}
		else { 
			System.out.println(name+" does not have enough points to redeem a drink.");
		}
	}
	void displayCustomerInfo() {
		System.out.println("Name: "+name+" Points: "+points);
		System.out.println("------------------------------");
		
	}
	static void displayTotalCustomer() {
		System.out.println("Total customer: "+totalCustomer);
	}
	static void getAllowedRewardRedemption(Customer c) {
		int rewards=c.points/100;
		System.out.println(c.name+" can redeem "+rewards);
	}
	

}
