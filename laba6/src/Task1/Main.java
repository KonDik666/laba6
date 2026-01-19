package Task1;

public class Main {
    static void main(String[] args) {
        Task1 obj = new Task1();
        obj.assign('A');
        System.out.println(obj.first);

        obj.assign("Hello");
        System.out.println(obj.second);

        obj.assign(new char[]{'Z'});
        System.out.println(obj.first);

        obj.assign(new char[]{'J','a','v','a'});
        System.out.println(obj.second);



    }
}
