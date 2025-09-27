fun main(args:Array<String>){

    val myarr= arrayOf("banana","mango","pineapples","avocado",67,45.8f,true,false)
    //indexes
    println("i like eating ${myarr[2]}")
    val myarr2= arrayOf<Int>(5,7,8,0,-11,78)
    val myarr3= arrayOf<Float>(555.5f,67.8f,23.78f)
    val myarr4= arrayOf<String>("Kenya","Burundi","Tanzania")

    println(myarr2.sorted())
    println(myarr4.sorted())


}