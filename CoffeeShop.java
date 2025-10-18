package lab_act_3;

public class CoffeeShop {

	public static void main(String[] args) {
		
		// number 1 requirements
		Customer c1=new Customer ("Joseph",200);
		Customer c2=new Customer ("Peter");
		Customer c3=new Customer ();
		
		// number 2 requirements
		c2.addPoints(200);
		c2.addPoints(20);
		
		//number 3 requirements
		c1.redeemReward();
		c2.redeemReward();
		c3.redeemReward();
		
		//number 4 requirements
		c1.displayCustomerInfo();
		c2.displayCustomerInfo();
		c3.displayCustomerInfo();
		Customer.displayTotalCustomer();
		
		//number 5 requirements
		Customer c4=new Customer ("Diane", 50);
		c4.displayCustomerInfo();
		Customer.displayTotalCustomer();
		
		//number 6 requirements
		Customer.getAllowedRewardRedemption(c1);
		Customer.getAllowedRewardRedemption(c2);
		Customer.getAllowedRewardRedemption(c3);
		Customer.getAllowedRewardRedemption(c4);

		
	}

}
