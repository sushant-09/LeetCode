class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        PriorityQueue<Character> pq = new PriorityQueue<>((a,b)->Integer.compare(freq[b-'a'],freq[a-'a']));
        for(char ch='a'; ch<='z'; ch++){
            if(freq[ch-'a']>0){
                pq.offer(ch);
            }
        }
        StringBuilder res = new StringBuilder();
        char prev='#';
        while(!pq.isEmpty()){
            char curr = pq.poll();
            freq[curr-'a']--;
            res.append(curr);

            if(prev!='#' && freq[prev-'a']>0){
                pq.offer(prev);
            }

            prev=curr;
        }
        return res.length()==s.length()? res.toString():"";
    }
}