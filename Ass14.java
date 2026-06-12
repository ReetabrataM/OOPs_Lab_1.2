public class Ass14 {
    public static void main(String args[]){
        Complex c1 = new Complex(3,2);
        Complex c2 = new Complex(4,-2);

        Complex sum = Complex.add(c1, c2);
        Complex product = Complex.multiply(c1, c2);

        System.out.println("Sum: " + sum.real + " + " + sum.imaginary + "i");
        System.out.println("Product: " + product.real + " + " + product.imaginary + "i");

    }
}

class Complex{
    int imaginary;
    int real;

    Complex(int real,int imaginary){
        this.real=real;
        this.imaginary=imaginary;
    }

    Complex(){
        this(0,0);
    }
    Complex(int real){
        this(real,0);
    }

    static Complex add(Complex x,Complex y){
        Complex res = new Complex();
        res.real += (x.real+y.real);
        res.imaginary += (x.imaginary+y.imaginary);
        return res;
    }

    static Complex multiply(Complex x,Complex y){
        Complex res = new Complex();
        res.real = (x.real * y.real) - (x.imaginary * y.imaginary);
        res.imaginary = (x.real * y.imaginary) + (x.imaginary * y.real);
        return res;
    }
}