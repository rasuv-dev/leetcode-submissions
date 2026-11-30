class Solution {
    public List<List<Integer>> generate(int numRows) {
        int n = numRows;
        //pascelTrangle
        List<List<Integer>> trangle = new ArrayList<>();

        List<Integer> row1 = new ArrayList<>();
        row1.add(1);

        trangle.add(row1);

        if (n == 1) {
            return trangle;
        }
        List<Integer> row2 = new ArrayList<>();
        row2.add(1);
        row2.add(1);
        trangle.add(row2);

        if (n == 2) {
            return trangle;
        }

        for (int r = 2; r < n; r++) {
            List<Integer> row = new ArrayList<>(1);

            row.add(1);

            for (int i = 1; i < r; i++) {
                int aboveFirst = trangle.get(r - 1).get(i - 1);
                int aboveSecound = trangle.get(r - 1).get(i);
                int sum = aboveFirst + aboveSecound;
                row.add(sum);
            }

            row.add(1);
            trangle.add(row);

        }
        return trangle;
    }
}