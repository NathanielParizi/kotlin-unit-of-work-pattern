object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val store = Store()
        val work = store.Work()
        work.set(1, 20)
        work.set(2, -1)
        check(runCatching { work.commit() }.isFailure)
        check(store.balance(1) == 0 && store.balance(2) == 0)
        work.rollback()
        work.set(2, 10)
        work.commit()
        check(store.balance(1) == 0 && store.balance(2) == 10)
        println("Tests passed")
    }
}
