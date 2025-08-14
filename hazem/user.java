package hazem;

//comparable <T o>
//gererics

public class user implements Comparable<user>{
private int pionts;
public user(int points){
    this.pionts=points;
}
    @Override
    public int compareTo(user o) {

        return pionts-o.pionts;

    }
    public static void main(String[] args) {
    var user1=new user(10);
    var user2=new user(20);
    if (user1.compareTo(user2)<0)
        System.out.println("user1<user2");
    else if (user1.compareTo(user2)>0)
        System.out.println("user1>user2");
    else
        System.out.println("user1=user2");
    }
}
