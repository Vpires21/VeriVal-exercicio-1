public class NearestSquare {

    public long nearestSq(long n) {
        long root = Math.round(Math.sqrt(n));
        return root * root;
    }

}