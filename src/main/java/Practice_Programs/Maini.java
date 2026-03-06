package Practice_Programs;

//Online Java Compiler
//Use this editor to write, compile and run your Java code online

class Maini {
 public static void main(String[] args) {
     
     String input = "My Name is Shefali";
     
     String Result = RemDu(input);
     
     System.out.println("Answer is : " + Result);
     
     
 }
 
 public static String RemDu(String st){
  
  StringBuilder Result = new StringBuilder();
  for (int i=0; i<st.length(); i++){
  
  char currentC= st.charAt(i);
  
  
  boolean isDuplicate = false;
  
  
  for (int j=0;j<Result.length(); j++){
      
         if(Result.charAt(j)==currentC) {
         
         isDuplicate= true;
         break;
              
         }
         }
         
         if(!isDuplicate){
             Result.append(currentC);}
             
           String  return Result.toString();
  }}}
 
      
