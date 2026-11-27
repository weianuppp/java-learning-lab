class ComplexNumber {
    double realPart;
    double imaginaryPart;

    public ComplexNumber() {
    }

    public ComplexNumber(double realPart, double imaginaryPart) {
        this.realPart = realPart;
        this.imaginaryPart = imaginaryPart;
    }

    ComplexNumber add(ComplexNumber another) {
        double real = realPart + another.realPart;
        double imaginary = imaginaryPart + another.imaginaryPart;
        return new ComplexNumber(real, imaginary);
    }

    ComplexNumber subtract(ComplexNumber another) {
        double real = realPart - another.realPart;
        double imaginary = imaginaryPart - another.imaginaryPart;
        return new ComplexNumber(real, imaginary);
    }
}

public class ComplexNumberDemo {
    public static void main(String[] args) {
        ComplexNumber first = new ComplexNumber();
        first.realPart = 3;
        first.imaginaryPart = 2;

        ComplexNumber second = new ComplexNumber(4, 6);
        ComplexNumber result = first.add(second);

        System.out.println("两复数和的实部是" + result.realPart);
        System.out.println("两复数和的虚部是" + result.imaginaryPart);

        result = first.subtract(second);
        System.out.println("两复数差的实部是" + result.realPart);
        System.out.println("两复数差的虚部是" + result.imaginaryPart);
    }
}
