package use_case.add_question;

import data_access.InMemoryDataAccessObject;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AddQuestionInteractorTest {

    @Test
    void successTest() {
        InMemoryDataAccessObject dataAccess = new InMemoryDataAccessObject();

        AddQuestionOutputBoundary successPresenter = new AddQuestionOutputBoundary(){
            @Override
            public void prepareSuccessView(AddQuestionOutputData outputData) {
                assertEquals("Name a fruit", outputData.getQuestionText());
                assertEquals(2, outputData.getTotalAnswersCount());
                assertEquals(1, outputData.getQuestionsAdded());
                assertEquals("Question successfully added and saved!", outputData.getMessage());
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure is unexpected: " + errorMessage);
            }
        };
        AddQuestionInputBoundary interactor = new AddQuestionInteractor(dataAccess, successPresenter);
        AddQuestionInputData inputData = new AddQuestionInputData(
                "Name a fruit",
                List.of("Apple", "Banana"),
                List.of(60, 40),
                List.of(List.of("red apple"), List.of("yellow fruit"))
        );
        interactor.execute(inputData);
        assertTrue(dataAccess.questionExists("Name a fruit"));
    }
}
