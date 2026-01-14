package chapter06;

public class StdInfo {

	public String studentName;
	public int grade;
	public int money;

	public StdInfo() {
		// 생성자 오버로딩(studentID,studentName,grade,address)

	}

	public StdInfo(String studentName, int money) {
		super();
		this.studentName = studentName;
		this.money = money;

	}

	// 버스
	
	public void takeBus(Bus bus) {
		bus.take(money);

	}

	// 지하철
	public void takeSubway(Subway subway) {
		subway.take(1800);
		this.money -= 1800;

	}

	// 잔액출력 showInfo
	
	public void showInfo() {
		System.out.println(studentName+"님의 남은 잔액은"+money+"입니다");
	}
	
	
	
}
