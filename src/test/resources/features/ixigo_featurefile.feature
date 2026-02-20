Feature: Flight booking on ixigo

  Background:
    Given user navigates to the website of ixigo "https://www.ixigo.com"
    Scenario Outline: Search for one-way flight
      When User selects "One Way" trip
      And user enters "<from>" as source city
      And user enters "<to>" as destination city
      And User selects departure date as <date>
      And user selects "<adults>" adults, "<children>" children, "<infants> as travellers"
      And user selects travel class as "<travelClass>"
      And user clicks on search flights button
      Then user gets to see available flights for the route
      Examples:
        |from|to|date|adults|children|infants|travelClass|
        |Bangalore| Delhi| 2 March 2026| 2| 1| 0| Economy|
#        |Kolkata| Kochi| 17 March 2026| 1|0|0| Business|
#        |Hyderabad| Chennai| 28 march 2026| 2|1|1| Premium Economy|