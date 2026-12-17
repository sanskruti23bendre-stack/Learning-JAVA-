public class tryy {
    public static void main(String[] args) {
        try{
            int[] arr = new int[3];
            arr[5] = 10;
                
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("index is out of bounds.");
        }
        catch(Exception e) {
            System.out.println("somthing went wrong");
        }
    }
}
