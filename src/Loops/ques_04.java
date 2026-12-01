package Loops;
// Print all alphabets with their corrrsponding ASCII values
public class ques_04 {
    static void main() {
        for(int i = 1;i<=26;i++){  // Ascii of A = 65;
            System.out.print((char)(i+64) +" ");
            System.out.println(i+ 64);
        }
    }
}
