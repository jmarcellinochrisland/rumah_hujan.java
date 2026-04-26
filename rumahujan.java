import java.util.Scanner;
public class rumahujan {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in); 
System.out.print("Masukkan tinggi: "); 
int n = input.nextInt(); 

// hujan
for (int i = 1; i <= n; i++) { 
for (int j = 1; j <= n + i; j++) { 
System.out.print("'"); 
} 
System.out.println(); 
}
// Atap rumah (segitiga)
for (int i = 1; i <= n; i++) { 
for (int j = 1; j <= n - i; j++) { 
System.out.print(" "); 
} 
if (i == 1) { 
System.out.println("^"); 
} else { 
System.out.print("/"); 
for (int k = 1; k <= (2 * i - 3); k++) { 
System.out.print(" "); 
} 
System.out.println("\\"); 
} 
} 

// Dasar atap
System.out.println("-".repeat(2 * n - 1)); 

// Dinding rumah (persegi panjang)
int tinggiDinding = n;
for (int i = 1; i <= tinggiDinding; i++) { 
System.out.print("|"); 
for (int j = 1; j <= (2 * n - 3); j++) { 
if (i == tinggiDinding) {
System.out.print("_"); 
} else if (i > tinggiDinding/2 && j > (2 * n - 3)/2 - 2 && j < (2 * n - 3)/2 + 2) {
System.out.print(" "); 
} else {
System.out.print(" "); 
}
} 
System.out.println("|"); 
} 

input.close(); 
}
}
