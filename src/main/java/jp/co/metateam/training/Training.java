package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int lastyearweight = 10; //一年前の体重
        int currentweight  = 30; //現在の体重　N=30
        int t = currentweight - lastyearweight;
        System.out.println(t);

        // 問2
        int n = 50; //カードの枚数
        int m = 3; //人数
        int p = 10; //配る枚数
        int X = 50 - (3*10);
        System.out.println(X);

        // 問3
        String[] words = {"book", "pen", "car", "computer"}; //配列
        int Max = words[0].length();
        int Min = words[0].length(); 
        for (int i = 0; i < words.length; i++){//繰り返し
            int length = words[i].length();
        if(Max<length){
            Max = length;}
            if(Min>length){
                Min = length;}}
        System.out.println(Max-Min);};}
    

