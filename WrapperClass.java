public class WrapperClass {
    public static void main(String[] args){

        //primitive to Wrapper(Autoboxing)
        int num=100;
        Integer intObj = num;
        double value=25.75;
        Double doubleObj = value;
        //Wrapper to primitive(Unboxing)
        int primitiveInt=intObj;
        double primitiveDouble=doubleObj;
        System.out.println("Primitive int: " + primitiveInt);
        System.out.println("Primitive double: " + primitiveDouble);
        System.out.println("Integer Object: " + intObj);
        System.out.println("Double Object: " + doubleObj);

        //String to wrapper
        Integer number = Integer.valueOf("200");
        Double decimal = Double.valueOf("45.5");
        //Wrapper to String
        String str1 = intObj.toString();
        String str2 = doubleObj.toString();
        System.out.println("Converted from String(Integer): " + number);
        System.out.println("Converted from String(Double): " + decimal);
        System.out.println("String value of Integer: " + str1);
        System.out.println("String value of Double: " + str2);

        //Basic Operations
        int sum = intObj + number;
        double product = doubleObj*decimal;
        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);

    }
    
}