package hazem;

import java.util.regex.Pattern;

public class builder {

    public static void main(String[] args) {
        StringBuilder s1 =new StringBuilder(); //16
        StringBuilder s2 =new StringBuilder(10);
        StringBuilder s3 = new StringBuilder("Omar");
//        System.out.println(s3.toString());
        String vodafoneRegex = "^3[1-9&&[^2]]\\d{2}-[1-9]\\d{2}-\\d{4}";
        System.out.println(Pattern.matches(vodafoneRegex,"3254-678-4237"));


    }
}
