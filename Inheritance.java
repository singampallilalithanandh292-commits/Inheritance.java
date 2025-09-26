class parent{
void displayparent(){
System.out.println("this is the parent class");
}
}
class child extends parent{
void displaychild(){
System.out.println("this is the Child class");
}
}
class inheritance{
public static void main(String[]args){
child childObj=new child();
childObj.displayparent();
childObj.displaychild();
}
}
