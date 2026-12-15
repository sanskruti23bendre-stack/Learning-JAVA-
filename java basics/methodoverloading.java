class methodoverloading{
    public static void main(String[] args){
        int sum=0;
        overloading obj = new overloading();                
        sum = obj.add(10,20,30);
        System.out.println("sum of three numbers is: "+sum);
    }

}

class overloading{
    int add(int a, int b, int c){
        return a + b + c;
    }

    int add(int a, int b, int c,int d){
        return a + b + c + d;
    }

    double add(float a, float b , float c){                 
        return a + b + c;
    }
}
