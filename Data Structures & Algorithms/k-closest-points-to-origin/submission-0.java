class Solution {
    public int[][] kClosest(int[][] points, int k) {

        //distance = (sqrt((x1 - x2)^2 + (y1 - y2)^2))
        //assume we wont have duplicate distances unless k large enough
        //input: points: a 2d array containing x,y points
        //input: k: how many closest points we want

        //max heap

        //dont optimize storage for now, jus solve it
        PriorityQueue<Integer> distances = new PriorityQueue<>();
        HashMap<Integer, ArrayList<ArrayList<Integer>>> pointsMap= new HashMap<>();
        for(int[] i: points){
            int x= i[0];
            int y = i[1];
            int distance = x * x + y * y;

            
            if(pointsMap.containsKey(distance)){
                ArrayList<ArrayList<Integer>> prev =  pointsMap.get(distance);
                ArrayList<Integer> point = new ArrayList<>();
                for(int a: i ){
                    point.add(a);
                }
                prev.add(point);
                pointsMap.put(distance, prev);
            }else{
                ArrayList<ArrayList<Integer>> single = new ArrayList<ArrayList<Integer>>();
                ArrayList<Integer> point = new ArrayList<>();
                for(int a: i ){
                    point.add(a);
                }
                single.add(point);
                pointsMap.put(distance, single);
                distances.offer(distance);

            }

        }
        
        //now actually construct the matrix
        int[][] ans = new int[k][2];
        int added = 0;
        
        while (added < k) {
        int distance = distances.poll();
        ArrayList<ArrayList<Integer>> sameDistance = pointsMap.get(distance);

        for (ArrayList<Integer> point : sameDistance) {
            if (added == k) {
                break;
            }

            ans[added][0] = point.get(0);
            ans[added][1] = point.get(1);
            added++;
        }
    }

    return ans;


        //priorityqueue to keep track of shortest distances
        // points:   [0,2]  [0,4] [0,6] [0,7]
        // distanes: 1,      3,     5,    6

        //hashamp to map these distances to the points, 
        // check if smaller k smaller distances exist. if so, don't add to me
        // 1.3: [[0,2], [2,0]]
        // 8 : [[0,16]]

        //return: smallest value in priority queue's  



        

        //output: 2d array containing the k most closest points 
    }
}
