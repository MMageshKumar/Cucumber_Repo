Feature: Login the Facebook account using username and password

  @Sanity
  Scenario: Facebook login first page
    Given facebook url to launch from chrome browser
    When insert the valid username "Pon Mariyappan" and password "123456" at corresponding area
    Then click the login button
