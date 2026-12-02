class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        ArrayList<Integer>[] graph = new ArrayList[n];

        for(int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(List<Integer> edge : pairs) {
            int u = edge.get(0);
            int v = edge.get(1);

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];

        StringBuilder str = new StringBuilder(s);

        // Find connected components
        for(int i = 0; i < n; i++) {

            if(visited[i]) continue;

            ArrayList<Integer> indices = new ArrayList<>();
            ArrayList<Character> chars = new ArrayList<>();

            ArrayDeque<Integer> q = new ArrayDeque<>();

            q.add(i);
            visited[i] = true;

            while(!q.isEmpty()) {

                int curr = q.remove();

                indices.add(curr);
                chars.add(s.charAt(curr));

                for(int neigh : graph[curr]) {

                    if(!visited[neigh]) {
                        visited[neigh] = true;
                        q.add(neigh);
                    }
                }
            }

            // Sort indices and characters
            Collections.sort(indices);
            Collections.sort(chars);

            // Place smallest characters at smallest indices
            for(int j = 0; j < indices.size(); j++) {
                str.setCharAt(indices.get(j), chars.get(j));
            }
        }

        return str.toString();
    }
}
