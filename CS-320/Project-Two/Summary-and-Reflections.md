# CS 320 Project Two: Summary and Reflections

## Summary

### Unit-testing approach and alignment to requirements

My testing approach for Project One was to translate each written requirement into a behavior that could be checked with JUnit. I tested the contact, task, and appointment objects separately from their services. Object tests focused on construction, required fields, length or format restrictions, and whether identifiers stayed immutable. Service tests focused on the operations each service was responsible for: adding objects, rejecting duplicate IDs, deleting by ID, and updating only the allowed fields.

For the contact feature, I checked valid construction and rejected null or oversized IDs, first names, last names, phone numbers, and addresses. The specification limits IDs and names to 10 characters, requires exactly 10 numeric phone digits, and limits addresses to 30 characters. The service tests covered adding contacts with distinct IDs, rejecting duplicate IDs, deleting an entry, and updating first name, last name, phone number, and address. I also checked that changing one contact left another contact unchanged.

For tasks, I applied the same pattern to the task requirements: a non-null, immutable, unique ID no longer than 10 characters, a required name no longer than 20 characters, and a required description no longer than 50 characters. The service tests addressed adding, rejecting duplicates, deleting by ID, and updating only name and description. For appointments, tests checked a required unique ID, a required appointment date that is not in the past, and a required description no longer than 50 characters. Appointment service tests checked unique insertion and deletion by appointment ID. Date tests need care because the system clock moves forward. A helper such as futureDate() creates a date relative to the moment the test runs, while a past-date test verifies that the constructor rejects a date before the current time.

This mapping makes the tests closely aligned with the client’s stated requirements: each field restriction, service operation, and uniqueness rule has a corresponding check. The Project One rubric required at least 80% coverage across the Java files. My final reported coverage was **80% or higher**. Coverage is useful because it shows that most lines or branches were executed during tests. It does not by itself show that the results were checked correctly, so I paired coverage with assertions and expected-exception checks. A stronger measure of test quality comes from both the executed code and whether the tests would detect incorrect behavior.

### Writing technically sound and efficient tests

I aimed to make tests technically sound by testing specific behaviors and checking concrete outcomes. For example, a test can use assertThrows(IllegalArgumentException.class, () -> new Appointment(null, futureDate(), "Description")) to verify that a missing appointment ID is rejected with the expected exception. A separate test for a past date checks a different rule rather than combining unrelated conditions. After an update call, an assertion such as assertEquals("Updated name", contact.getContactFirstName()) verifies the changed value rather than only confirming that the method returned.

I also used fresh service instances in individual tests so in-memory state from one test would not affect another. This keeps tests independent and makes failures easier to reproduce. Small test objects are efficient for this assignment because the services do not require a database, network, or user interface. Helper methods for creating valid objects reduce repetitive setup while leaving each assertion focused on one behavior. These choices make the suite quick to run and help identify the part of the requirements that failed.

## Reflection

### Testing techniques used and omitted

The main technique was unit testing: exercising one class or method in isolation and checking its behavior. It fits this project because the service classes use in-memory collections and the object constructors contain direct validation rules. When a unit test fails, the small scope makes the likely cause easier to find. Unit tests are useful in many projects as an early feedback loop, especially when developers need to make frequent changes without manually repeating checks.

I also used positive, negative, and boundary-value testing. Positive tests supply valid data and verify normal operations. Negative tests provide null values, overlong fields, malformed phone numbers, duplicate IDs, missing IDs, or past dates and verify rejection. Boundary-value tests target limits directly: for example, a name at the maximum 10-character length should be accepted, while one with 11 characters should be rejected; a phone number with exactly 10 digits should pass, while 9 or 11 digits should fail. These approaches are practical whenever requirements specify ranges, formats, or validation rules. They help catch off-by-one errors and assumptions that ordinary happy-path examples do not reveal.

I did not build integration tests connecting the services to a database or an external service because the assignment called for in-memory data structures and no database. Integration tests are useful when components exchange data or depend on frameworks, persistence, APIs, or message queues; they can expose mismatches between components that isolated unit tests cannot. I also did not perform end-to-end or user-interface testing because no UI was part of the project. End-to-end tests are valuable when a project needs proof that a complete user workflow works across multiple layers, such as submitting a form and seeing the saved record. They usually require more setup and can be slower or more brittle than unit tests.

Performance and security testing were also outside the assignment’s scope. Performance testing measures responsiveness and throughput under expected or high load; it matters when slow responses or capacity limits affect users. Security testing looks for weaknesses such as improper authorization, data exposure, or unsafe handling of hostile input. It is essential for systems that store personal or financial data or serve multiple users. The absence of these techniques in this small project reflects its constrained scope; a production system would need a broader testing strategy.

### Mindset: caution, bias, and discipline

I tried to be cautious by checking both the data objects and the services that manage them. A Contact constructor might enforce the field limits correctly, but the overall feature could still fail if the service accepts duplicate IDs, updates a different contact, or deletes the wrong record. The service methods and their shared lookup logic are interrelated, so a defect in lookup can affect several operations. Testing each operation against more than one contact helps reveal whether the right record changed and the others remained intact. Appointment dates also require caution because a date considered future during development will eventually become past; relative test data avoids a misleading test result.

I limited bias by including invalid inputs and boundary cases instead of testing only examples I expected to work. Developers can be biased toward their own design: they know the intended path and may overlook how a missing value, malformed input, or duplicate record behaves. Requirement-based test lists help because the expected behavior comes from the specification rather than from what the code happens to do. Independent review is another useful safeguard, since a classmate or teammate may notice assumptions that the author has stopped seeing.

Discipline is a commitment to keep quality practices in place even when a shortcut appears faster. Omitting assertions, leaving tests disabled, or ignoring a failing test can hide defects until they reach a user, where they may be more expensive to diagnose and repair. Such shortcuts create technical debt: future work must account for uncertainty and fragile behavior. In future projects, I plan to maintain a clear link between requirements and tests, include negative and boundary cases, run the complete test suite after changes, and resolve failures before building additional features. I will also keep test data fictional and avoid exposing private details in public repositories. These habits support software that is easier to maintain and safer to extend.

## References

JUnit Team. (n.d.). *JUnit 5 user guide*. https://junit.org/junit5/docs/current/user-guide/

Southern New Hampshire University. (2026). *CS 320 Project One and Project Two assignment guidelines* [Course materials].
