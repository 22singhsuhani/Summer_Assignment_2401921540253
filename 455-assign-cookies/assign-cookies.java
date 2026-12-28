class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);       //sort both arrays
        Arrays.sort(s);
        int satisfiedchildren=0,childidx=0;
        for(int cookieidx=0;  childidx<g.length && cookieidx<s.length;cookieidx++){
            if(s[cookieidx]>=g[childidx]){    //satisfactn >= greedofchild
                satisfiedchildren++;
                childidx++;
        }

    

        }
        return satisfiedchildren;
    }
}                          