class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        return solve(s1, s2, 0, 0, 0, new HashSet<>());
    }

    private boolean solve(String s1, String s2, int i, int j, int diff, Set<String> visited){
        if(i == s1.length() && j == s2.length()){
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if(visited.contains(key)){
            return false;
        }

        visited.add(key);
        if(i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for(int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++){
                num = num * 10 + (s1.charAt(k) - '0');
                if(solve(s1, s2, k + 1, j, diff + num, visited)) {
                    return true;
                }
            }
        }

        if(j < s2.length() && Character.isDigit(s2.charAt(j))){
            int num = 0;

            for(int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++){
                num = num * 10 + (s2.charAt(k) - '0');
                if(solve(s1, s2, i, k + 1, diff - num, visited)){
                    return true;
                }
            }
        }

        if(diff > 0 && j < s2.length() && !Character.isDigit(s2.charAt(j))){
            if(solve(s1, s2, i, j + 1, diff - 1, visited)){
                return true;
            }
        }

        if(diff < 0 && i < s1.length() && !Character.isDigit(s1.charAt(i))){
            if(solve(s1, s2, i + 1, j, diff + 1, visited)){
                return true;
            }
        }

        if(diff == 0 &&
            i < s1.length() && j < s2.length() &&
            !Character.isDigit(s1.charAt(i)) &&
            !Character.isDigit(s2.charAt(j))){

            if(s1.charAt(i) == s2.charAt(j)){
                if(solve(s1, s2, i + 1, j + 1, 0, visited)){
                    return true;
                }
            }
        }
        
        return false;
    }
}