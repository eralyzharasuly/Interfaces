public class Task7 {
    static void main(String[] args) {
        System.out.println(Dream.HOBBY);
        System.out.println(new Hobby());
    }
    interface Desire {
    }
    interface Dream {
        Hobby HOBBY=new Hobby();
    }
    static class Hobby implements Dream, Desire {
        static int INDEX = 1;
        @Override
        public String toString() {
            INDEX++;
            return "" + INDEX;
        }
    }
}
