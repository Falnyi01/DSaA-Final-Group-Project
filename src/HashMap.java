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

    public void insertMap(String word){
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
    


    
}