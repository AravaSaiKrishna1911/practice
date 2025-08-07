from collections import defaultdict

n = int(input())
song_count = defaultdict(int)

for _ in range(n):
    parts = input().split()
    song = parts[1]
    count = int(parts[2])
    song_count[song] += count

# Sort by count descending, then lexicographically by song name
sorted_songs = sorted(song_count.items(), key=lambda x: (-x[1], x[0]))

for song, count in sorted_songs:
    print(f"{song} {count}") 