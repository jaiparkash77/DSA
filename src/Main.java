void main() {
//    Prime Number
    int number = 12;
    boolean isPrimeNumber = isPrime(number);
    System.out.println(isPrimeNumber);
}

static boolean isPrime(int number) {
    if (number <= 1) {
        return false;
    }
    int start = 2;
    while (start * start <= number) {
        if (number % start ==0 ){
            return false;
        }
        start++;
    }

    return start * start > number;
}

