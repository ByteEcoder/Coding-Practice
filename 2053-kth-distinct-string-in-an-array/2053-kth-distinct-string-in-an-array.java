class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        HashMap<String, Integer> map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<n;i++)
        {
            if(map.containsKey(arr[i])&& map.get(arr[i])>1)
            {
                map.remove(arr[i]);
            }
        }
        if(map.size()<k || k==0)
        return "";
        int count=0;
        for(int i=0;i<n;i++)
        {
            if(map.containsKey(arr[i]))
            {
                count++;
                if(count==k)
                    return arr[i];
            }
            
        }
        return "";
    }
}