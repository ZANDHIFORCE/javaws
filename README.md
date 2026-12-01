# Java 문제 풀이

## 목차

- [백준 (BOJ)](#백준)
  - [Silver I](#silver-i)
  - [Gold V](#gold-v)
  - [Gold III](#gold-iii)
  - [Gold II](#gold-ii)
  - [난이도 미확인](#난이도-미확인)
- [SWEA](#swea)
  - [D4](#d4)
  - [D5](#d5)
  - [난이도 미확인](#난이도-미확인-1)
- [Codetree](#codetree)
  - [난이도 미확인](#난이도-미확인-2)
- [Teacher](#teacher)
- [기타 (Practice)](#기타)
- [sepTest](#septest)

## 백준

난이도는 solved.ac에서 확인한 항목부터 분류하며, 각 묶음은 문제번호순으로 정렬합니다.

### Silver I

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| [2667 단지번호붙이기](https://www.acmicpc.net/problem/2667) | BFS | [코드](BOJ/p2667/Solution.java) · [2026-11 풀이](BOJ/2026-11/b2667/Main.java) |

### Gold V

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| [2447 별 찍기 - 10](https://www.acmicpc.net/problem/2447) | 재귀 | [코드](BOJ/p2447/Solution.java) |

### Gold III

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| [1600 말이 되고픈 원숭이](https://www.acmicpc.net/problem/1600) | BFS, 3차원 방문 | [BFS](BOJ/p1600/bfsMain.java) · [DFS 연습](BOJ/p1600/Solution.java) · [2026-11 풀이](BOJ/2026-11/b1600/Main.java) |
| [2206 벽 부수고 이동하기](https://www.acmicpc.net/problem/2206) | BFS, 벽 파괴 상태 | [코드](BOJ/2026-11/b2206/Main.java) |

### Gold II

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| [3109 빵집](https://www.acmicpc.net/problem/3109) | DFS, 그리디 | [코드](BOJ/p3109/Solution.java) |

### 난이도 미확인

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| [2636 치즈](https://www.acmicpc.net/problem/2636) | BFS, 시뮬레이션 | [코드](BOJ/p2636/Solution.java) |
| [4485 녹색 옷 입은 애가 젤다지?](https://www.acmicpc.net/problem/4485) | 다익스트라 | [코드](BOJ/p4485/Main.java) |
| [5427 불](https://www.acmicpc.net/problem/5427) | BFS | [코드](BOJ/p5427/Main.java) |
| [6593 상범 빌딩](https://www.acmicpc.net/problem/6593) | BFS, 3차원 탐색 | [코드](BOJ/2026-11/b6593/Main.java) |
| [15686 치킨 배달](https://www.acmicpc.net/problem/15686) | 조합 | [코드](BOJ/p15686/Solution.java) · [2026-11 풀이](BOJ/2026-11/b15686/Main.java) |
| [17281 ⚾](https://www.acmicpc.net/problem/17281) | 순열, 시뮬레이션 | [코드](BOJ/p17281/Main.java) |
| [17471 게리맨더링](https://www.acmicpc.net/problem/17471) | 부분집합, BFS | [코드](BOJ/p17471/Solution.java) |
| [17490 일감호에 다리 놓기](https://www.acmicpc.net/problem/17490) | 분리 집합 | [코드](SWEA/p17490/Solution.java) · [입력 1](SWEA/p17490/test_input1.txt) · [입력 2](SWEA/p17490/test_input2.txt) |

> 17490번은 백준 문제이며, 기존 풀이 경로 `SWEA/p17490/`는 유지합니다.

난이도 출처: solved.ac의 [2667 Silver I](https://solved.ac/problems/level/10?page=2), [2447 Gold V](https://solved.ac/problems/level/11?page=2), [1600 Gold III](https://solved.ac/problems/level/13?page=1), [3109 Gold II](https://solved.ac/problems/level/14?page=3), [2206 Gold III](https://solved.ac/problems/level/13?direction=asc&page=2&sort=level).

## SWEA

난이도를 확인한 문제부터 분류하며, 각 묶음은 문제번호순으로 정렬합니다.

### D4

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| 5251 최소 이동 거리 | 다익스트라, 우선순위 큐 | [코드](SWEA/p5251/Solution.java) · [입력](SWEA/p5251/sample_input.txt) · [출력](SWEA/p5251/sample_output.txt) |
| [5643 키 순서](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWXQsLWKd5cDFAUo) | 플로이드 워셜, 도달 가능성 | [원본](SWEA/p5643/Solution.java) · [개선 풀이](SWEA/p5643/Solution2.java) · [입력](SWEA/p5643/sample_input.txt) · [출력](SWEA/p5643/sample_output.txt) |
| [7465 창용 마을 무리의 개수](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWngfZVa9XwDFAQU) | 분리 집합 | [코드](SWEA/p7465/Solution.java) |
| [8382 방향 전환](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWyNQrCahHcDFAVP) | BFS, 수학 | [BFS](SWEA/p8382/Solution.java) · [수학](SWEA/p8382/SolutionMath.java) |

### D5

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| [3421 수제 버거 장인](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWErcQmKy6kDFAXi) | 조합, 비트마스크 | [코드](SWEA/p3421/Solution.java) · [풀이 2](SWEA/p3421/Solution2.java) · [입력 1](SWEA/p3421/sample_input.txt) · [입력 2](SWEA/p3421/sample_input2.txt) · [출력](SWEA/p3421/sample_output.txt) |

### 난이도 미확인

| 문제 | 키워드 | 코드 |
| --- | --- | --- |
| [1767 프로세서 연결하기](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV4suNtaXFEDFAUf) | 백트래킹 | [코드](SWEA/p1767/Solution.java) |

난이도 출처: SW Expert Academy 공식 목록의 [5251 D4](https://swexpertacademy.com/main/code/problem/problemList.do?pageIndex=5&pageSize=30&problemLevel=4), [3421 D5](https://swexpertacademy.com/main/code/problem/problemList.do?orderBy=LASTEST_COMMENT&pageIndex=4&pageSize=30&problemTitle=&select-1=), [7465 D4](https://swexpertacademy.com/main/code/problem/problemList.do?pageIndex=4&pageSize=30&problemLevel=4), [5643 D4](https://swexpertacademy.com/main/code/problem/problemList.do?orderBy=RECOMMEND_COUNT&pageIndex=5&pageSize=30&problemTitle=&select-1=), [8382 D4](https://swexpertacademy.com/main/code/problem/problemList.do?pageIndex=3&pageSize=30&problemLevel=4).

## Codetree

### 난이도 미확인

*문제번호 미확인 · 코드 기준 임시 제목*

| 제목 | 키워드 | 코드 |
| --- | --- | --- |
| 직사각형 나선 | 격자 | [코드](Codetree/jung/Solution.java) |
| 정사각형 나선 | 격자 | [코드](Codetree/jung2/Solution.java) |
| 레이저와 거울 | 반사 | [코드](Codetree/lazerToMirror2/Solution.java) |
| 편안한 상태 | 인접 칸 | [코드](Codetree/relaxedOnTheGrid/Solution.java) |
| 원점 복귀 | 좌표 | [코드](Codetree/returning/Solution.java) |

## Teacher

[Notion 키워드 노트](https://app.notion.com/p/3eaf64bf8f5281d0a6ffcd55e31be4e9)

| 개념 | 코드 |
| --- | --- |
| 순열 | [visited](Teacher/perm/Solution.java) · [bitmask](Teacher/fPerm/Main.java) |
| 중복 조합 | [multiCombi](Teacher/multiCombi/Main.java) · [combi](Teacher/combi/Solution.java)¹ |
| 부분집합 | [visited](Teacher/subset/Solution.java) · [bitmask](Teacher/fSubset/Solution.java) |
| 다음 순열 | [표준](Teacher/nextPerm/StdMain.java) · [Last](Teacher/nextPerm/LastMain.java) · [연습](Teacher/nextPerm/SudoMain.java) |
| 벨만–포드 | [코드](Teacher/belman/Solution.java) · [입력](Teacher/belman/bellman-ford-input.txt) · [정답](Teacher/belman/bellman-ford-answer.txt) |

¹ `combi`: 이름과 달리 중복 조합 (`i` 재선택).

## 기타

[일타싸피 템플릿](Practice/JavaCode.java) · [코딩테스트 연습](Practice/codingTest/codingTest.java)

## sepTest

[시험 연습 코드와 입력 파일](sepTest/src/) · Eclipse 프로젝트 설정 포함.
