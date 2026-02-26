package week06;

public class MathDemo {

    public static int min(int a, int b){
        if(a<b)
            return a;
        else 
            return b;
    }

    public static int max(int a, int b) {
        if(a>b)
            return a;
        else 
            return b;
    }

    public static int sum(int[] args){
        int total = 0;
        for(int i=0; i<args.length; i++){
            total=total+args[i];
        }
        return total;
    }

    public static float mean(int[] args) {
        if (args.length == 0)
            return 0;

        int total = sum(args);
        return (float) total / args.length;
    }


    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }
}



