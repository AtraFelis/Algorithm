import sys

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline

n = int(input())
place = list(map(int, input().split()))
leftPrefix = [0] * n
rightPrefix = [0] * n

leftPrefix[0] = place[0]
rightPrefix[-1] = place[-1]

for i in range(1, n):
    leftPrefix[i] = leftPrefix[i - 1] + place[i]
    rightPrefix[n - 1 - i] = rightPrefix[n - i] + place[n - 1 - i]

ans = 0
for i in range(1, n - 1):
    # 벌1[0] | 벌집[i] | 벌2[n-1]
    case1 = leftPrefix[i] - place[0] + rightPrefix[i] - place[-1]
    # 벌1[0] | 벌2[i] | 벌집[n-1]
    case2 = leftPrefix[-1] - place[0] - place[i] + leftPrefix[-1] - leftPrefix[i]
    # 벌집[0] | 벌1[i] | 벌2[n-1]
    case3 = rightPrefix[0] - rightPrefix[i] + rightPrefix[0] - place[n-1] - place[i]

    ans = max(ans, case1, case2, case3)

print(ans)