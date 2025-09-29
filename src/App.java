import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        String teste1 = "AGGTAB";
        String teste2 = "GXTXAYB";

       // System.out.println(lcsSolveRec(teste1, teste2));

        System.out.println(lcsSolveDinamic(teste1, teste2));
    }



    public static int lcsSolveRec(String a, String b){
        return lcsSolveHelper(a,b,a.length(), b.length());
    }

    public static int lcsSolveHelper(String a, String b, int a1, int b1){

        if(a1 == 0 || b1 == 0){
            return 0;
        }

        if(a.charAt(a1-1) == b.charAt(b1-1)) {//aqui soma sempre que o vetor bate os valores
            //ai vai incrementando enquanto forem igual no intervalo
            return 1 + lcsSolveHelper(a, b, a1 -1, b1 -1);
        }
        else
        //caso contrário vai percorrendo a árvore até aquele if validar
        //ou chegar no fim das strings
       return Math.max(lcsSolveHelper(a, b, a1, b1-1) , lcsSolveHelper(a, b, a1-1, b1));
    }




    public static int lcsSolveDinamic(String a, String b){
        int m = a.length();
        int n = b.length();

        int [][] memo = new int[m+1][n+1]; // inicializa com os valores na posicao 0

        for(int i=0;i <= m; i++){
            Arrays.fill(memo[i], -1);
        }

        return lcsSolveDinamicHelper(a,b,m,n,memo);
    }



    private static int lcsSolveDinamicHelper(String a, String b,int a1, int b1, int[][] memo) {
        
        if(a1 == 0 || b1 ==0){
            return 0;
        }

        if(a.charAt(a1-1) == b.charAt(b1-1)) {//aqui soma sempre que o vetor bate os valores
            //ai vai incrementando enquanto forem igual no intervalo
            return memo[a1][a1] = 1 + lcsSolveDinamicHelper(a, b, a1 -1, b1 -1,memo);
        }

        else 
        return memo[a1][b1] = Math.max(lcsSolveDinamicHelper(a, b, a1, b1-1, memo) , lcsSolveDinamicHelper(a, b, a1-1, b1,memo));
     
    }
}
