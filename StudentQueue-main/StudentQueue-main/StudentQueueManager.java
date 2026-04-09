public class StudentQueueManager {

    private Student[] queue = new Student[100]; // array to store students
    private int front = 0; // front index
    private int rear = -1; // rear index
    private int size = 0; // number of elements

    // ===== ADD =====
    public void add(Student s) {
        if (size == queue.length) {
            System.out.println("Queue is full");
            return;
        }

        rear++;
        queue[rear] = s; // insert at rear
        size++;
    }

    // ===== DISPLAY =====
    public void display() {
        for (int i = front; i <= rear; i++) {
            queue[i].display(); // display each student
        }
    }

    // ===== EDIT =====
    public void edit(String id, String newName, double newMarks) {
        try {
            boolean found = false;

            for (int i = front; i <= rear; i++) {
                if (queue[i].id.equals(id)) {
                    queue[i].name = newName; // update name
                    queue[i].marks = newMarks; // update marks
                    found = true;
                    break;
                }
            }

            if (!found) throw new Exception("Not found");

        } catch (Exception e) {
            System.out.println("Edit Error: " + e.getMessage());
        }
    }

    // ===== DELETE =====
    public void delete(String id) {
        try {
            boolean found = false;

            for (int i = front; i <= rear; i++) {
                if (queue[i].id.equals(id)) {

                    // shift elements left
                    for (int j = i; j < rear; j++) {
                        queue[j] = queue[j + 1];
                    }

                    rear--;// update rear index
                    size--;// decrease size
                    found = true;
                    break;
                }
            }

            if (!found) throw new Exception("Not found");

        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    // ===== BUBBLE SORT =====
    public void bubbleSort() {
        try {
            for (int i = front; i < rear; i++) {
                for (int j = front; j < rear - (i - front); j++) {

                    if (queue[j].marks > queue[j + 1].marks) {
                        Student temp = queue[j];
                        queue[j] = queue[j + 1];
                        queue[j + 1] = temp;
                        //swap elements
                    }
                }
            }

            display();

        } catch (Exception e) {
            System.out.println("Sort Error: " + e.getMessage());
        }
    }

    // ===== SELECTION SORT =====
    public void selectionSort() {
        try {
            for (int i = front; i < rear; i++) {
                int min = i; //assume curren index is smallest

                for (int j = i + 1; j <= rear; j++) {
                    if (queue[j].marks < queue[min].marks) {
                        min = j; //update min index
                    }
                }

                Student temp = queue[i];
                queue[i] = queue[min];
                queue[min] = temp;
                //swap elements
            }

            display();

        } catch (Exception e) {
            System.out.println("Sort Error: " + e.getMessage());
        }
    }

    // ===== LINEAR SEARCH =====
    public void linearSearch(String id) {
        try {
            for (int i = front; i <= rear; i++) {
                if (queue[i].id.equals(id)) {
                    queue[i].display();
                    return;
                }
            }

            throw new Exception("Not found");

        } catch (Exception e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

    // ===== BINARY SEARCH =====
    public void binarySearch(double marks) {
        try {
            bubbleSort(); // must sort first

            int left = front;
            int right = rear;

            while (left <= right) {
                int mid = (left + right) / 2;

                if (queue[mid].marks == marks) {
                    queue[mid].display();
                    return;
                } else if (queue[mid].marks < marks) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            throw new Exception("Not found");

        } catch (Exception e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }
}
