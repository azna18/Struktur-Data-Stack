def precedence(c):
    if c in "+-":
        return 1
    elif c in "*/":
        return 2
    else:
        return -1

def infix_to_postfix(exp):
    stack = []
    result = ""

    for c in exp:
        if c.isdigit():
            result += c
        elif c == "(":
            stack.append(c)
            print("Push", c)
        elif c == ")":
            while stack and stack[-1] != "(":
                print("Pop", stack[-1])
                result += stack.pop()
            stack.pop()

        else:
            while stack and precedence(c) <= precedence(stack[-1]):
                print("Pop", stack[-1])
                result += stack.pop()
              
            stack.append(c)
            print("Push", c)

    while stack:
        print("Pop", stack[-1])
        result += stack.pop()
    return result


def evaluate_postfix(exp):
    stack = []

    for c in exp:
        if c.isdigit():
            stack.append(int(c))

        else:
            b = stack.pop()
            a = stack.pop()

            if c == "+":
                stack.append(a + b)
            elif c == "-":
                stack.append(a - b)
            elif c == "*":
                stack.append(a * b)
            elif c == "/":
                stack.append(a / b)
    return stack.pop()

infix = input("Input Infix: ")
postfix = infix_to_postfix(infix)

print("Postfix:", postfix)
result = evaluate_postfix(postfix)

print("Hasil:", result)
