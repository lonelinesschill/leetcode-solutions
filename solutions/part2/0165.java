class Solution {
    public int compareVersion(String version1, String version2) {
        String[] a = version1.split("\\.");
        String[] b = version2.split("\\.");
        int n = Math.max(a.length, b.length);

        for (int i = 0; i < n; i++) {
            int v1 = i < a.length ? Integer.parseInt(a[i]) : 0;
            int v2 = i < b.length ? Integer.parseInt(b[i]) : 0;
            if (v1 != v2) {
                return Integer.compare(v1, v2);
            }
        }
        return 0;
    }
}
