import sys

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline

out = []
while True:
    a, b = map(int, input().split())
    if a == 0 and b == 0:
        break
    out.append("Yes" if a > b else "No")

sys.stdout.write("\n".join(out))