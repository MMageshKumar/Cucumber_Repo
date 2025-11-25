
@EtoE
Feature: Verify the functions of PlugIn Report Generation of Cucumber

@mk @bala
Scenario: First ensure the invalid login of the face book page 
Given with good internet connection browser and url launched page one
When give the username "LegendSaravana" and password "bestbestbest" corresponding area wise one
Then press the login button and wait a second see the negative result one

@mk
Scenario: Next check the New account creation page
  Given with good internet connection browser and url launched page one
When press the create account link one
And give all registeration values with one invalid one
Then press the ok button see the negative result one

@mk
Scenario: First ensure the invalid login of the face book page again one time two
  Given with good internet connection browser and url launched page one
When give the username "Pothys" and password "PooraKumbam" corresponding areawise two
Then press the login button and wait a second see the negative result one

@mk
Scenario: Next check the New account creation page again one time two
  Given with good internet connection browser and url launched page one
When press the create account link two
And give all registeration values with one invalid two
Then press the ok button see the negative result two
