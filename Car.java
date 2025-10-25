public class Car {
	private int id;
	private String brand;
	private String model;
	private int year;
	private String color;
	private double price;
	private String registrationnumber;

	public Car(int id, String brand, String model, int year, String color, double price, String registrationnumber){
		this.id = id;
		this.brand = brand;
		this.model = model;
		this.year = year;
		this.color = color;
		this.price = price;
		this.registrationnumber = registrationnumber;
	}
	public int getID() {
		return id;
	}
	public void setID(int id) {
		this.id = id;
	}
        public int getBRAND() {
                return brand;
        }
        public void setBRAND(String brand) { 
                this.brand = brand;
        }
        public int getMODEL() {
                return model;
        }
        public void setMODEL(String model) { 
                this.model = model;
        }
        public int getYEAR() {
                return year;
        }
        public void setYEAR(int year) { 
                this.year = year;
        }
        public int getCOLOR() {
                return color;
        }
        public void setCOLOR(String color) { 
                this.color = color;
        }
        public int getPRICE() {
                return price;
        }
        public void setPRICE(double price) { 
                this.price = price;
        }
        public int getREGISTRATIONNUMBER() {
                return registrationnumber;
        }
        public void setREGISTRATIONNUMBER(String registrationnumber) { 
                this.registrationnumber = registrationnumber;
        }

}
