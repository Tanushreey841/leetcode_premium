class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        int[] requiredCount = new int[128];

        for (char ch : t.toCharArray()) {
            requiredCount[ch]++;
        }

        int required = 0;

        for (int count : requiredCount) {
            if (count > 0) {
                required++;
            }
        }

        int[] windowCount = new int[128];

        int formed = 0;

        int left = 0;

        int minimumLength = Integer.MAX_VALUE;
        int minimumStart = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            windowCount[current]++;

            if (requiredCount[current] > 0 &&
                windowCount[current] == requiredCount[current]) {

                formed++;
            }

            while (formed == required) {

                int currentLength = right - left + 1;

                if (currentLength < minimumLength) {
                    minimumLength = currentLength;
                    minimumStart = left;
                }

                char leftCharacter = s.charAt(left);

                windowCount[leftCharacter]--;

                if (requiredCount[leftCharacter] > 0 &&
                    windowCount[leftCharacter] < requiredCount[leftCharacter]) {

                    formed--;
                }

                left++;
            }
        }

        if (minimumLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(
            minimumStart,
            minimumStart + minimumLength
        );
    }
}