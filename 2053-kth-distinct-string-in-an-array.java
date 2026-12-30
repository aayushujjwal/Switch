class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hm = new HashMap<>();
        for(String ch: arr){
            hm.put(ch, hm.getOrDefault(ch,0)+1);
        }
        for(String ch : arr){
            if(hm.get(ch) == 1){
                k--;
            }
                if(k==0){
                    return ch;
                } 
        }
        return "";
    }
}