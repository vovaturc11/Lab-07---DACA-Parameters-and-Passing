// YOUR NAME: Volodymyr Turchanskyi
// COLLABORATORS:
// DATE:

public class Main
{
    public static final String ASCII_ART_0 = "    .----.    .----.  ",
            ASCII_ART_1 = "   (  --  \\  /  --  )",
            ASCII_ART_2 = "          |  |        ",
            ASCII_ART_3 = "         _/  \\_      ",
            ASCII_ART_4 = "        (_    _)      ",
            ASCII_ART_5 = "     ,    `--`    ,   ",
            ASCII_ART_6 = "     \\'-.______.-'/  ",
            ASCII_ART_7 = "      \\          /   ",
            ASCII_ART_8 = "       '.--..--.'     ",
            ASCII_ART_9 = "         `\"\"\"\"\"` ",
            ASCII_CREDIT = "   ascii art by: jgs    ";

    public static final String TITLE_USA = "UNITED STATES OF AMERICA",
            TITLE_EAC = "EMPLOYMENT AUTHORIZATION CARD";

    public static final String LABEL_SURNAME = "Surname",
            LABEL_GIVEN_NAME = "Given Name",
            LABEL_USCIS_NUM = "USCIS#",
            LABEL_CATEGORY = "Category",
            LABEL_CARD_NUM = "Card#",
            LABEL_BIRTH_COUNTRY = "Country of Birth",
            LABEL_TERMS_CONDITIONS = "Terms and Conditions",
            LABEL_BIRTH_DATE = "Date of Birth",
            LABEL_SEX = "Sex",
            LABEL_VALID_DATE = "Valid From:",
            LABEL_EXPIRE_DATE = "Card Expires:",
            LABEL_REENTRY_DISCLAIMER = "NOT VALID FOR REENTRY TO U.S.";

    public static void main(String[] args)
    {
        String surname, givenName, category, cardNum, birthCountry, termsAndConditions;
        char sex;

        String birthMonth;
        int uscisNum1, uscisNum2, uscisNum3, birthDay, birthYear,
                validDay, validMonth, validYear, expireMonth, expireDay, expireYear;

        String uscisNum, dateOfBirth, validDate, expireDate;

        surname = UtilityBelt.readString("Enter surname: ", 1, 30);
        givenName = UtilityBelt.readString("Enter given name: ", 1, 30);
        uscisNum1 = UtilityBelt.readInt("Enter first USCIS number section: ", 0, 999);
        uscisNum2 = UtilityBelt.readInt("Enter second USCIS number section: ", 0, 999);
        uscisNum3 = UtilityBelt.readInt("Enter third USCIS number section: ", 0, 999);
        category = UtilityBelt.readString("Enter category: ", 1, 10);
        cardNum = UtilityBelt.readString("Enter card number: ", 1, 20);
        birthCountry = UtilityBelt.readString("Enter country of birth: ", 1, 30);
        termsAndConditions = UtilityBelt.readString("Enter terms and conditions: ", 1, 30);

        birthDay = UtilityBelt.readInt("Enter birth day: ", 1, 31);
        birthMonth = UtilityBelt.readString("Enter birth month abbreviation: ", 3, 3);
        birthYear = UtilityBelt.readInt("Enter birth year: ", 1900, 2100);

        sex = UtilityBelt.readChar("Enter sex: ", "MmFf");

        validMonth = UtilityBelt.readInt("Enter valid month: ", 1, 12);
        validDay = UtilityBelt.readInt("Enter valid day: ", 1, 31);
        validYear = UtilityBelt.readInt("Enter valid year: ", 1900, 2100);

        expireMonth = UtilityBelt.readInt("Enter expiration month: ", 1, 12);
        expireDay = UtilityBelt.readInt("Enter expiration day: ", 1, 31);
        expireYear = UtilityBelt.readInt("Enter expiration year: ", 1900, 2100);

        uscisNum = String.format("%03d-%03d-%03d", uscisNum1, uscisNum2, uscisNum3);
        dateOfBirth = String.format("%02d %s %d", birthDay, birthMonth, birthYear);
        validDate = formatDate(validMonth, validDay, validYear);
        expireDate = formatDate(expireMonth, expireDay, expireYear);

        System.out.print(formatCard(surname, givenName, category, cardNum, birthCountry,
                termsAndConditions, sex, uscisNum, dateOfBirth, validDate, expireDate));
    }

    /**
     * Returns a date formatted as MM/DD/YYYY.
     *
     * @param month the month number
     * @param day the day number
     * @param year the year number
     * @return the formatted date
     */
    public static String formatDate(int month, int day, int year)
    {
        return String.format("%02d/%02d/%4d", month, day, year);
    }

    /**
     * Returns a formatted Employment Authorization Card.
     *
     * @param surname the surname
     * @param givenName the given name
     * @param category the card category
     * @param cardNum the card number
     * @param birthCountry the country of birth
     * @param termsAndConditions the terms and conditions
     * @param sex the sex
     * @param uscisNum the formatted USCIS number
     * @param dateOfBirth the formatted date of birth
     * @param validDate the formatted valid date
     * @param expireDate the formatted expiration date
     * @return the formatted card
     */
    public static String formatCard(String surname, String givenName,
                                    String category, String cardNum, String birthCountry,
                                    String termsAndConditions, char sex, String uscisNum,
                                    String dateOfBirth, String validDate, String expireDate)
    {
        String card = "";

        card += String.format("╔══════════════════════════════════════════════════════════════════════╗%n");
        card += String.format("║%35s%35s║%n", TITLE_USA, "");
        card += String.format("║%60s%10s║%n", TITLE_EAC, "");
        card += String.format("║%-25s%-45s║%n", "", LABEL_SURNAME);
        card += String.format("║%-25s%-45s║%n", "", surname);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_0, LABEL_GIVEN_NAME);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_1, givenName);
        card += String.format("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_2, LABEL_USCIS_NUM, LABEL_CATEGORY, LABEL_CARD_NUM);
        card += String.format("║%-25s%-15s%-15s%-15s║%n", ASCII_ART_3, uscisNum, category, cardNum);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_4, LABEL_BIRTH_COUNTRY);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_5, birthCountry);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_6, LABEL_TERMS_CONDITIONS);
        card += String.format("║%-25s%-45s║%n", ASCII_ART_7, termsAndConditions);
        card += String.format("║%-25s%-15s%-30s║%n", ASCII_ART_8, LABEL_BIRTH_DATE, LABEL_SEX);
        card += String.format("║%-25s%-15s%-30s║%n", ASCII_ART_9, dateOfBirth, sex);
        card += String.format("║%-25s%-15s%-30s║%n", "", LABEL_VALID_DATE, validDate);
        card += String.format("║%-25s%-15s%-30s║%n", "", LABEL_EXPIRE_DATE, expireDate);
        card += String.format("║%-25s%-45s║%n", ASCII_CREDIT, LABEL_REENTRY_DISCLAIMER);
        card += String.format("╚══════════════════════════════════════════════════════════════════════╝%n");

        return card;
    }
}