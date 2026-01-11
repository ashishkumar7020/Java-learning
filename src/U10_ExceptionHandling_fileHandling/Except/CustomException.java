package U10_ExceptionHandling_fileHandling.Except;

public class CustomException extends Exception{
    private double d ;

    public CustomException(double d){
        this.d= d;
    }
    public String getMessage(){
        return "The temp ("+d+"C) isn't in the normal range .";
    }

    public double getD(){
        return d ;
    }

    static void main() {

        double temp = 50.0;
        try {
            if (temp < 0 || temp > 45) {
                throw new CustomException(temp);
            }
            System.out.println("Temperature is normal :");
        }catch (CustomException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("ENd");
        }

    }




}
