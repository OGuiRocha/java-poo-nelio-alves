package entities;

public class CurrencyConverter {
	
	public static double dollarPrice;
	public static double dollarBeBought;
	
	public static final double IOF = 0.06;
	
	public static double dollarToRealConverter() {
		return dollarPrice * dollarBeBought + (dollarPrice * dollarBeBought * IOF);
	}
}
