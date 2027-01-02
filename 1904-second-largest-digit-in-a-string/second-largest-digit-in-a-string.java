import java.util.ArrayList;
class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0; i<s.length() ; i++){
            if(s.charAt(i) >= 48 && s.charAt(i) <=57){
                arr.add(Character.getNumericValue(s.charAt(i)));
            }
        }
        int largest = -1;
        int smallest = -1;
        for(int i  = 0; i<arr.size(); i++){
            if(arr.get(i) > largest){
                smallest = largest;
                largest = arr.get(i);
            }
            else if(arr.get(i) < largest && arr.get(i)>smallest){
                smallest = arr.get(i);
            }
        }
       return smallest;
    }
}