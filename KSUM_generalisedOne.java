class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target)
    {
        //generalised k sum using recursive approach.
        Arrays.sort(nums);
        int k = 4;
        List<List<Integer>> res = ksum_(nums,target,0,k);
        return res;
    }

    public static List<List<Integer>> twoSum(int[] arr, int left, int right, long target)
    {
        List<List<Integer>> res = new ArrayList<>();

        while(left < right)
        {
            long sum = (long) arr[left] + arr[right];
            if(sum==target)
            {
                List<Integer> sr = new ArrayList<>();
                sr.add(arr[left]);
                sr.add(arr[right]);
                res.add(sr);
                left++;
                right--;
                while(left < right && arr[left]==arr[left-1]) left++;
                while(left < right && arr[right]==arr[right+1]) right--;
            }
            else if(sum > target)
            {
                right--;
            }
            else
            {
                left++;
            }
        }
        return res;
    }

    public static List<List<Integer>> ksum_(int[] arr, long target, int si, int k)
    {
        List<List<Integer>> res = new ArrayList<>();

        if(k==2)
        {
            return twoSum(arr,si,arr.length-1,target);
        }

        for(int i=si;i<=arr.length-k;i++)
        {
            if(i!=si && arr[i]==arr[i-1])
            {
                continue;
            }
            int val = arr[i];
            long sm = target-val;
            List<List<Integer>> sres = ksum_(arr,sm,i+1,k-1);
            for(List<Integer> l:sres)
            {
                l.add(val);
                res.add(l);
            }
        }

        return res;
    }
}
