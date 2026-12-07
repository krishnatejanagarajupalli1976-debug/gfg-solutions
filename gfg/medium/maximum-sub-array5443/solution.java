
class Solution {
    public ArrayList<Integer> findSubarray(int arr[]) {
        ArrayList<Integer> res = new ArrayList<>();

        long sum = 0;
        long maxsum = -1;

        int tempstart = 0;
        int start = 0;
        int end = -1;
        int maxlen = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] >= 0) {
                sum += arr[i];
            }
            else {
                int currentlength = i - tempstart;

                if(sum > maxsum || 
                   (sum == maxsum && currentlength > maxlen)) {
                    maxsum = sum;
                    maxlen = currentlength;
                    start = tempstart;
                    end = i - 1;
                }

                sum = 0;
                tempstart = i + 1;
            }
        }

        int currentlength = arr.length - tempstart;

        if(sum > maxsum || 
           (sum == maxsum && currentlength > maxlen)) {
            maxsum = sum;
            maxlen = currentlength;
            start = tempstart;
            end = arr.length - 1;
        }

        if(maxlen == 0) {
            res.add(-1);
            return res;
        }

        for(int i = start; i <= end; i++) {
            res.add(arr[i]);
        }

        return res;
    }
}
