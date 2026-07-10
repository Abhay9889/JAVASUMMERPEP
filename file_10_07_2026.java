/** ===============================
// Lambda Expressions in Java
 ===============================

*/


// A Lambda Expression is a nameless function.
// ======================================================
// Example 1 : Addition (void method)
// ======================================================

public void m(int a, int b){
    System.out.println(a + b);
}

(a, b) -> System.out.println(a + b);



// Example 1
public void add(int x, int y){
    System.out.println(x + y);
}
(x, y) -> System.out.println(x + y);

// Example 2
public void multiply(int a, int b){
    System.out.println(a * b);
}
(a, b) -> System.out.println(a * b);

// Example 3
public void subtract(int a, int b){
    System.out.println(a - b);
}
(a, b) -> System.out.println(a - b);


// ======================================================
// Example 2 : Square (return type)
// ======================================================

// Normal Method
public int squareIt(int n){
    return n * n;
}

// Lambda Expression
n -> n * n;

// More Examples

// Example 1
public int cube(int n){
    return n * n * n;
}
n -> n * n * n;

// Example 2
public int doubleValue(int n){
    return n * 2;
}
n -> n * 2;

// Example 3
public int increment(int n){
    return n + 1;
}
n -> n + 1;


// ======================================================
// Example 3 : String Length
// ======================================================

// Normal Method
public int m1(String s){
    return s.length();
}

// Lambda Expression
s -> s.length();

// More Examples

// Example 1
public String upper(String s){
    return s.toUpperCase();
}
s -> s.toUpperCase();

// Example 2
public String lower(String s){
    return s.toLowerCase();
}
s -> s.toLowerCase();

// Example 3
public boolean isEmpty(String s){
    return s.isEmpty();
}
s -> s.isEmpty();


// ======================================================
// Example 4 : Maximum of Two Numbers
// ======================================================

// Normal Method
public int max(int a, int b){
    return a > b ? a : b;
}

// Lambda Expression
(a, b) -> a > b ? a : b;

// More Examples

public int min(int a, int b){
    return a < b ? a : b;
}
(a, b) -> a < b ? a : b;

public int sum(int a, int b){
    return a + b;
}
(a, b) -> a + b;

public int product(int a, int b){
    return a * b;
}
(a, b) -> a * b;


// ======================================================
// Example 5 : Even Number
// ======================================================

// Normal Method
public boolean isEven(int n){
    return n % 2 == 0;
}

// Lambda Expression
n -> n % 2 == 0;

// More Examples

public boolean isOdd(int n){
    return n % 2 != 0;
}
n -> n % 2 != 0;

public boolean isPositive(int n){
    return n > 0;
}
n -> n > 0;

public boolean isNegative(int n){
    return n < 0;
}
n -> n < 0;


// ======================================================
// Example 6 : No Parameters
// ======================================================

// Normal Method
public void display(){
    System.out.println("Welcome");
}

// Lambda Expression
() -> System.out.println("Welcome");

// More Examples

public void hello(){
    System.out.println("Hello");
}
() -> System.out.println("Hello");

public void bye(){
    System.out.println("Good Bye");
}
() -> System.out.println("Good Bye");

public void message(){
    System.out.println("Java Lambda");
}
() -> System.out.println("Java Lambda");


// ======================================================
// Summary
// ======================================================

// public void m(int a,int b)
// (a,b) -> System.out.println(a+b);

// public int squareIt(int n)
// n -> n*n;

// public int m1(String s)
// s -> s.length();

// public boolean isEven(int n)
// n -> n%2==0;

// public int max(int a,int b)
// (a,b) -> a>b?a:b;

// public void display()
// () -> System.out.println("Welcome");
