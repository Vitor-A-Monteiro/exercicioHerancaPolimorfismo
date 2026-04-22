package entities;

public class ImportedProduct  extends Product{

	private Double customFee;

	public ImportedProduct(String name, Double price, Double customFee) {
		super(name, price);
		this.customFee = customFee;
		
	}
	
	
	
	public Double totalPrice(Double customFee){
	this.customFee=customFee;
	 Double totalPrice =(super.price * customFee);
	 return totalPrice;
}
	@Override
	public String priceTag() {
		return super.name +" "+ totalPrice(customFee);
	}
}
