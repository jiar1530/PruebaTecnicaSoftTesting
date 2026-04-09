#Author: Ivan Carpintero

Feature: Successful authentication in the portal

  Scenario Outline: Validate successful user authentication
    Given that a "User" enters the portal
    #WHen the user enters their '<username>' and '<password>'
    When I enter personal data into the Form '<First Name>' '<Last Name>' '<Phone>' '<Country>' '<Email>' '<Password>'
    Then Confirmo Ingreso a la Pagina

    Examples:
      | First Name | Last Name | Phone      | Country | Email             | Password    |
      | Jairo      | Perez     | 1234567890 | Albania | jairo@example.com | prueba123 |
