public class Main {
public static void main(String[] args){
	Car[] cars = {
		new Car(1, "Porsche", "911", 1967, "Red", 2500000.0, "AF123CD"),
		new Car(1, "BMW", "M3 GTR", 2001, "Blue/White", 3350000.0, "NFSMW"),
	}
	public static Car[] getCarByBrend(Car[] cars, String brend){
		int count = 0;
		for (Car car : cars) {
			if (car.getBRAND().equalsIgnoreCase(brend)) {
				result[index] = car;
				index++;
			}
		}
		return result;
	}
}
