 open class mzazi{
    var mumlikes="likes cooking"
    var dadlikes="watching football"
    var mumcolor="light skin"
    var dadcolor="dark skin"
     var mumsiblings="four"
     var dadsiblings="two"
     var mumfav="chapati"
     var dadfav="ugali"
}
class boy:mzazi(){

    fun mvu(){

        println("The boy likes $dadlikes and he  is $dadcolor and has $dadsiblings aunties and likes $dadfav")


    }


}
class girl:mzazi(){

    fun msc(){

        println("The girl likes $mumlikes and she is $mumcolor and has $mumsiblings uncles and likes $mumfav")

    }


}
fun main(args:Array<String>){

    val obj=boy()
    obj.mvu()
    val obj2=girl()
    obj2.msc()
}