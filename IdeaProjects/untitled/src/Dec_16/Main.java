package Dec_16;
//class-is blueprint of creating object
//object---instanmce of class
//attribute- property of class
// method-function that belongs to a class or object
//array-all items are usually of the same type(numbers strings object)
//int[] arr=new int[5];
//constructor===it is a special method which is to intialize the object

//car(){}---car(int a, int b){}----




public class Main {
    static void main(String[] args) {
       Car c=new Car();
//        System.out.println(c.numOfWheel(4));//4 is argument
        int[] arr=new int[5];
        int[] arr1={1,2,3,4,5};
//        for(int i=0; i<arr1.length;i++){
//            System.out.println(arr1[i]);
//        }

        int x=100; int y=200;
        System.out.println("before swapping");
        System.out.println("value of x: "+x);
        System.out.println("value of y: "+y);
        int swap;
        swap=x;
        x=y;
        y=swap;

        System.out.println("after swapping");
        System.out.println("value of x: "+x);
        System.out.println("value of y: "+y);
    }
}
//swap two number
//int x=100; int y=200;