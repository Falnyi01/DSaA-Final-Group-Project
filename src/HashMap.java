/**
 * Provides a simple alphabet-based hash map for storing lowercase words.
 * Words are distributed across 26 buckets according to their first letter.
 */
public class HashMap {

    // Each bucket is a sorted linked list of words beginning with one letter.
    private LinkedList<String>[] buckets;

    private final int bucketCount;

    /**
     * Creates 26 empty buckets, one for each lowercase letter.
     */
    @SuppressWarnings("unchecked")
    public HashMap() {
        buckets = new LinkedList[26];
        this.bucketCount = 26;

        for (int i = 0; i < 26; i++) {
            buckets[i] = new LinkedList<String>();
        }  
    }

    /**
     * Calculates the bucket for a word from its first letter.
     *
     * @param word the lowercase word to hash
     * @return an index between 0 and 25
     */
    public int hashFunction(String word) {
        return word.charAt(0) - 'a';
    }

    /**
     * Inserts a word into the bucket selected by its first letter.
     *
     * @param word the word to insert
     */
    public void insert(String word) {
        int bucketIndex =hashFunction(word);
        buckets[bucketIndex].insert(word);
    }

    /**
     * Removes one occurrence of a word.
     *
     * @param word the word to remove
     * @return true if the word was found and removed; false otherwise
     */
    public boolean remove(String word) {
        int bucketIndex = hashFunction(word);
        return buckets[bucketIndex].remove(word);
    }

    /**
     * Builds a numbered list of words that occur exactly once.
     *
     * @return the unique-word report
     */
    public String uniqueWords() {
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
        } else {
            return result;
        }
    }
    
    /**
     * Checks whether a word is present.
     *
     * @param word the word to search for
     * @return true if the word exists; false otherwise
     */
    public boolean search(String word) {
        int bucketIndex = hashFunction(word);
        return buckets[bucketIndex].search(word) != null;
    }

    /**
     * Builds a report containing every word with the highest frequency.
     *
     * @return the most-frequent-word report
     */
    public String mostFrequent() {
        int highestNumber = 0;
        String result = "";

        for (int i = 0; i < 26; i++){  
            if(buckets[i].getMaxCount() > highestNumber) {
                highestNumber = buckets[i].getMaxCount();
            }
        } 

        if (highestNumber == 0){
            return "The file is empty";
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

    /**
     * Builds a numbered report of all stored words in alphabetical order.
     *
     * @return the alphabetically ordered word report
     */
    public String alphabeticalOrder() {
        String result = "";
        int number = 1;
        for (int i = 0; i < 26; i++){   
            Node <String> currentNode = buckets[i].getHead();
            while (currentNode != null){
                
                result += number + ". ";
                result += currentNode.getData() + ", count: " + currentNode.getCount() + "\n";
                number++;
                currentNode = currentNode.getNext();

            }
        }

        return result;
    }

    /**
     * Counts all word occurrences stored across every bucket.
     *
     * @return the total occurrence count
     */
    public int getCount() {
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

    /**
     * Returns the number of hash buckets.
     *
     * @return the bucket count
     */
    public int getBucketCount() {
        return this.bucketCount;
    }
}