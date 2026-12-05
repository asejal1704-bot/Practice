def RtI(s):
    Roman = {'I':1,'V':5,'X':10,'L':50,'C':100,'D':500,'M':1000}
    Integer = 0

    for i in range(len(s)):
        if i < (len(s)-1) and Roman[s[i]] < Roman[s[i+1]]:
            Integer -= Roman[s[i]]
        else:
            Integer += Roman[s[i]]

    return Integer

print(RtI(input('Enter the roman number:')))