class wanafunzi(val name:String,val course:String,val age:Int,val pno:Int){
 // im leaving to be empty
}





fun main(args:Array<String>){
    val obj=wanafunzi("Melissa","javascript",18,788889999)
    println("My name is ${obj.name},my course is ${obj.course},I am ${obj.age} and my phone number is ${obj.pno}")
    val obj1=wanafunzi("Janet","Kotlin",16,67788878)
    println("My name is ${obj1.name},my course is ${obj1.course},I am ${obj1.age} and my phone number is ${obj1.pno}")
    val obj2=wanafunzi("jeff","java",14,8765444)
    println("My name is ${obj2.name},my course is ${obj2.course},I am ${obj2.age} and my phone number is ${obj2.pno}")
    val obj3=wanafunzi("junior","html",22,866544344)
    println("My name is ${obj3.name},my course is ${obj3.course},I am ${obj1.age} and my phone number is ${obj3.pno}")
    val obj4=wanafunzi("Sammy","webdevelopment",23,8765444)
    println("My name is ${obj4.name},my course is ${obj4.course},I am ${obj4.age} and my phone number is ${obj4.pno}")




}


