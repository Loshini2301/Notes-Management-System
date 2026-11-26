import java.util.*;
class NotesRepository{
    HashMap<Long,User> users=new HashMap<>();
    HashMap<Long,TreeMap<Integer,Note>> notes=new HashMap<>();
    HashMap<Long,HashSet<Integer>> pinned=new HashMap<>();
    HashMap<Long,HashSet<Integer>> archeived=new HashMap<>();
    HashMap<Long,Trie> trie=new HashMap<>();

}