package b15686;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	static int N;
	static int M;
	static int[][] map;
	static List<Integer> cList;
	static List<Integer> nList;
	static int[] pick;
	static int minVal;
	public static void main(String[] args) throws Exception{
		//1. 2<=N<=50 1<=M<=13 입력
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		//필수 파라미터 입력
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		//맵 입력
		map = new int[N][N]; 
		//콤비를 위한 픽배열
		pick = new int[M];
		//최소 거리
		minVal = Integer.MAX_VALUE;
		//치킨집 좌표 리스트
		cList = new ArrayList<>();
		//일반 집 좌표 리스트
		nList = new ArrayList<>();
		
		//맵 입력
		for(int i=0;i<N;i++) {
			st = new StringTokenizer(br.readLine().trim());
			for(int j=0;j<N;j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
				//일반 집 입력
				if(map[i][j]==1) {
					nList.add(i*N+j);
				}//치킨집 입력
				else if(map[i][j]==2) {
					cList.add(i*N+j);
				}
			}
		}

		//2. 치킨집의 ?Cm 조합 구하기
		combi(0,0);
		

		//4. 출력: 최소거리 끝
		System.out.println(minVal);

	}
	
	public static void combi(int level, int start) {
		int C = cList.size();
		//종료조건
		if(level==M) {
			//3. 최소거리는 걍 M번 비교해서 최소거리로 하지 뭐
			// 선택한 치킨집을 기준으로 각 집의 최소 거리를 합산한다.
			int totalLen=0;
			for(int normal : nList) {
				//일반 집 하나씩
				int ni = normal/N;
				int nj = normal%N;
				//일반 집의 치킨 최소거리
				int minLen = Integer.MAX_VALUE;
				for(int p: pick) {
					//일반 집 하나당 제일 가까운 치킨집 찾기
					int ci = cList.get(p)/N;
					int cj = cList.get(p)%N;
					
					int pLen = Math.abs(ni-ci) + Math.abs(nj-cj);
					minLen = Math.min(pLen, minLen);
				}
				//찾은 최소 치킨거리 총합
				totalLen+=minLen;
			}
			//치킨거리가 작으면 갱신
			minVal = Math.min(minVal, totalLen);
			return;
		}
		//콤비 계속 진행
		for(int i=start; i<C; i++) {
			pick[level] = i;
			combi(level+1, i+1);
		}
	}

}
