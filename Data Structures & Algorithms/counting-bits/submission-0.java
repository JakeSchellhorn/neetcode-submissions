class Solution {
    public int[] countBits(int n) {
        List<Integer> list = new ArrayList();
        for (int i = 0; i <= n; i++) {
            if (i == 0) {
                list.add(0);
                continue;
            }
            int num = i;
            int count = 0;
            while(num > 0) {
                if (num != 1) {
                    if (num % 2 == 1) {
                        count ++;
                    }
                    num = num / 2;
                } else {
                    count ++;
                    break;
                }
            }
            list.add(count);
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
