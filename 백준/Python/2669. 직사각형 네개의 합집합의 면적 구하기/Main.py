import sys
input = sys.stdin.readline

plane = [[False] * 101 for _ in range(101)]

for _ in range(4):
    x1, y1, x2, y2 = map(int, input().split())
    for i in range(x1, x2):
        for j in range(y1, y2):
            plane[i][j] = True

area = 0
for i in range(1, 101):
    for j in range(1, 101):
        area += 1 if plane[i][j] else 0

print(area)