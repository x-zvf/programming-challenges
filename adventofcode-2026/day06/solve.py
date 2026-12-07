from collections import defaultdict

G = defaultdict(set)
for line in open("input.txt"):
    u, *vs = eval(line.replace("-", ","))
    for v in vs:
        G[u].add(v)
        G[v].add(u)


def find(node):
    todo, dist = {node}, defaultdict(lambda: step, {node: 0})
    for step in range(1, len(G)):
        todo = {v for u in todo for v in G[u] if dist[v] == step}
    return dist


dists = [find(u) for u in G if len(G[u]) == 2]
print(next(u for u in G if len({d[u] for d in dists}) == 1))

u, v = [d[2026] - d[1] for s in (1, -1) for d in dists if d[3] - d[1] == s * 5 + 9]

print((u + v) // 2 + 47, (u - v) // 2 + 30)
