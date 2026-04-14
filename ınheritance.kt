open class Animal {
    fun eat() {
        println("Hayvan yemek yiyor")

    }
}

class Dog : Animal () {
    fun bark() {
        println("Köpek havlıyor")

    }
    
}fun main() {
    val dog = Dog()
    dog.eat()
    dog.bark()
}