import sys
import math

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline

n = int(input())

# print(math.factorial(n))

ans = 1
for i in range(1, n + 1) :
    ans *= i
print(ans)
    