import sys

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline

out = "\n".join(map(str, range(int(input()), 0, -1))) + "\n"
sys.stdout.write(out)