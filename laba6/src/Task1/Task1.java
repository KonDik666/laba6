package Task1;

public class Task1 {
    char first;
    String second;


    public void assign (char first){

        this.first = first;

    }

    public void assign (String second){

        this.second = second;

    }

    public void assign (char[] massChar){

        if(massChar.length == 1){
            this.first = massChar[0];

        }
        else{
            this.second = new String(massChar);

        }



    }


}
