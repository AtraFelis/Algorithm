import sys

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline

n = int(input())
place = list(map(int, input().split()))
prefix = [0] * n
prefix[0] = place[0]

for i in range(1, n):
    prefix[i] = prefix[i - 1] + place[i]
# print(prefix)

ans = 0
for i in range(1, n - 1):
    # 벌1[0] | 벌집[i] | 벌2[n-1]
    case1 = prefix[i] - place[0] + prefix[n - 2] - prefix[i - 1]
    # 벌1[0] | 벌2[i] | 벌집[n-1]
    case2 = (prefix[-1] - place[0] - place[i]) + (prefix[-1] - prefix[i])
    # 벌집[0] | 벌1[i] | 벌2[n-1]
    case3 = prefix[i - 1] + prefix[n - 2] - place[i]

    ans = max(ans, case1, case2, case3)

print(ans)