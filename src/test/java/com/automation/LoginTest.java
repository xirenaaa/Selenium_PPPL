package com.automation;
import com.automation.base.BaseTest;
import com.automation.data.TestData;
import com.automation.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
@DisplayName("Login Page - saucedemo.com")

public class LoginTest extends BaseTest {
    private LoginPage loginPage;
    @BeforeEach
    public void openLoginPage() {
        loginPage = new LoginPage(driver, wait);
        loginPage.open();
    }
    @Test
    @DisplayName("TC01 - Login berhasil dengan kredensial yang valid")
    public void loginWithValidCredentials_shouldNavigateToProductsPage() {
        loginPage.login(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);
        assertTrue(
                loginPage.isOnProductsPage(),
                "Pengguna seharusnya diarahkan ke halaman Products setelah login berhasil"
        );
    }
    @Test
    @DisplayName("TC02 - Login gagal ketika username tidak terdaftar")
    public void loginWithInvalidUsername_shouldShowCredentialError() {
        loginPage.login(TestData.INVALID_USERNAME, TestData.VALID_PASSWORD);
        String errorMessage = loginPage.getErrorMessage();
        assertTrue(
                errorMessage.contains(TestData.ERROR_WRONG_CREDENTIALS),
                "Pesan error seharusnya menyebutkan bahwa kredensial tidak cocok"
        );
        assertFalse(
                loginPage.isOnProductsPage(),
                "Pengguna tidak seharusnya berhasil masuk dengan username yang salah"
        );
    }
    @Test
    @DisplayName("TC03 - Login gagal ketika password salah")
    public void loginWithWrongPassword_shouldShowCredentialError() {
        loginPage.login(TestData.VALID_USERNAME, TestData.INVALID_PASSWORD);
        String errorMessage = loginPage.getErrorMessage();
        assertTrue(
                errorMessage.contains(TestData.ERROR_WRONG_CREDENTIALS),
                "Pesan error seharusnya menyebutkan bahwa kredensial tidak cocok"
        );
        assertFalse(
                loginPage.isOnProductsPage(),
                "Pengguna tidak seharusnya berhasil masuk dengan password yang salah"
        );
    }
    @Test
    @DisplayName("TC04 - Login gagal ketika username dan password dibiarkan kosong")
    public void loginWithEmptyCredentials_shouldShowUsernameRequiredError() {
        loginPage.login(TestData.EMPTY, TestData.EMPTY);
        String errorMessage = loginPage.getErrorMessage();
        assertTrue(
                errorMessage.contains(TestData.ERROR_USERNAME_REQUIRED),
                "Pesan error seharusnya meminta pengguna untuk mengisi username terlebih dahulu"
        );
    }
    @Test
    @DisplayName("TC05 - Login gagal ketika username dibiarkan kosong")
    public void loginWithEmptyUsername_shouldShowUsernameRequiredError() {
        loginPage.login(TestData.EMPTY, TestData.VALID_PASSWORD);
        String errorMessage = loginPage.getErrorMessage();
        assertTrue(
                errorMessage.contains(TestData.ERROR_USERNAME_REQUIRED),
                "Pesan error seharusnya meminta pengguna untuk mengisi username"
        );
    }
    @Test
    @DisplayName("TC06 - Login gagal ketika password dibiarkan kosong")
    public void loginWithEmptyPassword_shouldShowPasswordRequiredError() {
        loginPage.login(TestData.VALID_USERNAME, TestData.EMPTY);
        String errorMessage = loginPage.getErrorMessage();
        assertTrue(
                errorMessage.contains(TestData.ERROR_PASSWORD_REQUIRED),
                "Pesan error seharusnya meminta pengguna untuk mengisi password"
        );
    }
    @Test
    @DisplayName("TC07 - Login gagal ketika akun pengguna dikunci oleh sistem")
    public void loginWithLockedAccount_shouldShowLockedUserError() {
        loginPage.login(TestData.LOCKED_USERNAME, TestData.VALID_PASSWORD);
        String errorMessage = loginPage.getErrorMessage();
        assertTrue(
                errorMessage.contains(TestData.ERROR_LOCKED_USER),
                "Pesan error seharusnya menginformasikan bahwa akun pengguna telah dikunci"
        );
        assertFalse(
                loginPage.isOnProductsPage(),
                "Pengguna yang akunnya dikunci tidak seharusnya dapat masuk ke dalam sistem"
        );
    }
}