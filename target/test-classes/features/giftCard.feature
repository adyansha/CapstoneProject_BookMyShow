Feature: Gift Card Module

Background:
Given User is on home page and select city "Yamunanagar"
    
@GiftCardModule1
Scenario Outline: Navigate to the Gift Card section and validate Check Gift Card Balance icon
When User navigate to the gift card section
And User click on the "<linktext>" icon
And User enter an invalid voucher code "<code>"
And User click on the "<btnTxt>" button
Then User should see an error message "<message>"
    
Examples:
|linktext            	 	|code     	|message            	|btnTxt       	|	
|Check Gift Card Balance	|CODE1234	|Please verify input	|Check Balance	|	

