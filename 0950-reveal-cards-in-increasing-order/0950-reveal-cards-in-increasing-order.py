class Solution:
    def deckRevealedIncreasing(self, deck: list[int]) -> list[int]:
        deck.sort()
        
        q = deque(range(len(deck)))
        result = [0] * len(deck)

        for card in deck:
            idx = q.popleft()
            result[idx] = card

            if q:
                q.append(q.popleft())

        return result