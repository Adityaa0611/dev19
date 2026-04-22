public class cal{

    public int add(int a, int b){
        return a+b;
    }

    public int sub(int a, int b){
        return a-b;
    }
    public int  mul(int a, int b){
        return a*b;
    }
    public int div(int a, int b){
        if (b==0){
            throw new ArithmeticException("not divisible by zero");
        }return a/b;
    }
    public static void main(String[] args){
        cal c=new cal();
        System.out.println("Add: "+c.add(10,6));
        System.out.println("Sub: "+c.sub(10,6));
        System.out.println("mul: "+c.mul(10,6));
        System.out.println("div: "+c.div(10,5));
    }
}