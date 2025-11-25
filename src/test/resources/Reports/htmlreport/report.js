$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("src/test/resources/Features/5_Reporting.feature");
formatter.feature({
  "name": "Verify the functions of PlugIn Report Generation of Cucumber",
  "description": "",
  "keyword": "Feature",
  "tags": [
    {
      "name": "@EtoE"
    }
  ]
});
formatter.scenario({
  "name": "First ensure the invalid login of the face book page",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@EtoE"
    },
    {
      "name": "@mk"
    },
    {
      "name": "@bala"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "with good internet connection browser and url launched page one",
  "keyword": "Given "
});
formatter.match({
  "location": "FaceBookReportMaking.with_good_internet_connection_browser_and_url_launched_page_one()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "give the username \"LegendSaravana\" and password \"bestbestbest\" corresponding area wise one",
  "keyword": "When "
});
formatter.match({
  "location": "FaceBookReportMaking.give_the_username_and_password_corresponding_area_wise_one(String,String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "press the login button and wait a second see the negative result one",
  "keyword": "Then "
});
formatter.match({
  "location": "FaceBookReportMaking.press_the_login_button_and_wait_a_second_see_the_negative_result_one()"
});
formatter.result({
  "status": "passed"
});
formatter.embedding("image/png", "embedded0.png");
formatter.after({
  "status": "passed"
});
});