class Solution {
    public boolean isValid(String s) {
        int n=s.length();
        if(n%2==1) return false;
        Stack<Character>st=new Stack<>();
        for(int i=0; i<n; i++){
            if(s.charAt(i)=='[' || s.charAt(i)=='(' ||s.charAt(i)=='{') st.push(s.charAt(i));
            else{
                if(st.size()==0) return false;
                if(!isValid(st.peek(),s.charAt(i))) return false;
                st.pop();
            }
        }
        return st.size()==0;
    }
    public static boolean isValid(char top,char curr){
        if(top=='(' && curr==')') return true;
        if(top=='{' && curr=='}') return true;
        if(top=='[' && curr==']') return true;
        return false;
    }
}