package tests.examples;

import org.junit.jupiter.api.Test;
import utils.RandomUtils;


public class TextBoxTests extends TestBase {

    RandomUtils randomUtils = new RandomUtils();

    @Test
    void succesfullOneFieldTest () {
        textBoxPage.openPage()
                .typePermanentAddress(randomUtils.userAddress)
                .submitForm()
                .checkField("permanentAddress",randomUtils.userAddress);
    }

    @Test
    void negativeWrongEmailTest () {
        textBoxPage.openPage()
                .typeUserEmail(randomUtils.firstName)
                .submitForm()
                .checkOutputIsNotVisible();
    }


}
