package b2667;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public class Main {
	public static int N;
	public static int[][] map;
	public static boolean[][] visited;
	public static int count;
	public static List<Integer> hList;
	public static int[][] dire = {{0,1},{1,0},{0,-1},{-1,0}};
	public static void main(String[] args) throws Exception{
		//0. 입력
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		N = Integer.parseInt(br.readLine().trim());
		map = new int[N][N];
		count = 1;
		hList = new ArrayList<>();
		for(int i=0;i<N;i++) {
			String line = br.readLine();
			for(int j=0;j<N;j++) {
				map[i][j] = line.charAt(j)-'0';
			}
		}
		//1. visitd 만듬
		visited = new boolean[N][N];
		
		//2. 숫자가 0이 아니고 visited false이면 bfs 진행 채우는건 count로
		//printMap();
		for(int i=0;i<N;i++) {
			for(int j=0;j<N;j++) {
				if(map[i][j]!=0 && visited[i][j] == false) {
					int houstAmount = bfs(i,j);
					//3. static List에 각자 집 저장
					hList.add(houstAmount);
					count++;
					//printMap();
				}
			}
		}
		
		//3. 오름차순 정렬
		// 각 단지의 집 수를 오름차순으로 정렬한다.
		Collections.sort(hList);
		
		StringBuilder sb = new StringBuilder();
		sb.append(hList.size());
		
		for(int i = 0;i<hList.size();i++) {
			sb.append("\n");
			sb.append(hList.get(i));
		}
		
		System.out.print(sb);
		
	}
	
	public static int bfs(int ci, int cj) {
		Queue<Integer> queue = new ArrayDeque<>();
		queue.add(ci*N+cj);
		visited[ci][cj] = true;
		map[ci][cj] = count;
		int amount = 1;
		
		while(!queue.isEmpty()) {
			int temp = queue.poll();
			int qi = temp/N;
			int qj = temp%N;
			
			for(int[] d:dire) {
				int ni = qi+d[0];
				int nj = qj+d[1];
				
				if(ni<0||nj<0||ni>=N||nj>=N) {
					continue;
				}
				
				if(map[ni][nj]==0) {
					continue;
				}
				
				if(visited[ni][nj]==true) {
					continue;
				}
				
				queue.add(ni*N+nj);
				visited[ni][nj] = true;
				map[ni][nj] = count;
				amount++;
			}
		}
		return amount;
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
