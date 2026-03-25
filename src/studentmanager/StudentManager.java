package studentmanager;
import java.util.*;
public class StudentManager {
    ArrayList<Student> list = new ArrayList<>();
    HashMap<String, Student> map = new HashMap<>();
    public void add(Student s) {
        if (map.containsKey(s.getId())) {
            System.out.println("ID already exists!");
            return;
        }
        list.add(s);
        map.put(s.getId(), s);
        System.out.println("Added successfully!");
    }
    public void edit(String id, String name, double marks) {
        Student s = map.get(id);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        s.setName(name);
        s.setMarks(marks);
        System.out.println("Updated successfully!");
    }
    public void delete(String id) {
        Student s = map.get(id);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        list.remove(s);
        map.remove(id);
        System.out.println("Deleted successfully!");
    }
    public void display() {
        if (list.isEmpty()) {
            System.out.println("List is empty!");
            return;
        }
        for (Student s : list) {
            System.out.println(s);
        }
    }
    public void bubbleSort() {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getMarks() > list.get(j + 1).getMarks()) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
        System.out.println("Sorted by Bubble Sort!");
    }
    public void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }
    private int partition(int low, int high) {
        double pivot = list.get(high).getMarks();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list.get(j).getMarks() < pivot) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }
    public Student linearSearch(String name) {
        for (Student s : list) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }
    public Student binarySearch(double marks) {
        int left = 0, right = list.size() - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (list.get(mid).getMarks() == marks)
                return list.get(mid);
            else if (list.get(mid).getMarks() < marks)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return null;
    }
}