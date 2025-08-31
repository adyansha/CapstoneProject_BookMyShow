Feature: Login to BookMyShow

@loginmodule1
Scenario Outline: Valid login with mobile and OTP then return to login
Given User is on home page and select city "<city>"
When User is on Login Page
And User enters mobile number "<mobile>"
And Clicks on Continue
Then Verify Otp page 
And back to login page
And close popup
Examples:
| city         | mobile      |
| Yamunanagar  | 9999999999  |
| Chandigarh   | 8888888888  |

@loginmodule2
Scenario Outline: Invalid mobile shows proper message
Given User is on home page and select city "<city>"
When User is on Login Page
And User enters a invalid mobile number "<mobile>"
And Clicks on Continue
Then Verify message "<error>"
Examples:
| city         | mobile      | error                  |
| Yamunanagar  | 12345       | Invalid mobile number  |
| Chandigarh   | 12          | Invalid mobile number  |

@loginmodule3
Scenario Outline: UI visibility states for login controls
Given User is on home page and select city "<city>"
When User is on Login Page
Then verify that mobile number field is visible
Examples:
| city         |
| Yamunanagar  |
| Chandigarh   |
