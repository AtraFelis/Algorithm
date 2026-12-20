import sys
input = sys.stdin.readline

n = int(input())
arr = list(map(int, input().split()))
b, c = map(int, input().split())

ans = n # 각 시험장에 들어간 총감독관 수
arr = [x - b for x in arr]

for i in range(n):
    if arr[i] <= 0:
        continue
    ans += (arr[i] // c) + (1 if arr[i] % c != 0 else 0)

print(ans)