
public class Exp8_store {

	public static void main(String[] args) {

		
		Exp8_food plane = new Exp8_food();
		
		plane.name = "ハンバーガー";
		plane.value = 190;
		plane.calories = 259;
		
		System.out.println("品名:" + plane.name 
				+" 値段:" + plane.value 
				+ "円 カロリー:"
				+ plane.calories + "kcal");
		
		Exp8_food tsukimi = new Exp8_food();
		
		tsukimi.name = "月見バーガー";
		tsukimi.value = 440;
		tsukimi.calories = 401;
		
		System.out.println("品名:" + tsukimi.name 
				+ " 値段:" + tsukimi.value 
				+ "円 カロリー:" 
				+ tsukimi.calories + "kcal");
		
		Exp8_food newProduct = new Exp8_food();
		System.out.println("品名:" + newProduct.name 
				+ " 値段:" + newProduct.value 
				+ "円 カロリー:" 
				+ newProduct.calories + "kcal");
	}
}













