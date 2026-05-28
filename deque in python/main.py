from collections import deque
a=input()

c=deque(a)
c.sort()
print(c)
c.reverse()
print("".join(c))

c.rotate(3)
print("".join(c))
