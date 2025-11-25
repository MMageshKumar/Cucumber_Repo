Feature: Verify the login page function in facebook 
  
  @TestNG
  Scenario Outline: Check the login page using Bulk of invalid datas
  Given user should in the site of facebook login 
  When user should insert the "<username>" and "<password>"
  Then user after click the li
  
  Examples:
|username|password|
|Barath|987654|
|Thurai|34567|
|Rajesh|34567654|
|Naren|8357583|

