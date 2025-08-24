package entities;

public class Math {
	
	private Double total = 0.00;
	
	public Math() {
	}
	
	public Math(Double num) {
		this.total = num;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}
	
	public void sumTotal(Double num) {
		this.total += num;
	}
	
	public void subtrTotal(Double num) {
		this.total -= num;
	}
	
	public void divTotal(Double num) {
		this.total /= num;
	}
	
	public void multTotal(Double num) {
		this.total *= num;
	}
	
}