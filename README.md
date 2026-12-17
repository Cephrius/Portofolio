# CS-320 Portfolio

This portfolio contains selected work from CS-320: Software Test, Automation, and Quality Assurance.

## Project One: Contact Service

The contact service stores contact objects in memory and supports adding, deleting, and updating contact records. The contact class validates required fields and length or format limits. The JUnit files include positive, negative, and boundary-focused cases.

- [Contact.java](CS-320/Project-One/ContactService/Contact.java)
- [ContactService.java](CS-320/Project-One/ContactService/ContactService.java)
- [ContactTest.java](CS-320/Project-One/ContactService/ContactTest.java)
- [ContactServiceTest.java](CS-320/Project-One/ContactService/ContactServiceTest.java)

Names, phone numbers, and addresses in the public test fixtures are fictional sample values.

## Project Two: Summary and Reflections

- [Summary and Reflections Report](CS-320/Project-Two/Summary-and-Reflections.md)

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I can make software more dependable by translating requirements into specific checks, validating inputs at system boundaries, and writing automated tests for expected and invalid cases. For the contact service, that means checking nulls, maximum field lengths, exact phone-number format, duplicate identifiers, deletion, and each update operation. I also need to review code for unsafe assumptions, protect private information, and rerun tests after changes. A high line-coverage percentage is useful evidence that code paths ran, but it does not prove every behavior is correct; assertions must check meaningful outcomes.

### How do I interpret user needs and incorporate them into a program?

I identify the data, actions, and constraints in the request, then convert them into acceptance criteria. For example, “contact ID is unique and cannot be updated” becomes checks for duplicate insertion and an immutable ID. I confirm each requirement has a corresponding implementation and test, and ask for clarification when wording leaves behavior uncertain. This keeps the feature tied to user needs rather than assumptions.

### How do I approach designing software?

I start with required behavior and data constraints, then divide responsibilities into small parts. In this project, Contact represents and validates one record, while ContactService manages the in-memory collection and its add, delete, and update operations. I prefer straightforward designs that are easy to test and maintain, and consider error handling and edge cases before adding complexity. I use tests and feedback to refine the design.

## Use of Generative AI

Generative AI was used as an editing and organization aid while preparing this portfolio README and report. I reviewed the resulting text and artifacts before adding them to the portfolio.
