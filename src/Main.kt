// class is blue print for the objects
// class have attributes and function init that object can use it.
// object are created by class name.
// class is created with calss keywords and first letter of class should capital.
class House{
    var name: String="Dha house 2";
    var price: Int=222222222;
    fun houseinfo(){
        println("name: $name")
        println("price: $price")
    }
}
fun main(){
    var h1=House();
    h1.houseinfo();
}