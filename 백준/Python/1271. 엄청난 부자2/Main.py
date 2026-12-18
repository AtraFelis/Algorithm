import sys

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline
n, m = map(int, input().split())
print(f"{n//m}\n{n%m}")