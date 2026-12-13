# CS-320 Software Test, Automation, and Quality Assurance

This repository contains portfolio artifacts from CS-320. The included Contact Service files demonstrate my experience creating Java classes and JUnit tests based on specific software requirements. The Summary and Reflections Report discusses my testing approach, the techniques I used, and what I learned about software quality throughout the course.

## Report

[View the Summary and Reflection Report (PDF)](Summary%20and%20Reflection%20Report.pdf)

## Reflection

I can help ensure that my code, program, or software is functional and secure by testing throughout the development process instead of waiting until the program is finished. In this project, I used JUnit tests to check both valid and invalid inputs. For example, I tested required field lengths, null values, duplicate IDs, and other restrictions from the customer requirements. Testing these situations helped confirm that the program behaved correctly even when it received unexpected input. I also learned that regularly testing smaller parts of a program makes it easier to find and fix problems before they affect other parts of the software.

I interpret user needs by first turning the customer's requirements into specific behaviors that the program must support. For the contact service, this meant translating requirements such as field length limits, unique IDs, and required values into both program validation and JUnit tests. Breaking the requirements into smaller testable pieces helped me make sure that each requirement was actually implemented rather than assuming the program worked correctly.

When designing software, I try to break the problem into smaller classes and responsibilities before writing the complete program. I also consider how each part of the program will be tested. During this project, separating the contact object from the contact service made the code easier to understand and test. Going forward, I would continue using a requirement-based approach, writing focused tests, and keeping the code organized so that changes can be made without unnecessarily affecting other parts of the application.
