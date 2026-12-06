
class Solution {
    public ArrayList<Integer> mergeNsort(int[] arr1, int[] arr2) {
        ArrayList<Integer> res = new ArrayList<>();

        int tl = arr1.length + arr2.length;
        int[] barr = new int[tl];

        int count = 0;

        for(int i = 0; i < arr1.length; i++) {
            barr[i] = arr1[i];
            count++;
        }

        int j = count;

        for(int i = 0; i < arr2.length; i++) {
            barr[j] = arr2[i];
            j++;
        }

        int temp;

        for(int i = 0; i < tl; i++) {
            for(int k = 0; k < tl-i-1; k++) {
                if(barr[k+1] < barr[k]) {
                    temp = barr[k];
                    barr[k] = barr[k+1];
                    barr[k+1] = temp;
                }
            }
        }

        for(int i = 0; i < tl; i++) {
            if(i == 0 || barr[i-1] != barr[i]) {
                res.add(barr[i]);
            }
        }

        return res;
    }
}
