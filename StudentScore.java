import java.util.ArrayList;

public class StudentScore{
    public static void main(String[] args){
        ArrayList<Integer> scores = new ArrayList<>();
        scores.add(45);
        scores.add(34);
        scores.add(62); 
        scores.add(90);
        scores.add(55);

        System.out.println(scores);
        ArrayList<Integer> topScore = topscores(scores);
        System.out.println(topScore);
        removeScores(scores);
        System.out.println(scores);
        replaceScoreS(scores);
        System.out.println(scores);



        
    }

    public static ArrayList<Integer>  topscores(ArrayList<Integer> scores) {
        int maxScore = Integer.MIN_VALUE;
        int secmaxScore = Integer.MIN_VALUE;
        int thirdmaxScore = Integer.MIN_VALUE;
        ArrayList<Integer> topScore = new ArrayList<>();
        for(int score : scores){
            if(score > maxScore) {
                thirdmaxScore = secmaxScore;
                secmaxScore = maxScore;
                maxScore = score;
            } else if(score > secmaxScore && score < maxScore) {
                thirdmaxScore = secmaxScore;
                secmaxScore = score;
            } else if(score > thirdmaxScore && score < secmaxScore) {
                thirdmaxScore = score;
            }
        }
        topScore.add(maxScore);
        topScore.add(secmaxScore);      
        topScore.add(thirdmaxScore);    
        return topScore;
    }

    public static void removeScores(ArrayList<Integer> scores){
        for(int i = 0 ; i < scores.size(); i++){
            if(scores.get(i) < 40){
                scores.remove(i);
                i--;
            }
        }
        }

    public static void replaceScoreS(ArrayList<Integer> scores){
        for(int score : scores){
            if(score < 50){
                int index = scores.indexOf(score);
                scores.set(index , 50);
            }
        }
    }
    }




