public class Task9 {
    interface CanMove {
        Double speed();
    }

    interface CanFly extends CanMove {
        Double speed(CanFly canFly);
    }

    static void main(String[] args) {
    }
}
