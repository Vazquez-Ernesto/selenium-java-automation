@Navigation
Feature: Navigation
    To see the sections of the site
    Without logging in
    I can use the navigation bar

    Background: I am on the Free Range Testers web without logging in.
        Given I navigate to www.freerangetesters.com

    # Mentorías no está acá: es un link externo (↗) que sale del sitio.
    Scenario Outline: I can access the sections through the navigation bar
        When I go to "<section>" using the navigation bar
        Then I see "<content>"

        Examples:
            | section          | content                                |
            | Inicio           | Laburar en software hoy es un quilombo |
            | Cursos y roadmap | Elegí qué querés aprender.             |

    @Courses
    Scenario: The roadmap starts with the testing fundamentals course
        When I go to "Cursos y roadmap" using the navigation bar
        Then I see "Introducción al Testing de Software"
        And I see "Programación para Testers"

    @Practice
    Scenario: Students have places to practice
        Then I see "Buggy Bank"
        And I see "Automation Sandbox"
