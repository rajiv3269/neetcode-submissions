class Solution {
    public List<String> mostVisitedPattern(String[] username, int[] timestamp, String[] website) {
        // we need to get it step by step
        // its in question that the pattern is of length 3
        // timestampms and access website may be juggled
        // can be [3,1,2]  [cart,home,job] timestamp array is not sorted but access pattern is
        // sorted

        // Step1: Map  sorted timestamp and user to access

        Map<Integer, String[]> treeMap = new TreeMap<>();
        for (int i = 0; i < timestamp.length; i++) {
            treeMap.put(timestamp[i], new String[] {username[i], website[i]});
        }
        // Step2: Iterate through the map and map user to website visit
        Map<String, List<String>> userMap = new HashMap<>();
        for (String[] entry : treeMap.values()) {
            userMap.computeIfAbsent(entry[0], k -> new ArrayList<String>()).add(entry[1]);
        }
        // Step3: create the string of each visited pattern from the list and use TreeMap since we
        // need to sort it by lexicographically if patterns get same rank
        TreeMap<String, Integer> countMap = new TreeMap<>();
        for (List<String> websiteList : userMap.values()) {
            Set<String> set = new HashSet<>();
            for (int i = 0; i < websiteList.size(); i++) {
                for (int j = i + 1; j < websiteList.size(); j++) {
                    for (int k = j + 1; k < websiteList.size(); k++) {
                        set.add(websiteList.get(i) + " " + websiteList.get(j) + " "
                            + websiteList.get(k));
                    }
                }
            }
            for (String pattern : set) {
                countMap.put(pattern, countMap.getOrDefault(pattern, 0) + 1);
            }
        }

        int res = 0;
        String bestPattern = "";
        for (String patternKey : countMap.keySet()) {
            int count = countMap.get(patternKey);
            if (count > res) {
                res = count;
                bestPattern = patternKey;
            }
        }
        return Arrays.asList(bestPattern.split(" "));
    }
}

/*


Input
username=["bob","bob","bob","alice","alice","alice","alice","charlie","charlie","charlie"]
timestamp=[1,2,3,4,5,6,7,8,9,10]
website=["home","about","career","home","cart","maps","home","home","about","career"]



**/