package chap06.p04;

public class CarTest2 {

	public static void main(String[] args) {
		
			// 절차지향방식으로 자동차(컬러, 엔진종류, 운전자이름, 운전자면허번호) (운전, 정지)
			// 자동차에 대한 변수
			String color = null;
			String type = null;
			String name = null;
		  int no = 0;	
		  boolean obstacleFlag = false; //장애물이 존재함.
		  
		  //자동차의 컬러와 엔진종류를 지정한다.
		  color = new String("하얀"); 
		  type = new String("디젤");
		  
		  //운전자의 이름과 면허번호를 지정한다.
		  name = new String("제우스");
		  no = 12345679;
		  
		  //운전자는 자동차를 운전한다.
		  drive(color, type, name, no);
		  
		  //장애물이 있는지 없는지 감지한다.
		  if (obstacleFlag == true) {
		  	System.out.printf("장애물이 존재합니다. \n");
		  	stop(color, type, name, no);			
			} else {
			//운전자는 자동차를 운전한다.
				System.out.printf("장애물이 존재합니다. \n");
				drive(color, type, name, no);
				

			}
		   		  
		}
		//자동차에 대한 함수
	//함수선언식(운전하는 함수)
		public static void drive(String color, String type, String name, int no) {
			//만약에 운전자의 이름이 없다면 종료한다,
			if (name == null || name.equals("") || no < 10000000 && no > 9999999) {
				System.out.printf("사용자 이름이 등록이 안됐습니다.");
				return;
				
			}
					//모든데이터가 잘 들어 왔다면
			System.out.printf("%8d번호를 가지고있는 %s님이 %s색 %s엔진을 운전합니다.\n", no, name, color, type);
		}
		
		//자동차에 대한 함수
	//함수선언식(운전하는 함수)
		public static void stop(String color, String type, String name, int no) {
			//만약에 운전자의 이름이 없다면 종료한다,
			if (name == null || name.equals("") || no < 10000000 && no > 9999999) {
				System.out.printf("사용자 이름이 등록이 안됐습니다.");
				return;
				
			}
			//모든데이터가 잘 들어 왔다면
			System.out.printf("%8d번호를 가지고있는 %s님이 %s색 %s엔진을 정지하였습니다.\n", no, name, color, type);
		}
	}