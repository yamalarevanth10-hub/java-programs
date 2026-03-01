import java.util.Scanner;

class FirstUnique {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
String s = scan.next();
int result = firstUniqueChar(s);
System.out.println(result);
}
// count frequency
public static int firstUniqueChar(String s) {
int[] freq = new int[26];
for(int i = 0; i < s.length(); i++) {
freq[s.charAt(i) - 'a']++;
}
// Finding the First Unique Character
for(int i = 0; i < s.length(); i++) {
if(freq[s.charAt(i) - 'a'] == 1) {
return i;
}

}
return -1;
}

}