public class PersonalInfo {

    public static void main(String[] args) {

        String name = "Bernard Englebert";
        int age = 20;
        double height = 1.75;
        char gender = 'M';
        boolean isStudent = true;

        System.out.printf("Name: %s%n", name);
        System.out.printf("Age: %d%n", age);
        System.out.printf("Height: %.2f meters%n", height);
        System.out.printf("Gender: %c%n", gender);
        System.out.printf("Is Student: %b%n", isStudent);
    }
}