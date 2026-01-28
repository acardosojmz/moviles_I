//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val library= Library()

    library.addUser(User(id = 1, name = "Ambrosio"))
    library.addUser(User(id = 2, name = "Francisco"))

    library.addBook(
            Book(
                title="Programación Kotlin",
                author = "Benedicto Ramirez",
                isbn = "08-08-08",
            ))
    library.addBook(
            Book(
                title="Programación PHP",
                author = "Erahin Pacheco Luna",
                isbn = "01-01-01",
            ))
    library.addBook(
            Book(
                title="Programación Java",
                author = "Luis Miguel",
                isbn = "06-06-06",
            ))
    library.addBook(
            Book(
                title="Programación Python",
                author = "Dr. Rodolfo Ibarra",
                isbn = "02-02-02",
            ))
    library.addBook(
            Book(
                title="Programación Javascript",
                author = "Ruben Reyes",
                isbn = "04-04-04",
            )

    )

    val librarySystem = LibrarySystem(library)
    try {
        val books = library.getBooks()
        val users = library.getUsers()
        librarySystem.borrowBook(users[0], books[0])
        librarySystem.borrowBook(users[0], books[1])
        librarySystem.borrowBook(users[0], books[2])
        librarySystem.borrowBook(users[0], books[3])
    }catch (e:Exception){
        println(e.message)
    }
    println("Books on loan")
    library.getBooksOnLoan().forEach { println(it) }
    println("Books available ")
    library.getAvailableBooks().forEach { println(it) }

}