from collections import deque, defaultdict

def has_cycle_of_length_k_or_more(graph, n, k):
    def dfs(u, parent, depth, visited, start):
        visited[u] = True
        for v in graph[u]:
            if not visited[v]:
                if dfs(v, u, depth + 1, visited, start):
                    return True
            elif v != parent and depth + 1 >= k and v == start:
                return True
        return False

    for i in range(n):
        visited = [False] * n
        if dfs(i, -1, 0, visited, i):
            return True
    return False

def is_part_of_cycle(graph, n, node, k):
    def dfs(u, parent, depth, visited, start):
        visited[u] = True
        for v in graph[u]:
            if not visited[v]:
                if dfs(v, u, depth + 1, visited, start):
                    return True
            elif v != parent and depth + 1 >= k and v == start:
                return True
        return False

    visited = [False] * n
    return dfs(node, -1, 0, visited, node)

def bfs_dist(graph, start, n):
    dist = [float('inf')] * n
    q = deque()
    q.append(start)
    dist[start] = 0
    while q:
        u = q.popleft()
        for v in graph[u]:
            if dist[v] == float('inf'):
                dist[v] = dist[u] + 1
                q.append(v)
    return dist

def main():
    N, T, P, M = map(int, input().split())
    graph = defaultdict(list)
    for _ in range(M):
        X, Y = map(int, input().split())
        graph[X].append(Y)
        graph[Y].append(X)

    # 1. If thief is part of a cycle of length >= 4, police can't catch
    if is_part_of_cycle(graph, N, T, 4):
        print("NO")
        return

    # 2. If police can't reach thief
    thief_dist = bfs_dist(graph, T, N)
    police_dist = bfs_dist(graph, P, N)
    if police_dist[T] == float('inf'):
        print("NO")
        return

    # 3. If there is a cycle of length >= 4 and thief can reach it before police
    # For each node, check if it's part of a cycle of length >= 4 and thief can reach it before police
    for node in range(N):
        if is_part_of_cycle(graph, N, node, 4):
            if thief_dist[node] < police_dist[node]:
                print("NO")
                return

    print("YES")

if __name__ == "__main__":
    main() 