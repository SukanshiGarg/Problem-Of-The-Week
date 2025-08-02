public class wordSearch {
    public static boolean wordExists(char[][]matrix, String word){
        int rows=matrix.length;
        int cols=matrix[0].length;

        for(int i=0;i<rows;i++){
            StringBuilder rowStr = new StringBuilder();
            for(int j=0;j<cols;j++){
                rowStr.append(matrix[i][j]);
            }
            if(rowStr.toString().contains(word)){
                return true;
            }
        }


        //check for each column 
        for(int i=0;i<cols;i++){
            StringBuilder colStr = new StringBuilder();
            for(int j=0;j<rows;j++){
                colStr.append(matrix[i][j]);
            }
           if(colStr.toString().contains(word)){
            return true;
           }
        }

        return false;
    }

    public static void main(String args[]){
        char matrix [][] = {
            {'F', 'A', 'C', 'I'},
            {'O', 'B', 'Q', 'P'},
            {'A', 'N', 'O', 'B'},
            {'M', 'A', 'S', 'S'}
        };
         String word = "FOAM";
         System.out.println(wordExists(matrix, word));
        
    }
}
