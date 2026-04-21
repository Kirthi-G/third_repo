class Main {
    public static void main(String[] args) {
       int arr[]={10,20,5,30};
       int big=arr[0];
        
        for(int i=0;i<arr.length;i++)
        {
            if(big<=arr[i])
            {
                big=arr[i];
            }
        }
        System.out.println(big);
    }
}
