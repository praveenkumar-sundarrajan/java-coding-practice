a=input().split()
max=0
s=""
for i in a:
    d=len(i)
    if d > max:
        max=d 
        s=i
print(s)