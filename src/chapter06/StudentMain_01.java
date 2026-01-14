package chapter06;

public class StudentMain_01 {

    public static void main(String[] args) {

        // 기본생성자를 이용한 student1 객체 생성
        Student_07 student1 = new Student_07();
        
        // 이름, 주소 입력 후 출력
        student1.studentName="솔자바";
        student1.address="종로구";
        student1.showStudentInfo();

        System.out.println();

        //  오버로딩된 생성자를 이용한 초기화 student2
        Student_07 student2 = new Student_07("솔데이터", "강남구");
        student2.showStudentInfo();

        System.out.println();

        // 
        System.out.println(Student_07.getStudentid());
       
        System.out.println(student2.getAddress());

        System.out.println();

        // getter/setter를 이용한 초기화 student3
        Student_07 student3 = new Student_07();
        
        student3.setStudentName("솔데스크");
        student3.setAddress("강남구");
        student3.setGrade(3);
        student3.showStudentInfo();

        System.out.println();

       
        System.out.println("student3 이름: " + student3.getStudentName());
        System.out.println("student3 주소: " + student3.getAddress());
    }
}

