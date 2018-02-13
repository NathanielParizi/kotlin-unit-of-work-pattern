class Store {
    private var balances: Map<Int, Int> = emptyMap()
    fun balance(id: Int) = balances[id] ?: 0

    inner class Work {
        private val pending = mutableMapOf<Int, Int>()
        fun set(id: Int, balance: Int) { pending[id] = balance }
        fun rollback() = pending.clear()
        fun commit() {
            require(pending.values.all { it >= 0 }) { "Negative balance" }
            balances = balances + pending
            pending.clear()
        }
    }
}

fun main() {
    val store = Store()
    store.Work().apply {
        set(1, 75)
        set(2, 25)
        commit()
    }
    println(store.balance(1) + store.balance(2))
}
