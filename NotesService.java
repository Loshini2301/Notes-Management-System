import java.util.*;

class NotesService{
    NotesRepository repo=new NotesRepository();
    Scanner sc=new Scanner(System.in);
    boolean checkuser(Long mobile){
        if(repo.users.containsKey(mobile)){
            return true;
        }
        return false;
    }
    void createuser(long mobile,long password){
        repo.users.put(mobile,new User(mobile,password));
    }
    boolean authenticate(long mobile,long password){
        User user=repo.users.get(mobile);
        if(user.password==password){
            return true;
        }
        return false;
    }
    User getUser(long mobile){
        return repo.users.get(mobile);
    }
    Note createnote(String title,String content){
       return new Note(title,content); 
    }
    void addnote(Note note,long mobile,int noteid){
        repo.trie.put(mobile,new Trie());
        String title=note.title;
        addtrie(mobile,title,noteid);
        String content=note.content;
        addtrie(mobile,content,noteid);
        repo.notes.get(mobile).put(noteid,note);
    }
    boolean updatenote(long mobile){
        System.out.println("give note id to update");
        viewnotes(mobile);
        int noteid=sc.nextInt();
        if(repo.notes.get(mobile).containsKey(noteid)){
            return false;
        }
        System.out.println("1.title");
        String title=sc.next();
        System.out.println("2.content");
        String content=sc.next();
       Note note= new Note(title,content);
       repo.notes.get(mobile).put(noteid,note);
       return true; 
    }
    boolean deletenote(long mobile){
        System.out.println("give note id to delete");
        viewnotes(mobile);
        int noteid=sc.nextInt();
        if(repo.notes.get(mobile).containsKey(noteid)){
            return false;
        }
       repo.notes.get(mobile).remove(noteid);
       return true; 
    }
    void viewnotes(long mobile){
        for(int note:repo.notes.get(mobile).keySet()){
            Note n=repo.notes.get(mobile).get(note);
            System.out.println(n.Note_id);
            System.out.println(n.title);
            System.out.println(n.content);

        }
    }
    void viewpinned(long mobile){
        for(int pi:repo.pinned.get(mobile)){
            Note note=repo.notes.get(mobile).get(pi);
            System.out.println(note.Note_id);
            System.out.println(note.title);
            System.out.println(note.content);
        } 
    }
    void pinnote(long mobile){
        System.out.println("enter note id to pin");
        viewnotes(mobile);
        int ip=sc.nextInt();
        if(repo.notes.get(mobile).containsKey(ip)){
            repo.pinned.get(mobile).add(ip);
            System.out.println("note pinned sucessfully");
        }
        else{
            System.out.println("noteid doesn't exist");
        }
    }
    void archievenote(long mobile){
        System.out.println("enter note id to archieve");
        viewnotes(mobile);
        int ip=sc.nextInt();
        if(repo.notes.get(mobile).containsKey(ip)){
            if(repo.pinned.get(mobile).contains(ip)){
                repo.pinned.get(mobile).remove(ip);
            }
            repo.archeived.get(mobile).add(ip);
            System.out.println("note archieved sucessfully");
        }
        else{
            System.out.println("noteid doesn't exist");
        }
    }
    void viewarchieved(long mobile){
        for(int archieve:repo.archeived.get(mobile)){
            Note note=repo.notes.get(mobile).get(archieve);
            System.out.println(note.Note_id);
            System.out.println(note.title);
            System.out.println(note.content);
        }
    }
    void unarchievenote(long mobile){
        System.out.println("enter note id to unarchieve");
        viewarchieved(mobile);
        int ip=sc.nextInt();
        if(repo.archeived.get(mobile).contains(ip)){
            repo.archeived.get(mobile).remove(ip);
            System.out.println("note unarchieved sucessfully");
        }
        else{
            System.out.println("noteid doesn't exist");
        }
    }

    void addtrie(long mobile,String words,int noteid){
        String[] word=words.split(" ");
        for(String s:word){
            Trie root=repo.trie.get(mobile);
            for(char ch:s.toCharArray()){
                if(!root.map.containsKey(ch)){
                    root.map.put(ch,new Trie());
                }
                root.set.add(noteid);
                root=root.map.get(ch);
            }
            root.isEnd=true;
        }
    }


    

}