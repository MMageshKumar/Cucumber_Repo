
Feature: Verify the login page function in facebook 
  
  @Smoke
  Scenario Outline: Check the login page using Bulk of invalid datas
  Given user should in the site of facebook login 
  When user should insert the "<username>" and "<password>"
  Then user after click the li
  
  Examples:
    |username|password|
    |velusamy|987654|
    |arumugasamy|34567|
    |ramachandran|34567654|
    |mani|8357583|


