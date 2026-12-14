public class HashMap{

    private LinkedList<String>[] buckets;
    private int bucketCount;

    public HashMap(){

    buckets = new LinkedList[26];

    this.bucketCount = 26;

    for (int i=0; i < 26; i++){
        buckets[i] = new LinkedList<String>();
        }  
    }

    public void insert(String word){
        if (word == null){
            return;
        }
        
        String cleanWord = word.toLowerCase().replaceAll("[^a-z]", "");
        
        if (cleanWord.isEmpty()){
            return;
        }

        int bucketIndex = cleanWord.charAt(0) - 'a';
        buckets[bucketIndex].insert(cleanWord);
    }

    public boolean remove(String word){
        if (word == null){
            return false;
        }

        String cleanWord = word.toLowerCase().replaceAll("[^a-z]", "");
        
        if (cleanWord.isEmpty()){
            return false;
        }

        int bucketIndex = cleanWord.charAt(0) - 'a';

        return buckets[bucketIndex].remove(cleanWord);
        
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

        if (count == 0){

            return "The list is empty";

        }

        else{

            return result;

        }

    }
    
    public boolean search(String word){
        if (word == null){
            return false;
        }

        String cleanWord = word.toLowerCase().replaceAll("[^a-z]", "");
        
        if (cleanWord.isEmpty()){
            return false;
        }

        int bucketIndex = cleanWord.charAt(0) - 'a';

        return buckets[bucketIndex].search(cleanWord) != null;
    }

    public String mostFrequent(){

        int highestNumber = 0;
        String highestNode = "";

        for (int i = 0; i < 26; i++){  

            Node <String> currentNode = buckets[i].getHead();

            while (currentNode != null){

                if (highestNumber < currentNode.getCount()){
                    highestNumber = currentNode.getCount();
                    highestNode = currentNode.getData();

                }

                currentNode = currentNode.getNext();

            }
        }

        if (highestNumber == 0){
            return "The list is empty";
        }
        else{
            String result = highestNode + " : " + highestNumber;

            return result;
        }
    }

    public String mostNFrequent(){
        return "test";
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