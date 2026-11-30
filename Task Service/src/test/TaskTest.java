/**
 * Name: Dan Pham
 * Course: CS-499 (enhanced from CS-320)
 * Description: JUnit test cases for the Task class
 */
package test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import TaskService.Task;
import TaskService.Task.Priority;

class TaskTest {

	private static final LocalDate DUE = LocalDate.of(2026, 12, 15);

	/** Helper: a task with valid values, for tests that change one field */
	private Task validTask() {
		return new Task("1234567890", "Test Task Name", "Insert test description here.", Priority.MEDIUM, DUE);
	}

	/** A valid task keeps every value it was given */
	@Test
	void testTaskCreation() {
		Task task = validTask();
		assertEquals("1234567890", task.getTaskId());
		assertEquals("Test Task Name", task.getName());
		assertEquals("Insert test description here.", task.getDescription());
		assertEquals(Priority.MEDIUM, task.getPriority());
		assertEquals(DUE, task.getDueDate());
	}

	/** Boundary: the longest allowed ID, name, and description are accepted */
	@Test
	void testMaxLengthValuesAllowed() {
		// Boundary: 10-character ID, 20-character name, 50-character description
		assertDoesNotThrow(() -> new Task("1234567890", "12345678901234567890",
				"12345678901234567890123456789012345678901234567890", Priority.LOW, DUE));
	}

	/** A null or too-long ID is rejected */
	@Test
	void testInvalidTaskId() {
		assertThrows(IllegalArgumentException.class, () -> new Task(null, "Test", "Description", Priority.LOW, DUE));
		assertThrows(IllegalArgumentException.class, () -> new Task("12345678900", "Test", "Description", Priority.LOW, DUE));
	}

	/** A null or too-long name is rejected */
	@Test
	void testInvalidName() {
		assertThrows(IllegalArgumentException.class, () -> new Task("1", null, "Description", Priority.LOW, DUE));
		assertThrows(IllegalArgumentException.class,
				() -> new Task("1", "Really Really Really Long Name", "Description", Priority.LOW, DUE));
	}

	/** A null or too-long description is rejected */
	@Test
	void testInvalidDescription() {
		assertThrows(IllegalArgumentException.class, () -> new Task("1", "Test", null, Priority.LOW, DUE));
		assertThrows(IllegalArgumentException.class, () -> new Task("1", "Test",
				"Really Really Really Really Really Long Description", Priority.LOW, DUE));
	}

	/** A missing priority is rejected */
	@Test
	void testInvalidPriority() {
		assertThrows(IllegalArgumentException.class, () -> new Task("1", "Test", "Description", null, DUE));
	}

	/** A missing due date is rejected */
	@Test
	void testInvalidDueDate() {
		assertThrows(IllegalArgumentException.class, () -> new Task("1", "Test", "Description", Priority.LOW, null));
	}

	/** The name can be changed, but only to a valid value */
	@Test
	void testSetName() {
		Task task = validTask();
		task.setName("New Name");
		assertEquals("New Name", task.getName());
		assertThrows(IllegalArgumentException.class, () -> task.setName(null));
		assertThrows(IllegalArgumentException.class, () -> task.setName("Really Really Really Long Name"));
	}

	/** A bad name reports a name error. The original code reported a task ID error by mistake. */
	@Test
	void testSetNameErrorMessage() {
		// The original setName() reported a Task ID error by mistake
		IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
				() -> validTask().setName(null));
		assertEquals("Name cannot be null or exceed 20 characters.", error.getMessage());
	}

	/** The description can be changed, but only to a valid value */
	@Test
	void testSetDescription() {
		Task task = validTask();
		task.setDescription("New description");
		assertEquals("New description", task.getDescription());
		assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
		assertThrows(IllegalArgumentException.class,
				() -> task.setDescription("Really Really Really Really Really Long Description"));
	}
}