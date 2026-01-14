package chapter06;

public class TakeTrans_08 {

	public static void main(String[] args) {
		// 학생 2명 생성 (studentJames,studentTom)
		// StdInfo studentJames =new StdInfo();
		StdInfo studentJames = new StdInfo("James", 20000);
		StdInfo studentTom = new StdInfo("Tom", 23000);

		// studentJames가 bus100번 버스타기
		Bus bus100 = new Bus(100);

		studentJames.takeBus(bus100);

		// 잔액 및 버스 수입 확인
		studentJames.showInfo();
		// 버스 수입
		bus100.showinfo();
		System.out.println("-----------------------------");

		// Tom이 999번 버스 탑승
		Bus bus999 = new Bus(999);
		studentTom.takeBus(bus999);

		// 학생잔액확인
		studentTom.showInfo();
		// 버스 수입
		bus999.showinfo();

		System.out.println("------------------------------");

		Subway subwayOrange = new Subway("3호선");

		studentJames.takeSubway(subwayOrange);

		studentJames.showInfo();

		subwayOrange.showinfo();
		
		studentTom.takeSubway(subwayOrange);

		studentTom.showInfo();

		subwayOrange.showinfo();
		
		System.out.println("------------------------------");
		
		Subway subwayOrange1 = new Subway("2호선");

		studentJames.takeSubway(subwayOrange1);

		studentJames.showInfo();

		subwayOrange1.showinfo();
		
		studentTom.takeSubway(subwayOrange1);

		studentTom.showInfo();

		subwayOrange1.showinfo();
		

	}
}
