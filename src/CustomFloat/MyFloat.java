/*
Author: Patrick McBee
Compiler: Netbeans 
Source:CustomFloat

Action: This class is a custom floating-point data type that stores decimal values
        (0.xxx form) as individual digits in a character array. This allows manual 
        control of input, output, and arithmatic operations without using java's 
        built in float type.

        class provides
        - storage to 20 digits (using a char array)
        - A Read() function to input a decimal value from keyboard
        - A Write() function to output the value in a decimal form
        - A MaxDigits() and Digits() to return array size and used digits 
        - An Add() function to add two MyFloat objects using standard addition
        - An equals() function to compare two MyFloat values for equality
 */
package CustomFloat;
import java.util.*;

class MyFloat {
    private final int MAX_DIGITS = 20;
    private char [] Number = new char[MAX_DIGITS + 1];
    private char NumberofDigits;

    
/*======================Default constructor ===================================
Action:Initializes MyFloat object setting number of digits to 0 and clearing
       array elements.
Param:N/A
Returns:N/A
Preconditions:N/A
*/    
public MyFloat() 
{
    NumberofDigits = 0;  
}


/*
Action: Returns the max number of digits that can be stored in MyFloat array
Param: N/A
Returns: (int) the constant (MAX_DIGITS)
Precondition: MyFloat must be made.
*/    
public int MaxDigits()
{
    return MAX_DIGITS;
}


/*====================== Digit Method ====================================
Action: Returns the number of digits currently stored in the MyFloat object
Param: N/A
Returns: (int) the number of digits, converted from char to int 
Preconditions: MyFloat must be made
*/
public int Digits()
{
    return NumberofDigits;
}


//============== Write Function ======================================
/*
Action : Writes a leading '0', '.', and all stored digits. If there are no digits
        displays '0.?'
Parameters : N/A 
Returns: N/A
Preconditions: NumberofDigits and Number[] must be set
*/
public void Write(){
    System.out.print("0.");
    if (NumberofDigits == 0){
        System.out.print("?");
        return;
    }    
    // checks for last non-zero digit
    int LastNonZero = NumberofDigits;
    while (LastNonZero > 0 && Number[LastNonZero] == 0){
        LastNonZero--;
    }
    // prints for single "0"
    if (LastNonZero == 0){
        System.out.print("0");
    } else {
        for (int i = 1; i <= LastNonZero; i++){
            System.out.print((int) Number[i]);
        }
    }
}


/*===================== Read Funtion ========================================
Action : Function will read input from standard input and stores digits into the
         Number array. Whitespace and leading zeros are skipped. If the first
         non-space character is not '.' then the read is invalid and NumberofDigits
         is set to 0
Parameters : N/A
Returns:N/A
Preconditions: User must input a valid decimal number (.1234). MyFloat object must
               already exist. 
*/
public void Read() throws java.io.IOException {
    // New Data
    for (int i = 0; i < Number.length; i++)
        Number[i] = 0;
    NumberofDigits = 0;

    int ch;

    //  Skip whitespace
    do {
        ch = System.in.read();
    } while (ch != -1 && Character.isWhitespace(ch));
    if (ch == -1) {  // EOF before anything
        return;
    }

    // Skip leading zeros (before the decimal point)
    while (ch == '0') {
        ch = System.in.read();
        if (ch == -1) return; // EOF after zeros
    }

    //  First non-whitespace/non-zero must be '.'
    if (ch != '.') {
        NumberofDigits = 0;
        return;
    }

    // Start reading digits after the decimal point
    ch = System.in.read();
    while (ch >= '0' && ch <= '9') {
        if (NumberofDigits < MAX_DIGITS) {
            Number[++NumberofDigits] = (char)(ch - '0'); // store numbers 0–9
        } else {
            break; // max reached 
        }
        ch = System.in.read();
    }
}


/*============================= Add Funciton ==================================
Action : Adds two MyFloat objects (this and Y) digit by digit, using addition
        arithmetic Sum with carry bit. Checks for larger integer and pads '0' 
        for shorter int. Carry into the ones place on left hand of decimal is 
        ignored.
        
Parameters : MyFloat Y
Returns: MyFloat Z
Preconditions: Both MyFloat objects (this and Y) must have valid digit arrays and
               NumberofDigits values
*/
public MyFloat Add(MyFloat Y){
    MyFloat Z = new MyFloat();
    int Carry = 0; 
    int Len;
    
    char[] Xnum = this.Number;
    char[] Ynum = Y.Number;
    char[] Znum = Z.Number;
    
    // int values
    int XDigits = this.Digits();
    int YDigits = Y.Digits();
    
  
    if (XDigits > YDigits)
            Len = XDigits;
            else
            Len = YDigits;
    
// Pad for shorter number
    for (int i = XDigits + 1; i <= Len; i++){
        Xnum[i] = (char)0;
    }
    for (int i = YDigits + 1; i <= Len; i++){
        Ynum[i] = (char)0;
    }
// addition
    for (int i = Len; i >= 1; i--){
        int Sum = Xnum[i] + Ynum[i] + Carry;
        
        if (Sum >= 10){
            Znum[i] = (char)(Sum - 10);
            Carry = 1;
        } else {
            Znum[i] = (char)Sum;
            Carry = 0;
        }
    }
  Z.NumberofDigits = (char)Len;
  return Z;  
}


/*========================== equals Function ==================================
Action : Compares two MyFloat objects for equality while ignoring trailing zeros.
Parameters : MyFloat Y
Returns: boolean true if both objects are equal, false otherwise. 
Preconditions: Both MyFloat objects (this and Y) must have valid digit arrays and
               NumberofDigits values. 
*/
public boolean equals(MyFloat Y){
    // digit counts 
    
    int XDigits = this.Digits();
    int YDigits = Y.Digits();
    
    //trim
    while (XDigits > 0 && this.Number[XDigits] == 0){
        XDigits--;
    }
    while (YDigits > 0 && Y.Number[YDigits] == 0){
        YDigits--;
    }
    
    //compare length
    if (XDigits != YDigits){
        return false;
    }
    //compare digits 
    for (int i = 1; i <= XDigits; i++){
        if (this.Number[i] != Y.Number[i]){
            return false;
        }
    }
    return true;
}
}

/*====================== Output Results ===================================

Read function
============ Testing Read function ==================

Enter a MyFloat ==> .4530

After read,   X = '0.453'


Digits() & MaxDigits()
============ Testing Digits and MaxDigits  ============

X.MaxDigits() = 20

Enter MyFloat ==> .46898

Digits(0.46898) = 5


Add()
============ Testing Addition for MyFloats ============

Enter a MyFloat X ==> .02548000
Enter another MyFloat Y ==> .25847

  X    0.02548
+ Y    0.25847
-----------------
  Z    0.28395


equals()
============ Testing Equality for MyFloats  ===========

Enter X  ==> 00.586
Enter Y  ==> .586


0.586 is equal to 0.586

*/



/*-------------------------Test-------------------------------------------

Test Whitespace in Read()
============ Testing Read function ==================

Enter a MyFloat ==>        .1

After read,   X = '0.1'


Test for leading 0's 
============ Testing Read function ==================

Enter a MyFloat ==> 0000000000000000000.5

After read,   X = '0.5'


Test nonwhitespace in Read() if not '.'
============ Testing Read function ==================

Enter a MyFloat ==>        1.4684

Input error! 

After read,   X = '0.?'


Test javaException
============ Testing Read function ==================

Enter a MyFloat ==> fasdfasf

Input error! 

After read,   X = '0.?'


Test Digits() for numbers not a float validating the write (0.?)
============ Testing Digits and MaxDigits  ============

X.MaxDigits() = 20

Enter MyFloat ==> 55556456456165

Digits(0.?) = 0


Test if read() stops processing after 20 digits read 
============ Testing Read function ==================

Enter a MyFloat ==> .1234567891011121314151617181920

After read,   X = '0.12345678910111213141'


Test for trailing 0's in Read 
============ Testing Read function ==================

Enter a MyFloat ==> .2615000000

After read,   X = '0.2615'


Test for strings instead of int in Digits() 
============ Testing Digits and MaxDigits  ============

X.MaxDigits() = 20

Enter MyFloat ==> asdfsdfasg

Digits(0.?) = 0


Test add() for carry on 1's 
============ Testing Addition for MyFloats ============

Enter a MyFloat X ==> .999
Enter another MyFloat Y ==> .1

  X    0.999
+ Y    0.1
------------
  Z    0.099


Test comparison of both objects, one with trailing 0's
============ Testing Equality for MyFloats  ===========

Enter X  ==> .2
Enter Y  ==> .20000


0.2 is equal to 0.2



This test the comparison of the 2 arrays using more 0's than other
============ Testing Equality for MyFloats  ===========

Enter X  ==> 00000.555
Enter Y  ==> .555


0.555 is equal to 0.555


*/