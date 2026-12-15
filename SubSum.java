public class SubSum {
    public static void main(String[] args) {
        int[] arr={10,20,30};
        for (int i = 0; i <arr.length; i++) {
            int Sum=0;
            for (int j = i; j < arr.length; j++) {
                    Sum+=arr[j];
                    System.out.println("subarry ending at "+j+"=sum:"+Sum);
            }
                
            }
        }
    }
    
