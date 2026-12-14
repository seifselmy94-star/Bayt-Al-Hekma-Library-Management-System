BAYT AL HEKMA LIBRARY - TEST RESULTS
====================================

The full console output of one real run is below.
Setup: Student 101 (Ahmed, limit 3), Teacher 102 (Mona, limit 5),
items 201-206 (Book 201, Magazine 202, DVD 203, Books 204-206).

TEST INDEX (search for the text shown in the output):

Test 1  - Borrow and return with late fee
          Book 201, member 101, 6 late days -> "Late Fee: EGP 3.00"

Test 2  - Return on time
          Late days 0 -> "Late Fee: EGP 0.00"

Test 3  - Borrow an item that is already held
          Member 102 tries item 201 -> "Item not Available"

Test 4  - Return with the wrong member ID
          Member 102 returns item 201 -> "this item held by member"

Test 5  - Student 4th borrow rejected (limit 3)
          Member 101, item 204 -> "Cannot borrow you reached the max borrow limit"

Test 6  - Teacher 6th borrow rejected (limit 5)
          Member 102, item 206 -> "Cannot borrow you reached the max borrow limit"

Test 7  - Magazine late fee
          Item 202, 4 late days -> "Late Fee: EGP 1.00"

Test 8  - DVD late fee
          Item 203, 3 late days -> "Late Fee: EGP 3.00"

Test 9  - Letters in a numeric field
          Entered "abc" as member ID -> "Invalid Input", then asked again

Test 10 - Duplicate catalogue ID
          Added item 201 again -> "Cannot add : item id is Already in Items"

All 10 tests passed.

====================================
FULL CONSOLE OUTPUT
====================================



1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 2
choose: 1.Student -- 2.Teacher
inter your type: 1
inter your Id: 101
Enter your name: Ahmed
inter your grade: 10
Register Member Done

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 2
choose: 1.Student -- 2.Teacher
inter your type: 2
inter your Id: 102
Enter your name: Mona
inter your depart: Math
Register Member Done

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 1
choose: 1.Book 2.Magazine 3.DVD
inter your type: 1
inter your Catalogue Id: 201
Enter your Title: Clean code
inter your Author: Robert Martin
Item Added.

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 1
choose: 1.Book 2.Magazine 3.DVD
inter your type: 2
inter your Catalogue Id: 202
Enter your Title: Wired
inter Issue number: 15
Item Added.

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 1
choose: 1.Book 2.Magazine 3.DVD
inter your type: 3
inter your Catalogue Id: 203
Enter your Title: Inception
inter your Minutes: 148
Item Added.

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 1
choose: 1.Book 2.Magazine 3.DVD
inter your type: 1
inter your Catalogue Id: 204
Enter your Title: Java
inter your Author: James
Item Added.

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 1
choose: 1.Book 2.Magazine 3.DVD
inter your type: 1
inter your Catalogue Id: 205
Enter your Title: Spring
inter your Author: Rod
Item Added.

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 1
choose: 1.Book 2.Magazine 3.DVD
inter your type: 1
inter your Catalogue Id: 206
Enter your Title: Python
inter your Author: Guido
Item Added.

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 3
Book --- ID:201 --- Clean code --- Author: Robert Martin --- isAvailable
Magazine --- ID:202 --- Wired --- issueNumber: 15 --- isAvailable
DVD --- ID:203 --- Inception --- Duration Minutes: 148 --- isAvailable
Book --- ID:204 --- Java --- Author: James --- isAvailable
Book --- ID:205 --- Spring --- Author: Rod --- isAvailable
Book --- ID:206 --- Python --- Author: Guido --- isAvailable

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 4
ID: 101 --- Ahmed --- Grade: 10 --- Held Number: 0 --- 3 borrowLimit
ID: 102 --- Mona --- Department: Math --- Held Number: 0 --- 5 borrowLimit

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 101
inter item Id: 201
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 101
inter Item Id: 201
inter Late Days: 6
Late Fee: EGP 3.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 101
inter item Id: 201
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 101
inter Item Id: 201
inter Late Days: 0
Late Fee: EGP 0.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 101
inter item Id: 201
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 102
inter item Id: 201
Item not Available 

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 102
inter Item Id: 201
inter Late Days: 0
this item held by member

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 101
inter Item Id: 201
inter Late Days: 0
Late Fee: EGP 0.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 101
inter item Id: 201
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 101
inter item Id: 202
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 101
inter item Id: 203
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 101
inter item Id: 204
 Cannot borrow you reached the max borrow limit

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 101
inter Item Id: 201
inter Late Days: 0
Late Fee: EGP 0.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 101
inter Item Id: 202
inter Late Days: 0
Late Fee: EGP 0.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 101
inter Item Id: 203
inter Late Days: 0
Late Fee: EGP 0.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 102
inter item Id: 201
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 102
inter item Id: 202
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 102
inter item Id: 203
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 102
inter item Id: 204
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 102
inter item Id: 205
 Borrow Successful

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: 102
inter item Id: 206
 Cannot borrow you reached the max borrow limit

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 102
inter Item Id: 202
inter Late Days: 4
Late Fee: EGP 1.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 6
inter your Id: 102
inter Item Id: 203
inter Late Days: 3
Late Fee: EGP 3.00

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 5
inter your Id: abc
Invalid Input
inter your Id: 1
inter item Id: 1
Cannot Borrow member not found

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 201
Invalid Choice

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 1
choose: 1.Book 2.Magazine 3.DVD
inter your type: 1
inter your Catalogue Id: 201
Enter your Title: test
inter your Author: someone
Cannot add : item id is Already in Items

1. Add Item
2. Register Member
3. Display items
4. Display Members
5. Borrow Item
6. Return Item
0. Exit
Enter your Choice: 0
Good Bye