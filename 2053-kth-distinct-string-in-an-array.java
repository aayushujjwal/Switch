class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hm = new HashMap<>();
        for(String ch: arr){
            hm.put(ch, hm.getOrDefault(ch,0)+1);
        }
        int i=1;
        StringBuilder ans = new StringBuilder("");
        for(String ch : arr){
            if(hm.get(ch) == 1 && i<=k){
                if(i==k){
                    ans.setLength(0);
                    ans.append(ch);
                }
                i++;
            }
        }
        return ans.toString();
    }
}