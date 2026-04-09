import java.util.*;

public class PlagiarismDetector {

    HashMap<String, Set<String>> index = new HashMap<>();

    List<String> getNgrams(String text,int n){

        String[] words = text.split(" ");
        List<String> list = new ArrayList<>();

        for(int i=0;i<=words.length-n;i++){

            StringBuilder sb = new StringBuilder();

            for(int j=0;j<n;j++)
                sb.append(words[i+j]).append(" ");

            list.add(sb.toString().trim());
        }

        return list;
    }

    void addDocument(String docId,String text){

        for(String gram:getNgrams(text,5)){

            index.putIfAbsent(gram,new HashSet<>());
            index.get(gram).add(docId);
        }
    }

    public static void main(String[] args){

        PlagiarismDetector pd = new PlagiarismDetector();

        pd.addDocument("essay1","this is a sample essay for plagiarism detection system");
    }
}