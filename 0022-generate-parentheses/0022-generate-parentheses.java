class Solution {
    private void recur(int n, int open, int close, String s, List<String> res){
        if(open==n && close==n){
            res.add(s);
            return;
        }
        if(open<n){
            recur(n,open+1,close,s+"(",res);
        }
        if(close<open){
            recur(n,open,close+1,s+")",res);
        }
    }
    public List<String> generateParenthesis(int n) {
        String s="";
        List<String> res = new ArrayList<>();
        recur(n,0,0,s,res);
        return res;
    }
}