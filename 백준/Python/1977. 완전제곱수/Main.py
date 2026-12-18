import sys
import math

# 빠른 입력 (줄 끝 개행 포함)
input = sys.stdin.readline

m = int(input())
n = int(input())

nums = []
start = math.ceil(math.sqrt(m))
end = math.isqrt(n)

for i in range(start, end + 1):
    nums.append(i ** 2)

# if len(nums) == 0:
#     print(-1)
# else :
#     print(sum(nums))
#     print(nums[0])

sys.stdout.write("-1" if not nums else f"{sum(nums)}\n{nums[0]}")