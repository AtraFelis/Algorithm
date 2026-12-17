n, m = map(int, input().split())
box = [i+1 for i in range(n)]

for i in range(m):
    a, b = map(int, input().split())
    box[a-1:b] = reversed(box[a-1:b])

print(*box)