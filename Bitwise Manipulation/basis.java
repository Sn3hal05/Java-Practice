public class basis{
    public static void main(String[] args) {
        int a = 5; // Binary: 0101
        int b = 6; // Binary: 0110

        // Bitwise AND
        int andResult = a & b; // Binary: 0100 (Decimal: 4)
        System.out.println("Bitwise AND: " + andResult);

        // Bitwise OR
        int orResult = a | b; // Binary: 0111 (Decimal: 7)
        System.out.println("Bitwise OR: " + orResult);

        // Bitwise XOR
        int xorResult = a ^ b; // Binary: 0110 (Decimal: 6)
        System.out.println("Bitwise XOR: " + xorResult);

        // Bitwise NOT
        int notResult = ~a; // Binary: ...11111010 (Decimal: -6)
        System.out.println("Bitwise NOT: " + notResult);

        // Left Shift
        int leftShiftResult = a << 1; // Binary: 1010 (Decimal: 10)
        System.out.println("Left Shift: " + leftShiftResult);

        // Right Shift
        int rightShiftResult = a >> 1; // Binary: 0010 (Decimal: 2)
        System.out.println("Right Shift: " + rightShiftResult);
    }
}