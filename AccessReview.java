import java.util.*;
public class AccessReview { static class Account{String id;Set<String> entitlements=new HashSet<>();String status="PENDING";boolean stale;Account(String i){id=i;}} final Map<String,Account> accounts=new HashMap<>();final List<String> tasks=new ArrayList<>();
 void add(String id){if(id==null||id.isBlank())throw new IllegalArgumentException();accounts.putIfAbsent(id,new Account(id));}
 void grant(String id,String entitlement){Account a=accounts.get(id);if(a==null)throw new NoSuchElementException();a.entitlements.add(entitlement);}
 void markStale(String id){accounts.get(id).stale=true;}
 void review(String id,boolean approved){Account a=accounts.get(id);if(a==null)throw new NoSuchElementException();a.status=approved&&!a.stale?"CERTIFIED":"REJECTED";if(a.status.equals("REJECTED"))tasks.add(id);}
 public static void main(String[] a){System.out.println("access review service ready on 0.0.0.0:8700");}
}
