# CS 320 Software Test, Automation, and Quality Assurance

This repository has my contact service from Project One, which includes the Contact and ContactService classes along with their JUnit tests, and my summary and reflections report from Project Two.

## How can I ensure that my code, program, or software is functional and secure?

I make sure my code is functional by testing it against every requirement instead of assuming it works because it compiles. For the contact service each requirement got its own tests, one for a valid value and others for the values that should be rejected, like a contact ID that's 11 characters long, a null name, or a phone number with letters in it. I also tested values right at the limit, like a 10 character first name and a 30 character address, since off by one mistakes are easy to make. All of the tests are automated with JUnit, so I can run them again any time I change something and know right away if I broke something that used to work. For security I put all the validation in the setters and had the constructor call them, so the same checks run when a contact is created and when it's updated and bad data can never get in. The contact ID is also declared final so it can't be changed after it's set.

## How do I interpret user needs and incorporate them into a program?

I start with the requirements the customer gave and turn each one into something specific I can build and test. The customer said the phone number had to be exactly 10 digits, so the code checks for exactly 10 digits and the tests try numbers that are too short, too long, and not all digits. They said the contact ID couldn't be updated, so it's final in the code and there's no method to change it. Writing the tests straight from the requirements is a good way to make sure nothing the customer asked for gets missed, since every requirement has a test that proves it works. If a requirement isn't clear I'd rather ask than guess, because building the wrong thing well still doesn't help the user.

## How do I approach designing software?

I start with the requirements and then break the program into small pieces that each have one job. In the contact service the Contact class only holds and validates the data for one contact, and ContactService handles adding, deleting, and updating contacts. That made the code easier to test since I could check each class by itself. I also think about efficiency early. The service stores contacts in a HashMap using the ID as the key, so finding, updating, or deleting a contact only takes one lookup. Using the same design for the task and appointment services made those a lot faster to build. This course also changed how I think about testing, since now I plan for it from the start and write tests along with the code instead of waiting until the end.
