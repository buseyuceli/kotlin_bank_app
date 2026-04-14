abstract class Employee {
    abstract fun login()
}

class Manager : Employee() {
    override fun login() {
        println("Yönetici sisteme giriş yaptı")
    }
}

class Worker : Employee() {
    override fun login() {
        println("Çalışan sisteme giriş yaptı")
    }
}

fun main() {
    val manager = Manager()
    val worker = Worker()

    manager.login()
    worker.login()
}