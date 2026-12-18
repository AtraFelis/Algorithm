import sys

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline
n = int(input())
nameDict = {}
for _ in range(n):
    name = input()[0]
    nameDict[name] = nameDict.get(name, 0) + 1

ans = []
for name, cnt in nameDict.items():
    ans.append(name if cnt >= 5 else "")

ans.sort()
out = "".join(map(str, ans)) + ""
sys.stdout.write(out if out != "" else "PREDAJA")