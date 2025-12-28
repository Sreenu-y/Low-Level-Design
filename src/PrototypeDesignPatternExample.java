interface Prototype extends Cloneable {
    Prototype clone();
}

class Shape implements Prototype {
    private String shape;
    private int x, y;

    public Shape(String shape, int x, int y) {
        this.shape = shape;
        this.x = x;
        this.y = y;
    }


    public Prototype clone() {
        try {
            return (Shape) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void setShape(String shape) {
        this.shape = shape;
    }

    public void display() {
        System.out.println(shape + "(" + x + " ," + y + ")");
    }
}

public class PrototypeDesignPatternExample {
    public static void main(String[] args) {
        Shape original = new Shape("Rectangle", 2, 3);
        Shape copy = (Shape) original.clone();
        copy.setShape("Triangle");
        copy.display();
    }
}
