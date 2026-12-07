void main() {
//    Check an Armstrong number
//    153 is an Armstrong number

    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    boolean isArmStrong = isArmstrong(num);
    System.out.println(isArmStrong);
}

static boolean isArmstrong(int num) {
    int original = num;
    int sum = 0;
    while(num > 0) {
        int rem = num % 10;
        num = num / 10;
        sum = sum + rem * rem * rem;
    }
    return sum == original;
}
