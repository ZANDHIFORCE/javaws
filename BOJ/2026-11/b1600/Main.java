package b1600;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	public static int K;
	public static int W;
	public static int H;
	public static int minTime;
	public static int[][] map;
	public static int[][] mDire = {{0,1},{1,0},{0,-1},{-1,0}};
	public static int[][] hDire = {{1,2},{2,1},{2,-1},{1,-2},{-1,-2},{-2,-1},{-2,1},{-1,2}};
	
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		//K
		K = Integer.parseInt(br.readLine().trim());
		//W H
		StringTokenizer st = new StringTokenizer(br.readLine().trim());
		W = Integer.parseInt(st.nextToken());
		H = Integer.parseInt(st.nextToken());
		//MAP
		map = new int[H][W];
		//최소시간
		minTime = Integer.MAX_VALUE;
		
		// 0. 맵 입력
		for(int i=0;i<H;i++) {
			st = new StringTokenizer(br.readLine().trim());
			for(int j=0;j<W;j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		

		//초기값
		int si = 0;
		int sj = 0;
		
		
		bfs(si,sj,K);

		
		
		if(minTime==Integer.MAX_VALUE) {
			minTime=-1;
		}
		System.out.println(minTime);

		
	}
	
	public static void bfs(int bi, int bj, int bk) {
		// 남은 말 이동 횟수별로 방문 여부를 따로 기록한다.
		boolean[][][] kVisited = new boolean[bk+1][H][W];
		
		Queue<int[]> queue = new ArrayDeque<>();
		queue.add(new int[] {bi,bj,bk,0});
		kVisited[bk][bi][bj] = true;
		
		while(!queue.isEmpty()) {
			int[] temp = queue.poll();
			int ci = temp[0];
			int cj = temp[1];
			int k = temp[2];
			int t = temp[3];
			
			//종료조건
			if(ci==H-1 && cj==W-1) {
				minTime = Math.min(minTime, t);
				return;
			}
			
			//말 이동
			if(k>0) {
				for(int[] hD : hDire) {
					int ni = ci+hD[0];
					int nj = cj+hD[1];
					
					if(ni<0 || nj<0 || ni>=H || nj >=W) {
						continue;
					}
					if(map[ni][nj]==1) {
						continue;
					}
					if(kVisited[k-1][ni][nj]==true) {
						continue;
					}
					
					queue.add( new int[]{ni,nj,k-1,t+1} );
					kVisited[k-1][ni][nj]=true;
				}
			}
			
			for(int[] mD: mDire) {
				int ni = ci+mD[0];
				int nj = cj+mD[1];
				
				if(ni<0 || nj<0 || ni>=H || nj >=W) {
					continue;
				}
				if(map[ni][nj]==1) {
					continue;
				}
				if(kVisited[k][ni][nj]==true) {
					continue;
				}
				
				queue.add( new int[]{ni,nj,k,t+1} );
				kVisited[k][ni][nj]=true;
			}
		}
	}
	
	public static void printMap() {
		for (int i = 0; i < map.length; i++) {
			for (int j = 0; j < map[i].length; j++) {
				System.out.print(map[i][j]);
			}
			System.out.println();
		}
		System.out.println();
	}
	
}
