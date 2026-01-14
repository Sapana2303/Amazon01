Feature: Amazon

Background:
  Given user opens Amazon application
  And user performs mouse hover on the account and list
  And user clicks on sign in button
  When user enters Mobile number "9322731743"
  And user clicks on continue button
  And user enters password "12345678"
  And user clicks on sign in submit button

Scenario: Verify Amazon login with valid credentials
 
 
Scenario: Verify the Product purchase Successfully
 And user enters the "darma touch face wash" in the search box
 And user selects a product from the search results
 And user clicks on the Add to Cart button
 And user clicks on the Cart icon
 And user clicks on the Proceed to Buy all 3 button
 And user verify the text and URL of the product page.
 Then user should see the order confirmation page with order detail


  
