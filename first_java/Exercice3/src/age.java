public class age {
    public void analyse(int ag){
        if (ag<=12){
            System.out.println("Vous êtes encore un enfant");
        }else if(ag>12 && ag<19){
            System.out.println("Vous êtes ados");
        }else if(ag>18 && ag<65){
            System.out.println("Vous êtes adultes");
        }else{
            System.out.println("Vous êtes old!!");
        }
    }
}
