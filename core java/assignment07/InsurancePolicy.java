package assignment07;

import java.util.Scanner;

abstract class InsurancePolicy {
	String policyHolderName;
	double basePremium;
	InsurancePolicy() {
		super();
		this.basePremium=00;
		this.policyHolderName="NA";
	}
	
	InsurancePolicy(String policyHolderName, double basePremium) {
		super();
		this.policyHolderName = policyHolderName;
		this.basePremium = basePremium;
	}


	String getPolicyHolderName() {
		return policyHolderName;
	}
	void setPolicyHolderName(String policyHolderName) {
		this.policyHolderName = policyHolderName;
	}
	double getBasePremium() {
		return basePremium;
	}
	void setBasePremium(double basePremium) {
		this.basePremium = basePremium;
	}
	
	abstract double calculatePremium();
	
	void  PolicyDetails() 
	{
		System.out.println("policy Holder Name: "+this.policyHolderName);
		System.out.println("basePremium: "+this.basePremium);
		System.out.println();
	}

}
//abstract super class end;

class CarInsurance extends InsurancePolicy {
	double carAgeInYears;
	boolean hadAccidentInLastYear;
	double carValue;
	CarInsurance() {
		super();
		this.carAgeInYears=00;
		this.hadAccidentInLastYear=false;
		this.carValue=00;
		
	}
	CarInsurance(String policyHolderName, double basePremium,double carAgeInYears,boolean hadAccidentInLastYear,double carValue) {
		super(policyHolderName,basePremium);
		this.carAgeInYears=carAgeInYears;
		this.hadAccidentInLastYear=hadAccidentInLastYear;
		this.carValue=carValue;
	
	}
	double getCarAgeInYears() {
		return carAgeInYears;
	}
	void setCarAgeInYears(double carAgeInYears) {
		this.carAgeInYears = carAgeInYears;
	}
	boolean getHadAccidentInLastYear() {
		return hadAccidentInLastYear;
	}
	void setHadAccidentInLastYear(boolean hadAccidentInLastYear) {
		this.hadAccidentInLastYear= hadAccidentInLastYear;
	}
	double getCarValue() {
		return carValue;
	}
	void setCarValue(double carValue) {
		this.carValue = carValue;
	}

	@Override
	double calculatePremium() {
		double premium = basePremium;
		if(carAgeInYears<=3)
		{
			premium += basePremium * 0.10;
		}
		else
		{
			if(carAgeInYears<=7)
			{
				premium += basePremium * 0.20;
			}
			else
			{
				premium += basePremium * 0.30;
			}	
		}
		if(hadAccidentInLastYear==true)
		{
			premium += basePremium * 0.25;
		}
		else
		{
			premium -= basePremium * 0.10;
		}
		if(carValue>1000000)
		{
			premium += 2000;
		}
		return premium;
	}	
	
}
//class carinsurane class end here..
class HealthInsurance extends InsurancePolicy{
	int age;
	boolean isSmoker;
	boolean hasPreExistingDisease;
	
	HealthInsurance() {
		super();
		this.age=00;
		this.isSmoker=false;
		this.hasPreExistingDisease=false;
	}
	
	HealthInsurance(String policyHolderName, double basePremium, int age, boolean isSmoker, boolean hasPreExistingDisease) {
		super(policyHolderName, basePremium);
		this.age=age;
		this.isSmoker=isSmoker;
		this.hasPreExistingDisease=hasPreExistingDisease;
		
	}

	int getAge() {
		return age;
	}

	void setAge(int age) {
		this.age = age;
	}

	boolean isSmoker() {
		return isSmoker;
	}

	void setSmoker(boolean isSmoker) {
		this.isSmoker = isSmoker;
	}

	boolean isHasPreExistingDisease() {
		return hasPreExistingDisease;
	}

	void setHasPreExistingDisease(boolean hasPreExistingDisease) {
		this.hasPreExistingDisease = hasPreExistingDisease;
	}

	@Override
	double calculatePremium() {
		double premium=basePremium;
		if(age<30)
		{
			premium += basePremium * 0.10;
		}
		else {
			if(age<45)
			{
				premium += basePremium * 0.25;
			}
			else
			{
				 premium += basePremium * 0.40;
			}
		}
		
		if(isSmoker==true)
		{
			premium += basePremium * 0.30;
		}
		else {
			premium -= basePremium * 0.05;
		}
		
		 if (hasPreExistingDisease == true) {
		        premium += basePremium * 0.20;
		    }
		return premium;
	}
		
}
class Insurance{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InsurancePolicy policy = null;

        System.out.println("01. Car Insurance");
        System.out.println("02. Health Insurance");

        System.out.print("Enter your choice: ");
        int num = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Policy Holder Name: ");
        String policyHolderName = sc.nextLine();

        System.out.print("Enter Base Premium: ");
        double basePremium = sc.nextDouble();

        switch (num) {

        case 1:

            System.out.print("Enter Car Age in Years: ");
            double carAgeInYears = sc.nextDouble();

            System.out.print("Had Accident in Last Year (true/false): ");
            boolean hadAccidentInLastYear = sc.nextBoolean();

            System.out.print("Enter Car Value: ");
            double carValue = sc.nextDouble();

            policy = new CarInsurance(
                policyHolderName,
                basePremium,
                carAgeInYears,
                hadAccidentInLastYear,
                carValue
            );

            break;

        case 2:

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Are you a Smoker (true/false): ");
            boolean isSmoker = sc.nextBoolean();

            System.out.print("Have Pre-Existing Disease (true/false): ");
            boolean hasPreExistingDisease = sc.nextBoolean();

            policy = new HealthInsurance(
                policyHolderName,
                basePremium,
                age,
                isSmoker,
                hasPreExistingDisease
            );

            break;

        default:
            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        System.out.println("\n===== POLICY DETAILS =====");

        policy.PolicyDetails();

        System.out.println("Final Premium: " + policy.calculatePremium());

        sc.close();
    }
}













