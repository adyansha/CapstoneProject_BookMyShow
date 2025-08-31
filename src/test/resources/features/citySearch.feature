Feature: City Search Module

Background:
Given User is on the city selection page

@citySearchModule1
Scenario Outline: Search for a valid city name
When I search for city "<validcity>"
Then I should see "<validcity>" in the search results
And verify dropdown text should be "<validcity>"
    
Examples:
|validcity  	|
|Delhi			|
|Mumbai			|

@citySearchModule2
Scenario Outline: Search for an invalid city name
When I search for city "<invalidcity>"
Then I should see an error message "<message>"
    
Examples:
|invalidcity  		|message          	|
|AbcCity			|No results found.	|
|City12				|No results found.	|

@citySearchModule3
Scenario Outline: Select city by choosing a city icon
When I select the city icon "<cityicon>"
Then verify dropdown text should be "<cityicon>"
    
Examples:
|cityicon  	|
|Mumbai		|
|Chandigarh	|

@citySearchModule4
Scenario Outline: View all cities and validate additional city names
When I click on "<textlink>"
Then I should see city names like "<city1>" and "<city2>" 
And verify "<city1>" and "<city2>" should not be in popular cities
    
Examples:
|city1  		|city2      |textlink           |
|Yamunanagar 	|Meerut		|View All Cities	|
