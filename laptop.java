
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeSet;

    public class laptop {  
    public static void main(String[] args) throws InterruptedException  {
    
Collection<Integer> nums = new TreeSet<Integer>(); //Hashset
nums.add(6);
nums.add(11);
nums.add(12);
nums.add(12);
nums.add(19);
nums.add(23);

Iterator<Integer> values = nums.iterator(); // we can use iterator instead of loop to print values
while(values.hasNext())
System.out.println(values.next()); //only it print one value...to print all values we use while(values.hashset)
 //for (int n : nums)
  //  System.out.println(n);
     
// }
}
    }