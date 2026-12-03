package b6593;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int L=-1;
	static int R=-1;
	static int C=-1;
	
	static int[][][] map;
	static boolean[][][] visited;
	static int[][] dire = {{0,0,1},{0,1,0},{0,0,-1},{0,-1,0},{1,0,0},{-1,0,0}};

	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		//L R C
		//k i j
		//S(2) E(3) .(0) #(1)
		//1. 입력
		//2. bfs
		//3. 출력
		//Escaped in 11 minute(s).
		//Trapped!
		
		while(true) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			L = Integer.parseInt(st.nextToken());
			R = Integer.parseInt(st.nextToken());
			C = Integer.parseInt(st.nextToken());
			
			if(L==0&&R==0&&C==0) {
				return;
			}
			
			map = new int[L][R][C];
			visited = new boolean[L][R][C];
			int sk=0;
			int si=0;
			int sj=0;
			
			int ek=0;
			int ei=0;
			int ej=0;
			
			//3차원 맵 숫자형태로 입력
			for (int k = 0; k < L; k++) {
				for (int i = 0; i < R; i++) {
					String line = br.readLine().trim();
					for (int j = 0; j < C; j++) {
						char temp = line.charAt(j);
						int num = -1;
						switch(temp) {
						case '.':
							num=0;
							break;
						case '#':
							num=1;
							break;
						case 'S':
							num=2;
							
							sk=k;
							si=i;
							sj=j;
							break;
						case 'E':
							num=3;
							
							ek=k;
							ei=i;
							ej=j;
							break;
						}
						map[k][i][j] = num;
					}
				}
				br.readLine();
			}
			
			// 각 칸을 한 번씩 방문하며 가장 빠른 탈출 경로를 찾는다.
			Queue<int[]> queue = new ArrayDeque<>();
			//k,i,j,time
			queue.add(new int[] {sk,si,sj,0});
			visited[sk][si][sj] = true;
			
			int minTime = Integer.MAX_VALUE;
			while(!queue.isEmpty()) {
				int[] temp = queue.poll();
				int ck = temp[0];
				int ci = temp[1];
				int cj = temp[2];
				int ct = temp[3];
				
				//종료조건
				if(ck==ek && ci==ei && cj==ej) {
					minTime = ct;
					break;
				}
				
				//순회탐색
				for(int[] d: dire) {
					int nk = ck+d[0];
					int ni = ci+d[1];
					int nj = cj+d[2];
					
					if(nk<0||ni<0||nj<0||nk>=L||ni>=R||nj>=C){
						continue;
					}
					
					if(visited[nk][ni][nj]==true){
						continue;
					}
					
					if(map[nk][ni][nj]==1) {
						continue;
					}
					
					queue.add(new int[] {nk,ni,nj,ct+1});
					visited[nk][ni][nj] = true;
				}
				
				
			}
			
			//못찾음
			if(minTime == Integer.MAX_VALUE) {
				System.out.println("Trapped!");
			}//찾음
			else {
				System.out.println("Escaped in "+minTime+" minute(s).");
			}

		}
	}

}
