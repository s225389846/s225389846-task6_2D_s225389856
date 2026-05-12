package sit707_tasks;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class OnTrackServiceTest {

    private OnTrackService service;

    @Before
    public void setUp() {
        service = new OnTrackService();
    }

    // Right
    @Test
    public void testValidLogin() {

        boolean result =
                service.login("student1", "password123");

        Assert.assertTrue(result);
    }

    @Test
    public void testValidSubmission() {

        boolean result =
                service.submitTask("Task1", "Assignment");

        Assert.assertTrue(result);
    }

    // Boundary
    @Test
    public void testBoundary500Characters() {

        String content = "a".repeat(500);

        boolean result =
                service.submitTask("Task1", content);

        Assert.assertTrue(result);
    }

    @Test
    public void testBoundary501Characters() {

        String content = "a".repeat(501);

        boolean result =
                service.submitTask("Task1", content);

        Assert.assertFalse(result);
    }

    // Inverse
    @Test
    public void testSubmitThenCancel() {

        service.submitTask("Task1", "Work");

        boolean result =
                service.cancelSubmission("Task1");

        Assert.assertTrue(result);
    }

    // Cross-check
    @Test
    public void testInboxSize() {

        service.submitTask("Task1", "Work");
        service.submitTask("Task2", "Work");

        Assert.assertEquals(2, service.viewInbox());
    }

    // Error
    @Test(expected = IllegalArgumentException.class)
    public void testNullTaskName() {

        service.submitTask(null, "Work");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyMessage() {

        service.sendMessage("");
    }

    // Feedback
    @Test
    public void testCompletedFeedback() {

        String result =
                service.viewFeedback("Completed");

        Assert.assertEquals(
                "Your task has been completed successfully.",
                result
        );
    }

    // Performance
    @Test(timeout = 1000)
    public void testPerformance() {

        for(int i = 0; i < 1000; i++) {

            service.submitTask(
                    "Task" + i,
                    "Assignment"
            );
        }

        Assert.assertEquals(1000, service.viewInbox());
    }
}