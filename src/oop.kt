class online{

    //data number
    var num:Int=45
    var num2:Int=78

    //Member function
    fun sum():Int{

        return num+num2
    }

}

fun main(args: Array<String>){

    //instance of myclass

    val myob=online()
    println("The sum is ${myob.sum()}")
}