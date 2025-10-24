@SpringBootTest
@Transactional
class UserServiceTest(@Autowired val userService: UserService):

    @Test
    def testSaveAndFindAll(): Unit =
        val user = User(name = "Fabio", email = "fabio_geiss@hotmail.com")
        userService.save(user)

        val users = userService.findAll()
        assertEquals(1, users.size)
        assertEquals("Fabio", users.head.name)
