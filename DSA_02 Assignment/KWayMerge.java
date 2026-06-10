import java.util.*;

class HeapNode {
    int value, chunkIndex, elementIndex;
    HeapNode(int v, int c, int e) {
        value = v; chunkIndex = c; elementIndex = e;
    }
}

public class KWayMerge {
    public static void main(String[] args) {
        int[][] chunks = {
            {5, 12, 18},
            {3, 14, 20},
            {7, 9, 25}
        };

        PriorityQueue<HeapNode> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a.value));

        // Insert first element of each chunk
        for (int i = 0; i < chunks.length; i++) {
            minHeap.add(new HeapNode(chunks[i][0], i, 0));
        }

        List<Integer> result = new ArrayList<>();

        while (!minHeap.isEmpty()) {
            HeapNode node = minHeap.poll();
            result.add(node.value);

            int nextIndex = node.elementIndex + 1;
            if (nextIndex < chunks[node.chunkIndex].length) {
                minHeap.add(new HeapNode(chunks[node.chunkIndex][nextIndex], node.chunkIndex, nextIndex));
            }
        }

        System.out.println("Sorted Output: " + result);
    }
}
