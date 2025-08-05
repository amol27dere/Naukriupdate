Feature: update profile

  Scenario Outline: Update resume headline
    Given user navigated to Naukri website
    When user enters "<username>" in field
    And user enters "<password>" in field and clicks on login
    And user clicks on profile photo
    And user clicks on View & Update Profile button
    And user navigates and clicks on Resume Headline button
    And user edits resume headline and clicks on save button
    Then verify Last Updated status is todays date

    Examples: 
      | username              | password     |
      | amoldere021@gmail.com | Apache@1604v |
