package assignment07;

abstract class Payment{
	int paymentId;
	double amount;
	String payerName;
	String status;
	Payment() {
		
		this.paymentId=00;
		this.amount=00;
		this.payerName="NA";
		this.status="pending";
	}
	Payment(int paymentId, double amount, String payerName, String status) {
	
		this.paymentId = paymentId;
		this.amount = amount;
		this.payerName = payerName;
		this.status = status;
	}
	int getPaymentId() {
		return paymentId;
	}
	void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}
	double getAmount() {
		return amount;
	}
	void setAmount(double amount) {
		this.amount = amount;
	}
	String getPayerName() {
		return payerName;
	}
	void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	String getStatus() {
		return status;
	}
	void setStatus(String status) {
		this.status = status;
	}
	
	void printSummary()
	{
		System.out.println("paymenID: "+this.paymentId);
		System.out.println("Amount: "+this.amount);
		System.out.println("payerName: "+this.payerName);
		System.out.println("Status: "+this.status);
	}
	abstract boolean validate();
	abstract void deductAmount();
	abstract void sendNotification();
	final void processMethod()
	{
		if(validate()) {
			deductAmount();
			sendNotification();
			status="success";
			
		}
		else
		{
			status="faild";
			System.out.println("Payment faild!!!");
		}
		
	}
}
class Cardpayment extends Payment{
	String cardnumber;
	String cvv;

	Cardpayment() {
		super();
		this.cardnumber = "NA";
		this.cvv = "NA";
	}
	Cardpayment(int paymentId, double amount, String payerName, String status, String cardnumber, String cvv) {
		super(paymentId, amount, payerName, status);
		this.cardnumber=cardnumber;
		this.cvv=cvv;
	}
	String getCardnumber() {
		return cardnumber;
	}
	void setCardnumber(String cardnumber) {
		this.cardnumber = cardnumber;
	}
	String getCvv() {
		return cvv;
	}
	void setCvv(String cvv) {
		this.cvv = cvv;
	}
	
	boolean validate()
	{
		return cardnumber !=null && cardnumber.matches("\\d{16}")&&
			cvv != null && cvv.matches("\\d{3}") &&
			amount > 0;
	}
	void deductAmount()
	{
		System.out.println("Amount deducted: "+amount);
	}
	void sendNotification()
	{
		System.out.println("send Notification...");
	}
	
}

class UpiPayment extends Payment{
	String upiId;

	UpiPayment() {
		super();
		this.upiId="NA";
	}

	UpiPayment(int paymentId, double amount, String payerName, String status,String upiId) {
		super(paymentId, amount, payerName, status);
		this.upiId=upiId;
	}

	String getUpiId() {
		return upiId;
	}

	void setUpiId(String upiId) {
		this.upiId = upiId;
	}
	
	boolean validate()
	{
	  if( upiId.contains("@") && amount>=1 && amount<100000)
	  {
		  System.out.println("UPI id validation successfully");
		  return true;
	  }
	  else
	  {
	  System.out.println("validation failed!!!");
	  	return false; 
	  }
	  
	}

	 void deductAmount() {
	        System.out.println("UPI Payment: Rs. " + amount +
	                           " deducted successfully.");
	    }
	 
	 void sendNotification() {
	        System.out.println("UPI Payment Notification Sent.");
	    }
}


class Payabstract {

	public static void main(String[] args) {
		Payment[] p1=new Payment[3];
	     p1[0] = new Cardpayment(
	    		 101,
	    	       10000,
	    	        "Rahul",
	    	        "PENDING",
	    	        "1234567890123456",
	    	        "123"
	    );
	    
	    p1[1] = new UpiPayment(
	    		 102,
	                2500,
	                "Amit",
	                "PENDING",
	                "amit@oksbi"
	        );
	    
	    p1[0].processMethod();
	    p1[0].printSummary();
	    
	    p1[1].processMethod();
	    p1[1].printSummary();
	    
	    
	    
	    
	}

}
