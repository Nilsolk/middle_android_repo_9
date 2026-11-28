package ru.yandex.loginapp

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {
    private lateinit var viewModel: LoginViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun login_withEmptyFields_returnsEmptyFieldsError() {
        viewModel.login("", "")
        assertEquals(LoginScreenState.EmptyFieldsError, viewModel.state.value)
    }

    @Test
    fun login_withInvalidEmail_returnsEmailValidationError() {
        viewModel.login("invalidemail", "password123")
        assertEquals(LoginScreenState.EmailValidationError, viewModel.state.value)
    }

    @Test
    fun login_withValidCredentials_returnsLoadingState() {
        viewModel.login("test@test.ru", "password123")
        testDispatcher.scheduler.runCurrent()
        assertEquals(LoginScreenState.Loading, viewModel.state.value)
    }

    @Test
    fun login_withValidCredentials_returnsSuccessStateAfterDelay() {
        viewModel.login("test@test.ru", "password123")
        testDispatcher.scheduler.runCurrent()
        testDispatcher.scheduler.advanceTimeBy(3001)
        testDispatcher.scheduler.runCurrent()
        assertEquals(LoginScreenState.Success, viewModel.state.value)
    }
}