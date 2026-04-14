open class Payment {
    open fun pay() {
        println("Ödeme yapılıyor")
    }
}

class CreditCard : Payment() {
    override fun pay() {
        println("Kredi kartı ile ödeme yapıldı")
    }
}

class Cash : Payment() {
    override fun pay() {
        println("Nakit ödeme yapıldı")
    }
}

fun main() {
    val payment1 = CreditCard()
    val payment2 = Cash()

    payment1.pay()
    payment2.pay()
}