class Stud {
    String name;
    int num;

    void getdata(String n, int no) {
        name = n;
        num = no;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Num: " + num);
    }
} 
class Demo {
    public static void main(String[] args) {
        Stud s1 = new Stud();
        s1.getdata("mohit", 100);   // ✔ semicolon added
        s1.display();
    }
}
