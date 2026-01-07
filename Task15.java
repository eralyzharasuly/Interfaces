public class Task15 {
    interface Selectable {
        void onSelect();
    }

    interface Updatable extends Selectable {
        void refresh();
    }

    class Screen implements Updatable {
        public void onSelect() {
        }

        public void refresh() {
        }
    }

    public static void main(String[] args) {
    }
}
