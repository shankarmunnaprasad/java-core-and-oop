package Java_Code;

public class CWH_14_string_methods {
    public static void main(String[] args) {
        // String name = new String("Shankar");
        String name = "Shankar";
        System.out.println(name);
        int value = name.length();
        System.out.println(value);

        String lstring = name.toLowerCase();
        System.out.println(lstring);

        String ustring = name.toUpperCase();
        System.out.println(ustring);

        String nonTrimmedString = "    Shankar    ";
        System.out.println(nonTrimmedString);
        String trimmedString = nonTrimmedString.trim();
        System.out.println(trimmedString);

        System.out.println(name.substring(1));

        System.out.println(name.substring(1,7));

        System.out.println(name.replace('r','l'));
        System.out.println(name.replace("r","lp"));
        System.out.println(name.startsWith("Shan"));
        System.out.println(name.endsWith("lp"));
        System.out.println(name.charAt(6));
        String modifiedName = "Shankarkar";
        System.out.println(modifiedName.indexOf("ar"));
        System.out.println(modifiedName.indexOf("ar",6));
        System.out.println(modifiedName.lastIndexOf("ar",10));
        System.out.println(name.equals("Shankar"));
        System.out.println(name.equals("shankar"));
        System.out.println(name.equalsIgnoreCase("ShanKAr"));

        System.out.println("I am escape sequence\tdouble quote");
    }
}