class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: Assign unique group IDs to items without a group (-1)
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        
        // Step 2: Build the graphs and calculate in-degrees
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        List<List<Integer>> groupGraph = new ArrayList<>(m);
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        for (int i = 0; i < m; i++) groupGraph.add(new ArrayList<>());
        
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];
        
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                // Add edge for item dependency: prev -> i
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;
                
                // Add edge for group dependency if they are in different groups
                int prevGroup = group[prev];
                int currGroup = group[i];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }
        
        // Step 3: Perform topological sort on both items and groups
        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);
        
        // If a cycle exists in either graph, return an empty array
        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }
        
        // Step 4: Group the sorted items by their respective groups
        // We use a list of lists where the index represents the group ID
        List<List<Integer>> orderedGroups = new ArrayList<>(m);
        for (int i = 0; i < m; i++) orderedGroups.add(new ArrayList<>());
        for (int item : itemOrder) {
            orderedGroups.get(group[item]).add(item);
        }
        
        // Step 5: Flatten the result using the sorted group order
        int[] result = new int[n];
        int index = 0;
        for (int g : groupOrder) {
            for (int item : orderedGroups.get(g)) {
                result[index++] = item;
            }
        }        
        return result;
    }
    
    // Helper function to perform topological sort (Kahn's Algorithm)
    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();
        
        // Start with nodes that have 0 in-degree
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        // Process the queue
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            
            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }       
        return order;
    }
}