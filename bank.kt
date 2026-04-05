var bakiye = 0.0

// Para Yatırma
fun paraYatir(miktar: Double) {
    if (miktar > 0) {
        bakiye += miktar
        println("$miktar TL yatırıldı. Güncel bakiye: $bakiye TL")
    } else {
        println("Geçersiz miktar!")
    }
}

// Para Çekme
fun paraCek(miktar: Double) {
    if (miktar > 0 && miktar <= bakiye) {
        bakiye -= miktar
        println("$miktar TL para çekildi. Güncel bakiye: $bakiye TL")
    } else {
        println("Yetersiz bakiye veya hatalı işlem")
    }
}

// Bakiye sorgulama
fun bakiyeGoster() {
    println("Mevcut Bakiye: $bakiye TL")
}

// Havale
fun havale(miktar: Double, hesapNo: String) {
    if (miktar > 0 && miktar <= bakiye) {
        bakiye -= miktar
        println("$hesapNo hesabına $miktar TL gönderildi")
    } else {
        println("Havale işlemi başarısız")
    }
}

// Faiz hesaplama
fun faizHesapla(oran: Double) {
    val faiz = bakiye * oran / 100
    println("%$oran faiz getirisi: $faiz TL")
}

// MAIN
fun main() {
    println("Banka Uygulamasına Hoşgeldiniz!")

    paraYatir(20000.0)
    paraCek(3000.0)
    bakiyeGoster()
    havale(300.0, "TR123456789")
    faizHesapla(5.0)

    bakiyeGoster()
}