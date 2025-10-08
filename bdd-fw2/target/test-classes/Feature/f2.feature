Feature:
Facebook login

  Scenario:
	Login to facebook with valid credential

    Given the browser is launched
    When the user provides the correct email and pass
    And clicks on Login button
    Then the Facebook homepage should be displayed
