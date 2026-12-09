class Solution {
    public boolean isAnagram(String s, String t) {
        int l1 = s.length();
        int l2 = t.length();
        if (l1 != l2) {
            return false;
        }
        
        char[] str1 = new char[l1];
        char[] str2 = new char[l2];
        for (int i = 0; i < l1; i++) {
            str1[i] = s.charAt(i);
        }
        for (int j = 0; j < l2; j++) {
            str2[j] = t.charAt(j);
        }
        
        manualSort(str1);
        manualSort(str2);
        
        int k = 0;
        while (k < l1) {
            if (str1[k] == str2[k]) {
                k++;
            } else {
                return false;
            }
        }
        return true;
    }

    public void manualSort(char[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    private void mergeSort(char[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private void merge(char[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        char[] leftArr = new char[n1];
        char[] rightArr = new char[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }
}
