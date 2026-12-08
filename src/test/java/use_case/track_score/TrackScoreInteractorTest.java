package use_case.track_score;
import entity.Team;
import data_access.InMemoryDataAccessObject;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrackScoreInteractorTest {

    @Test
    void gameRunningSuccessTest() {

        InMemoryDataAccessObject dataAccessObject = new InMemoryDataAccessObject();
        dataAccessObject.setTeams("Team A", "Team B");
        dataAccessObject.findTeam("Team A").addPoints(40);
        dataAccessObject.findTeam("Team B").addPoints(25);

        // This creates a successPresenter that tests whether the test case is as we expect
        TrackScoreOutputBoundary successPresenter = new TrackScoreOutputBoundary() {
            @Override
            public void prepareSuccessView(TrackScoreOutputData outputData) {
                assertEquals("Team A", outputData.getTeamOneName());
                assertEquals(40, outputData.getTeamOneScore());
                assertEquals("Team B", outputData.getTeamTwoName());
                assertEquals(25, outputData.getTeamTwoScore());
                assertFalse(outputData.isGameEnded());
            }

            @Override
            public void prepareFailView(String error) {
                fail("Use case failure is unexpected.");
            }
        };
        TrackScoreInputBoundary interactor = new TrackScoreInteractor(dataAccessObject, successPresenter);
        // Sample Input Data
        TrackScoreInputData trackScoreInputData = new TrackScoreInputData("Team A", "Team B", false);

        interactor.execute(trackScoreInputData);
    }

    @Test
    void gameEndedSuccessTest() {

        InMemoryDataAccessObject dataAccessObject = new InMemoryDataAccessObject();
        dataAccessObject.setTeams("Team A", "Team B");
        dataAccessObject.findTeam("Team A").addPoints(40);

        TrackScoreOutputBoundary successPresenter = new TrackScoreOutputBoundary() {
            @Override
            public void prepareSuccessView(TrackScoreOutputData outputData) {
                assertEquals(40, outputData.getTeamOneScore());
                assertEquals(0, outputData.getTeamTwoScore());
                assertTrue(outputData.isGameEnded());
            }

            @Override
            public void prepareFailView(String error) {
                fail("Use case failure is unexpected.");
            }
        };
        TrackScoreInputBoundary interactor = new TrackScoreInteractor(dataAccessObject, successPresenter);
        TrackScoreInputData trackScoreInputData = new TrackScoreInputData("Team A", "Team B", true);

        interactor.execute(trackScoreInputData);
    }

    @Test
    void teamNotFoundTest() {

        InMemoryDataAccessObject dataAccessObject = new InMemoryDataAccessObject();
        dataAccessObject.setTeams("Team A", "Team B");

        // This creates a failPresenter that tests whether the test case is as we expect.
        TrackScoreOutputBoundary failPresenter = new TrackScoreOutputBoundary() {
            @Override
            public void prepareSuccessView(TrackScoreOutputData outputData) {
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("team could not be found", error);
            }
        };
        TrackScoreInputBoundary interactor = new TrackScoreInteractor(dataAccessObject, failPresenter);
        TrackScoreInputData trackScoreInputData = new TrackScoreInputData("Team A", "Nobody", false);

        interactor.execute(trackScoreInputData);
    }

    @Test
    void saveFailureTest() {

        InMemoryDataAccessObject dataAccessObject = new InMemoryDataAccessObject() {
            @Override
            public void saveTeam(Team team) {
                throw new RuntimeException("database down");
            }
        };
        dataAccessObject.setTeams("Team A", "Team B");

        // This creates a failPresenter that tests whether the test case is as we expect.
        TrackScoreOutputBoundary failPresenter = new TrackScoreOutputBoundary() {
            @Override
            public void prepareSuccessView(TrackScoreOutputData outputData) {
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("final scores fail to saved", error);
            }
        };
        TrackScoreInputBoundary interactor = new TrackScoreInteractor(dataAccessObject, failPresenter);
        // Sample Input Data
        TrackScoreInputData trackScoreInputData = new TrackScoreInputData("Team A", "Team B", true);

        interactor.execute(trackScoreInputData);
    }

    @Test
    void teamOneNotFoundTest() {

        InMemoryDataAccessObject dataAccessObject = new InMemoryDataAccessObject();
        dataAccessObject.setTeams("Team A", "Team B");

        // This creates a failPresenter that tests whether the test case is as we expect.
        TrackScoreOutputBoundary failPresenter = new TrackScoreOutputBoundary() {
            @Override
            public void prepareSuccessView(TrackScoreOutputData outputData) {
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("team could not be found", error);
            }
        };
        TrackScoreInputBoundary interactor = new TrackScoreInteractor(dataAccessObject, failPresenter);
        TrackScoreInputData trackScoreInputData = new TrackScoreInputData("Nobody", "Team B", false);

        interactor.execute(trackScoreInputData);
    }
}
