import sys
input = sys.stdin.readline

def solution():
    x1, y1, p1, q1, x2, y2, p2, q2 = map(int, input().split())

    sum_row = (p1 - x1) + (p2 - x2)
    sum_col = (q1 - y1) + (q2 - y2)

    row = max(p1, p2) - min(x1, x2)
    col = max(q1, q2) - min(y1, y2)

    if row > sum_row or col > sum_col:
        print("d")
    elif row == sum_row and col == sum_col:
        print("c")
    elif (row == sum_row and col < sum_col) or (row < sum_row and col == sum_col):
        print("b")
    else:
        print("a")

for _ in range(4):
    solution()