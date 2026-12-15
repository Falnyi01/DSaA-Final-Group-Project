public class HashMap{

    private LinkedList<String>[] buckets;

    private int bucketCount;

    @SuppressWarnings("unchecked")
    public HashMap(){

    buckets = new LinkedList[26];

    this.bucketCount = 26;

    for (int i=0; i < 26; i++){
        buckets[i] = new LinkedList<String>();
        }  
    }

    public int hashFunction(String word) {
        return word.charAt(0) - 'a';

    }

    public void insert(String word){

        int bucketIndex =hashFunction(word);

        buckets[bucketIndex].insert(word);
    }

    public boolean remove(String word){

        int bucketIndex = hashFunction(word);

        return buckets[bucketIndex].remove(word);
        
    }

    public String uniqueWords(){

        int count = 0;
        String result = "";

        for (int i = 0; i < 26; i++){  

            Node <String> currentNode = buckets[i].getHead();

            while (currentNode != null){

                if (currentNode.getCount() == 1){
                    count++;
                    result += count + ". " + currentNode.getData() + "\n";
                }

                currentNode = currentNode.getNext();
            }

        }


        // If count is 0, return a message indicating no unique words were found
        if (count == 0){

            return "No unique words found in the list";

        }

        else{

            return result;

        }

    }
    
    public boolean search(String word){
        int bucketIndex = hashFunction(word);

        return buckets[bucketIndex].search(word) != null;
    }

    public String mostFrequent(){

        int highestNumber = 0;
        int bucketNum = -1;
        String result = "";

        for (int i = 0; i < 26; i++){  

            if(buckets[i].getMaxCount() > highestNumber) {
                highestNumber = buckets[i].getMaxCount();
                bucketNum = i;
            }
            
        } 

        if (highestNumber == 0){
            return "The list is empty";
        }
       
        result += "The most frequently used word(s) in has a count of "
            + highestNumber + ":\n";


        // Return all words with the highest frequency
        for (int i = 0; i < bucketCount; i++) {
            Node<String> currentNode = buckets[i].getHead();

            while (currentNode != null) {
                if (currentNode.getCount() == highestNumber) {
                    result += currentNode.getData() + "\n";
                }

                currentNode = currentNode.getNext();
            }
        }

        return result;
    }

    public String alphabeticalOrder(){
        String result = "";
        int number = 1;
        for (int i = 0; i < 26; i++){   
            Node <String> currentNode = buckets[i].getHead();
            while (currentNode != null){
                
                result += number + ". ";
                result += currentNode.getData() + "\n";
                number++;
                currentNode = currentNode.getNext();

            }
        }

        return result;
    }

    public int getCount(){

        int count = 0;

        for (LinkedList<String> bucket : buckets) {
            
            Node currentNode = bucket.getHead();

            while (currentNode != null){

                count += currentNode.getCount();

                currentNode = currentNode.getNext();

            }
            
        }

        return count;

    }

    public int getBucketCount(){
        return this.bucketCount;

    }
    
}