public class Task2 {
    static void main(String[] args) {

    }
    public interface CanFly {
        void fly();
    }
    public interface CanMove {
        void move();
    }
    public interface CanEat {
        void eat();
    }
    public class Dog implements CanMove, CanEat {
        @Override
        public void eat() {

        }

        @Override
        public void move() {

        }
    }
    public class Duck implements CanEat, CanMove, CanFly {
        @Override
        public void eat() {

        }

        @Override
        public void fly() {

        }

        @Override
        public void move() {

        }
    }
    public class Car implements CanMove{
        @Override
        public void move() {

        }
    }
    public class Airplane implements CanFly {
        @Override
        public void fly() {

        }
    }
}