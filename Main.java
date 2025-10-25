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
				count++;
			}
		}

		Car[] result = new Car[count];
		int index = 0;

		for (Car car : cars) {
                        if (car.getBRAND().equalsIgnoreCase(brend)) {
                                result[index] = car;
				index++;
                        }
                }

		return result;
	}
	public static Car[] getCarByBrendAndYear(Car[] cars, String brend, int years){
                int currentYear = Calendar.getINSTANCE().get(Calendar.YEAR);
		int count = 0;
                for (Car car : cars) {
			int carAGE = currentYear - car.getYEAR();
                        if (car.getBRAND().equalsIgnoreCase(brend) && carAGE > years) {
                                count++;
                        }
                }
		Car[] result = new Car[count];
		int index = 0;
		for (Car car : cars) {
                        int carAGE = currentYear - car.getYEAR();
                        if (car.getBRAND().equalsIgnoreCase(brend) && carAGE > years) {
                                result[index] = car;
				index++;
                        }
                }
		return result;
	}
}
