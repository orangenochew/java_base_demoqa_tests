package tests.examples;

import org.junit.jupiter.api.Test;
import utils.RandomUtils;

public class RegistrationBoxTests extends TestBase {

    RandomUtils randomUtils = new RandomUtils();

    @Test //все поля
    void succesfullAllFillFormTest () {
        resgistrationBoxPage.openPage()
                .typeFirstName(randomUtils.firstName)
                .typeLastName(randomUtils.lastName)
                .typeUserEmail(randomUtils.userEmail)
                .setGender(randomUtils.userGender)
                .typeUserNumber(randomUtils.userPhone)
               .setDateOfBirth(randomUtils.dayOfBirth,randomUtils.monthOfBirth,randomUtils.yearOfBirth)
                .setHobbies(randomUtils.userHobbies)
                .setSubjects(randomUtils.userSubject)
                .uploadPicture(randomUtils.uploadPicture)
                .typeCurrentAddress(randomUtils.userAddress)
                .setStateAndCity(randomUtils.userState,randomUtils.userCity)
                .submitForm()

                .checkModalWindow()
                .checkOutput()
                .checkTable("Student Name", randomUtils.firstName + " " + randomUtils.lastName)
                .checkTable("Student Email", randomUtils.userEmail)
                .checkTable("Gender", randomUtils.userGender)
                .checkTable("Mobile", randomUtils.userPhone)
                .checkTable("Date of Birth",randomUtils.dayOfBirth + " " + randomUtils.monthOfBirth + "," + randomUtils.yearOfBirth)
                .checkTable("Subjects", randomUtils.userSubject)
                .checkTable("Hobbies", randomUtils.userHobbies)
                .checkTable("Picture", randomUtils.uploadPicture)
                .checkTable("Address", randomUtils.userAddress)
                .checkTable("State and City", randomUtils.userState + " " + randomUtils.userCity);
    }

    @Test //только обязательные поля
    void succesfullRequiredFillFormTest () {
        resgistrationBoxPage.openPage()
                .typeFirstName(randomUtils.firstName)
                .typeLastName(randomUtils.lastName)
                .setGender(randomUtils.userGender)
                .typeUserNumber(randomUtils.userPhone)
                .submitForm()

                .checkModalWindow()
                .checkOutput()
                .checkTable("Student Name", randomUtils.firstName + " " + randomUtils.lastName)
                .checkTable("Gender", randomUtils.userGender)
                .checkTable("Mobile", randomUtils.userPhone);
    }

    @Test //негативный сценарий: не заполнен first name
    void negativeFirstNameIsNull () {
        resgistrationBoxPage.openPage()
                .typeLastName(randomUtils.lastName)
                .setGender(randomUtils.userGender)
                .typeUserNumber(randomUtils.userPhone)
                .submitForm()

                .checkOutputIsNotVisible();
    }

    @Test //негативный сценарий: не выбран gender
    void negativeGenderIsNull () {
        resgistrationBoxPage.openPage()
                .typeFirstName(randomUtils.firstName)
                .typeLastName(randomUtils.lastName)
                .typeUserNumber(randomUtils.userPhone)
                .submitForm()

                .checkOutputIsNotVisible();
    }

    @Test //негативный сценарий: не заполнен mobile number
    void negativeMobNumberIsNull() {
        resgistrationBoxPage.openPage()
                .typeFirstName(randomUtils.firstName)
                .typeLastName(randomUtils.lastName)
                .setGender(randomUtils.userGender)
                .submitForm()

                .checkOutputIsNotVisible();
    }



}

