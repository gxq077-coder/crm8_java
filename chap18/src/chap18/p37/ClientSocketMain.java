package chap18.p37;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientSocketMain {

	public static void main(String[] args) throws IOException {
		Socket socket = null;
		System.out.printf("<<클라이언트>>\n");
		try {
			// 1.클라이언트 소켓(전화기)을 만든다 : 단1명만(127.0.0.1 : 10000)서버소켓 통화할수 전화기
			socket = new Socket("192.168.0.87", 10000);
			System.out.printf("상대방서버와접속성공\n");
			System.out.printf("서버주소:%s, 포트번호:%d\n", socket.getInetAddress(), socket.getPort());

			// 2. 송수화기를 만든다.
			// 수화기생성
			BufferedReader dis = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));
			// 송화기,키보드입력객체생성
			// new Scanner(System.in:키보드) => new inputStreamReader(System.in,"UTF-8")

			PrintWriter dos = new PrintWriter(socket.getOutputStream(), true);
			BufferedReader keybordIn = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));

			// 3. 수신스레드 지정(서버에서 받은 메세지를 화면에 출력)
			Thread receiver = new Thread(new Runnable() {

				@Override
				public void run() {
					try {
						String message = dis.readLine();
						while (message != null) {
							System.out.printf("\n[서버상대방] %s", message);
							if ("exit".equalsIgnoreCase(message.trim())) {
								System.out.printf("상대방이 대화를 종료했습니다.");
								break;
							}
							message = dis.readLine();
						}
					} catch (IOException e) {
						System.out.println("서버로 부터 수신연결이 종료되었습니다.");
					}
				}
			}); 
			//데몬스레드, 스레드작동
			receiver.setDaemon(true);
			receiver.start();

			// 4. 송신스레드 지정(클라이언트가 화면에서 입력한 글을 서버로 전송) : 메인스레드.
			// 사용자가 키보드를 입력해서 엔터를 때릴때까지 기다리다가 입력하고 엔터를 때리면 상대방에게 전송
			// 사용자가 exit를 입력하면 무한루프를 끝낸다.
			String sendMessage = keybordIn.readLine();
			while (sendMessage != null) {
				dos.printf("%s\n",sendMessage);
				if ("exit".equalsIgnoreCase(sendMessage)) {
					System.out.printf("대화를 종료합니다.");
					break;
				}
				sendMessage = keybordIn.readLine();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
		}
		System.out.println("프로그램종료");
	}

}
