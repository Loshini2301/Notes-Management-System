import java.util.*;

class NotesMain{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        NotesService service=new NotesService();
        int choice;
        boolean auth=false;
        Long mobile=0L;
        do{
            System.out.println("enter your choice");
            System.out.println("1.register user");
            System.out.println("2.login user");
            System.out.println("3.exit");
            choice=sc.nextInt();

            if(choice==1){
                System.out.println("enter mobile number");
                mobile=sc.nextLong();
                if(!service.checkuser(mobile)){
                    System.out.println("enter password");
                    Long password=sc.nextLong();
                    service.createuser(mobile,password);
                    auth=true;
                }
                else{
                    System.out.println("user already exist login instead");
                }
            }
            if(choice==2){
                System.out.println("enter mobile number");
                mobile=sc.nextLong();
                if(service.checkuser(mobile)){
                    System.out.println("enter password");
                    Long password=sc.nextLong();
                    if(service.authenticate(mobile,password)){
                        System.out.println("user authenticated");
                        auth=true;
                    }
                    else{
                        System.out.println("forbidden");
                    }
                }
                else{
                    System.out.println("user not found");
                }

            }
        }while(!auth || choice==3);
        int notechoice=0;
        if(auth){
            User user=service.getUser(mobile);
            do{
                service.viewpinned(mobile);
                System.out.println("1.create note");
                System.out.println("2.update note");
                System.out.println("3.delete note");
                System.out.println("4.view all note");
                System.out.println("5.to pin a particular note");
                System.out.println("6. to archeive particular note");
                notechoice=sc.nextInt();
                if(choice==1){
                    System.out.println("1.title");
                    String title=sc.next();
                   System.out.println("2.content");
                   String content=sc.next();
                    int noteid=user.currnoteid;
                    Note note=service.createnote(title,content);
                    service.addnote(note,mobile,noteid);
                    user.currnoteid++;
                    System.out.println("notes created with id"+noteid);
                }
                if(choice==2){

                    if(service.updatenote(mobile)){
                    System.out.println("updated successfully");
                    }
                    else{
                        System.out.println("not updated");
                    }
                }
                if(choice==3){
                    if(service.deletenote(mobile)){
                        System.out.println("deleted");
                    }
                    else{
                        System.out.println("not deleted");
                    }
                }
                if(choice==4){
                    service.viewnotes(mobile);
                }
                if(choice==5){
                    service.pinnote(mobile);
                }
                if(choice==6){
                    service.archievenote(mobile);
                }
                if(choice==7){
                    service.unarchievenote(mobile);
                }


            }while(notechoice!=5);
        }

        
    }
}