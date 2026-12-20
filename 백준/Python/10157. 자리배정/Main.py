import sys
input = sys.stdin.readline

def solution(c, r, k):
    # 위 -> 오른 -> 아래 -> 왼
    dx = [0, 1, 0, -1]
    dy = [1, 0, -1, 0]

    visited = [[False] * (r + 1) for _ in range(c + 1)]
    x, y = 1, 1
    d = 0
    for i in range(1, k):
        visited[x][y] = True
        nx = x + dx[d]
        ny = y + dy[d]

        if not (1 <= nx <= c and 1 <= ny <= r) or visited[nx][ny]:
            d = (d + 1) % 4
            nx = x + dx[d]
            ny = y + dy[d]

        x, y = nx, ny
    return x, y

def main():
    c, r = map(int, input().split())
    k = int(input())

    if k > c * r:
        print(0)
    else:
        print(" ".join(map(str, solution(c, r, k))))

main()