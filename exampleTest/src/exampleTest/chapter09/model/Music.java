package exampleTest.chapter09.model;

import java.util.Objects;

public class Music implements Comparable<Music>{
		//멤변
	private String title; 
	private String singer; 
	private int rank;
	
		//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Music() {
		this(null,null);
	}

		public Music(String title, String singer) {
			super();
			this.title = title;
			this.singer = singer;
		}


		//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
		
		public String getTitle() {
			return title;
		}
		
		public void setTitle(String title) {
			this.title = title;
		}
		
		public String getSinger() {
			return singer;
		}
		
		public void setSinger(String singer) {
			this.singer = singer;
		}
						
		public int getRank() {
			return rank;
		}

		public void setRank(int rank) {
			this.rank = rank;
		}

		@Override
		public int hashCode() {
			return Objects.hash(singer, title);
		}
		
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Music other = (Music) obj;
			return Objects.equals(singer, other.singer) && Objects.equals(title, other.title);
		}
		
		@Override
		public String toString() {
			return "Music [title=" + title + ", singer=" + singer + ", rank=" + rank + "]";
		}

		@Override
		public int compareTo(Music m) {
			//1차정렬(음수,0,양수)
			int result = this.title.compareTo(m.title);
			if (result !=0) {
				return result;
			}
			//2차정렬(음수,0,양수)
			return this.singer.compareTo(m.singer);
		}
		
		
		
		//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
		//이너인터페이스(정적 이너인터페이스)
}
