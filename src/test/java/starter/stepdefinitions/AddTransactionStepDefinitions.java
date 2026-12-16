package starter.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import starter.models.LoginModel;
import starter.models.TransactionModel;
import starter.tasks.addTransaction.CreatTransaction;
import starter.tasks.login.LoginSuccessful;
import starter.tasks.addTransaction.ShouldSeeTheTransaction;
import starter.tasks.navigation.NavigationTo;
import starter.utils.GetInfoFromTable;

import java.util.List;

public class AddTransactionStepDefinitions {


    @Given("{actor} is logged into the application")
    public void isLoggedIntoTheApplication(Actor actor, DataTable userLogin){
        LoginModel loginModel = GetInfoFromTable.getLoginCredentials(userLogin);

        actor.attemptsTo(
                NavigationTo.loginPage(),
                new LoginSuccessful(loginModel.getUsername(), loginModel.getPassword())
        );
    }


    @When("{actor} enters the required information for the new transaction")
    public void entersInformation(Actor actor, DataTable transactionInfo){

        TransactionModel transactionModel = GetInfoFromTable.getTransactionInfo(transactionInfo);
        actor.remember("transactionModel", transactionModel);
        actor.attemptsTo(
                 CreatTransaction.withInfo(transactionModel.getDate(),transactionModel.getAmount(),transactionModel.getDescription())
        );
    }

    @Then("{actor} should see a new transaction in the transaction list with the correct details")
    public void shouldSeeANewTransaction(Actor actor){
        TransactionModel transactionModel = actor.recall("transactionModel");
        actor.attemptsTo(
                new ShouldSeeTheTransaction(transactionModel.getAmount(),
                        transactionModel.getDescription())
        );
    }

}
