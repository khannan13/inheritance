package shape;

public class Shape {
    
    void draw() {
        System.out.println("Menggambar bentuk umum");
    }

    public static void main(String[] args) {
        
        Shape[] data = {
            new Circle(),
            new Rectangle(),
            new Triangle()
        };

        for (Shape s : data) {
            s.draw();
        }
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Menggambar Lingkaran");
    }
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Menggambar Persegi Panjang");
    }
}

class Triangle extends Shape {
    @Override
    void draw() {
        System.out.println("Menggambar Segitiga");
    }
}

