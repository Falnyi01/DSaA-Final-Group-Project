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