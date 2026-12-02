package b2206;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int N;
	static int M;
	static int[][] map;
	static int[][] dire = {{0,1},{1,0},{0,-1},{-1,0}};
	public static void main(String[] args) throws Exception{
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		//0. 입력
		//N M
		StringTokenizer st = new StringTokenizer(br.readLine().trim());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		//맵
		//0 감
		//1 못감
		map = new int[N][M];
		for(int i=0;i<N;i++) {
			String line = br.readLine().trim();
			for(int j=0;j<M;j++) {
				map[i][j] = line.charAt(j)-'0';
			}
		}
		
		//1. bfs(ci,cj,cb,ctime)
		//2. 출력
		// 최소시간
		// -1
		System.out.println(bfs(0,0,1,1));

	}
	public static int bfs(int bi, int bj, int bb, int btime) {
		// 남은 벽 파괴 횟수에 따라 방문 상태를 구분한다.
		boolean[][][] visited = new boolean[bb+1][N][M];
		Queue<int[]> queue = new ArrayDeque<>(); 
		queue.add(new int[] {bi,bj,bb,btime});
		visited[bb][bi][bj] = true;
		//printBoolean(visited);
		while(!queue.isEmpty()) {
			int[] temp = queue.poll();
			int ci = temp[0];
			int cj = temp[1];
			int cb = temp[2];
			int ct = temp[3];
			//종료조건
			if(ci==N-1 && cj==M-1) {
				return ct;
			}
			
			if(cb>0) {
				for(int[] d: dire) {
					int ni = ci+d[0];
					int nj = cj+d[1];
					
					if(ni<0||nj<0||ni>=N||nj>=M) {
						continue;
					}
					
					if(visited[cb-1][ni][nj]==true) {
						continue;
					}
					
					if(map[ni][nj] == 1) {
						queue.add(new int[] {ni,nj,cb-1,ct+1});
						visited[cb-1][ni][nj] = true;
						//printBoolean(visited);
					}
				}
			}
			
			for(int[] d: dire) {
				int ni = ci+d[0];
				int nj = cj+d[1];
				
				if(ni<0||nj<0||ni>=N||nj>=M) {
					continue;
				}
				
				if(visited[cb][ni][nj]==true) {
					continue;
				}
				
				if(map[ni][nj] == 1) {
					continue;
				}
				
				queue.add(new int[] {ni,nj,cb,ct+1});
				visited[cb][ni][nj] = true;
				//printBoolean(visited);
			}
		}

		return -1;
	}
	
//	public static void printBoolean(boolean[][] map) {
//		for (int i = 0; i < map.length; i++) {
//			for (int j = 0; j < map.length; j++) {
//				if(map[i][j]==true) {
//					System.out.print("o");
//				}else {
//					System.out.print("x");
//				}
//			}
//			System.out.println();
//		}
//		System.out.println();
//	}

}
