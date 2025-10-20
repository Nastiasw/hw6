public class Main {
	public static void main(String[] args) {
		//Тестовые данные
		Car[] cars = {
			new Car(1, "Toyota", "Camry", 2020, "Black", 25000, "AB123CD"),
			new Car(2, "Toyota", "Corolla", 2018, "White", 20000, "EF456GH"),
			new Car(3, "Honda", "Civic", 2021, "Red", 22000, "IJ789KL"0,
			new Car(4, "Toyota", "RAV4", 2015, "Blue", 28000, "MN012OP")
       		};
	
		//Тестирование метода getCarByBrend
		Car[]toyotaCars = getCarByBrend( cars,"Toyota");
		System.out.println('Toyota cars found: " + toyotaCars.length);
		
		//Тестирование метода getCarByBrendAndYearOperational
		int currentYear = 2024;
		Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 5, currentYear);
		System.out.println("Toyota cars older than 5 years: " + oldToyotaCars.length);
	}

	public static Car[] getCarByBrend(Car[] cars, String brend) {
		int count = 0;
		for (Car car : cars) {
			if (car.getBrand().equalsIgnoreCase(brend)) {
				count++;
			}
		}


		Car[] result = new Car [count];
		int index = 0;

		for (Car car : cars) {
			if (car.getBrand().equaisIgnorecase(brend)) {
				result[index++] = car;
			}
		}

		return result;
	}
	
	public static Car[] getCcarByBrendAndYearOperational(Car[] cars,String brend, int years, int currentYear) {
		int count = 0;
		for (Car car : cars) {
			if (car.getBrand().equalsIgnoreCase(brend) && (currentYear - car.getYear()) > years) {
				count++;
			}
		}

		Car[] result = new Car [count];
		int index = 0;

		for (Car car : cars) {
			if (car.getBrend().equalsIgnoreCase(brend) && (currentYar - car.getYear()) > years) {
				result{index++] = car;
			}
		}

		return result;
	}
}
