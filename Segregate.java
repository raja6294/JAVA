public class Segregate{
  public static void main(String[] args) {
    int[] arr = {0, 1, 0, 1, 1, 0, 0, 1};
  int numOfZeros =0;
  int numOfOnes =0;
  for(int i=0;i<arr.length;i++){ 
    if(arr[i]==0){
      numOfZeros++;
    }else{
      numOfOnes++;
    }
  }

  for(int i=0;i<numOfZeros;i++){  // Fill the beginning of the array with 0s
    arr[i]=0;
  }
  for(int i=numOfZeros;i<arr.length;i++){  // Fill the rest of the array with 1s when the number of 
  
  

    arr[i]=1;
  }

  // Print the segregated array
  for(int i=0;i<arr.length;i++){
    System.out.print(arr[i]+" ");
  }


  

}
}