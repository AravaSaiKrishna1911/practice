def main():
    import sys
    input = sys.stdin.read
    data = input().strip().split('\n')
    
    components = [c.strip() for c in data[0].split(',')]
    n = len(components)
    rules = {}
    
    for i in range(1, n):
        line = data[i]
        parent, right = line.split(' is ')
        qty, child = right.strip().split(' ')
        rules[parent.strip()] = (int(qty), child.strip())
    
    result = []
    def expand(comp, qty):
        result.append(f"{qty}{comp}")
        if comp in rules:
            q, child = rules[comp]
            expand(child, qty * q)
    
    start = components[-1]
    expand(start, 1)
    print(' equals '.join(result))

if __name__ == "__main__":
    main()