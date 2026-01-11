package U7_ControlStatements_Math_String.StringClass;

public class Car_toString {
    int noOfWheels;
    int noOfDoors;
    int maxSpeed;
    String name;
    String modelNumber;
    String company;


    public Car_toString(int noOfWheels, int noOfDoors, int maxSpeed, String name, String modelNumber, String company) {
        this.noOfWheels = noOfWheels;
        this.noOfDoors = noOfDoors;
        this.maxSpeed = maxSpeed;
        this.name = name;
        this.modelNumber = modelNumber;
        this.company = company;
    }


    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Car_toString{");
        sb.append("noOfWheels=").append(noOfWheels);
        sb.append(", noOfDoors=").append(noOfDoors);
        sb.append(", maxSpeed=").append(maxSpeed);
        sb.append(", name='").append(name).append('\'');
        sb.append(", modelNumber='").append(modelNumber).append('\'');
        sb.append(", company='").append(company).append('\'');
        sb.append('}');
        return sb.toString();
    }

    static void main() {
        Car_toString swift = new Car_toString(4,4,
                120,"Swift",
                "SW876", "Maruti");
        System.out.println(swift.toString());
        System.out.println("Car".length());

    }



}
