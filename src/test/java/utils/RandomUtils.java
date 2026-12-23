package utils;

import com.github.javafaker.Faker;

import java.security.SecureRandom;

public class RandomUtils {

    Faker faker = new Faker();

    public String firstName = faker.name().firstName();
    public String lastName = faker.name().lastName();
    public String userEmail = faker.internet().emailAddress();
    public String userPhone = faker.phoneNumber().subscriberNumber(10);
    public String userGender = faker.options().option("Male", "Female", "Other");
    public String userSubject = faker.options().option("Maths", "Chemistry", "Computer Science", "Commerce", "Economics",
            "Accounting", "Arts", "Social studies", "English", "History", "Physics", "Biology",
            "Hindi", "Civics");
    public String uploadPicture = "VanGogh_1887_Selbstbildnis.jpg";
    public String userHobbies = faker.options().option("Sports", "Music", "Reading");
    public String yearOfBirth = String.valueOf(faker.number().numberBetween(1900,2027));
    public String monthOfBirth = faker.options().option("January", "February", "March", "April",
            "May", "June", "July", "August", "September",
            "October", "November", "December");
    public String dayOfBirth = String.format("%02d",faker.number().numberBetween(1,28));
    public String userAddress = faker.address().fullAddress();
    public String userState = faker.options().option("NCR","Rajasthan","Uttar Pradesh", "Haryana");
    public String userCity = switch (userState) {
            case "NCR" -> faker.options().option("Delhi", "Gurgaon", "Noida");
            case "Rajasthan" -> faker.options().option("Jaipur", "Jaiselmer");
            case "Uttar Pradesh" -> faker.options().option("Agra", "Lucknow", "Merrut");
            case "Haryana" -> faker.options().option("Karnal", "Panipat");
            default -> throw new IllegalArgumentException("Unknown state: " + userState);
        };

    public static String getRandomString(int length) {
        String LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder result = new StringBuilder();
        SecureRandom rnd = new SecureRandom();
        for (int i = 0; i < length; i++)
            result.append(LETTERS.charAt(rnd.nextInt(LETTERS.length())));
        return result.toString();}

}
