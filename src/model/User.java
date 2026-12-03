package model;
import java.util.*;
public abstract class User {
 protected String userId,name,email,phone,username,password; protected Role role;
 protected User(){} protected User(String id,String n,String e,String ph,String un,String pw,Role r){userId=id;name=n;email=e;phone=ph;username=un;password=pw;role=r;}
 public boolean login(String u,String p){return Objects.equals(username,u)&&Objects.equals(password,p);} public void logout(){}
 public boolean hasPermission(String p){return getPermissions().contains(p);} public abstract List<String> getPermissions();
 public String getId(){return userId;} public String getUserId(){return userId;} public void setUserId(String v){userId=v;}
 public String getName(){return name;} public void setName(String v){name=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public String getUsername(){return username;} public void setUsername(String v){username=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;} public Role getRole(){return role;}
 public String toFileString(){return String.join("|",safe(userId),safe(name),safe(email),safe(phone),safe(username),safe(password),role.name());}
 protected static String safe(String s){return s==null?"":s.replace("|","/");}
 public static User fromFileString(String line){String[] a=line.split("\\|",-1); Role r=Role.valueOf(a[6]); switch(r){case ADMIN:return new Admin(a[0],a[1],a[2],a[3],a[4],a[5]);case INSTRUCTOR:return new Instructor(a[0],a[1],a[2],a[3],a[4],a[5]);default:return new Student(a[0],a[1],a[2],a[3],a[4],a[5]);}}
}
