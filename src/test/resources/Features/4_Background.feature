Feature: Verify the login page function in facebook Four background and Hooks validations

  Background:
   Given user should in the site of facebook login for background

  @smoke
  Scenario:  Check the login page using one invalid user id and password  
    When insert the valid username "Pon Mariyappan" and password "123456" at corresponding area background
    Then click the "login" button background
    
  @sanity  
    Scenario:  Check the login page using one invalid user id and password 
    When insert the valid username "Putin" and password "Russia" at corresponding area two
    Then click the "ForgotAccount" button background
    
   