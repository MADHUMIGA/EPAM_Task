package com.epam.campus;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Unit test for UserValidator.
 */

@DisplayName("UserValidator Test Suite")
class UserValidatorTest {

    private UserValidator userValidator;

    @BeforeEach
    void setUp() {
        userValidator = new UserValidator();
    }

    // ===================== NULL & EMPTY =====================

    @Nested
    @DisplayName("Null and Empty Tests")
    class NullAndEmptyTests {

        @Test
        void shouldReturnFalse_WhenEmailIsNull() {
            assertFalse(userValidator.isValidEmail(null));
        }

        @Test
        void shouldReturnFalse_WhenEmailIsEmpty() {
            assertFalse(userValidator.isValidEmail(""));
        }

        @Test
        void shouldReturnFalse_WhenEmailIsOnlyWhitespace() {
            assertFalse(userValidator.isValidEmail("   "));
        }
    }

    // ===================== INVALID FORMAT TESTS =====================

    @Nested
    @DisplayName("Invalid Format Tests")
    class InvalidFormatTests {

        @Test
        void shouldReturnFalse_WhenNoAtSymbol() {
            assertFalse(userValidator.isValidEmail("testemail.com"));
        }

        @Test
        void shouldReturnFalse_WhenMultipleAtSymbols() {
            assertFalse(userValidator.isValidEmail("test@@example.com"));
        }

        @Test
        void shouldReturnFalse_WhenLocalPartMissing() {
            assertFalse(userValidator.isValidEmail("@example.com"));
        }

        @Test
        void shouldReturnFalse_WhenDomainMissing() {
            assertFalse(userValidator.isValidEmail("test@"));
        }

        @Test
        void shouldReturnFalse_WhenDomainHasNoDot() {
            assertFalse(userValidator.isValidEmail("test@examplecom"));
        }

        @Test
        void shouldReturnFalse_WhenDomainEndsWithDot() {
            assertFalse(userValidator.isValidEmail("test@example."));
        }
    }

    // ===================== VALID EMAIL TESTS =====================

    @Nested
    @DisplayName("Valid Email Tests")
    class ValidEmailTests {

        @Test
        void shouldReturnTrue_ForSimpleValidEmail() {
            assertTrue(userValidator.isValidEmail("test@example.com"));
        }

        @Test
        void shouldReturnTrue_ForEmailWithSubdomain() {
            assertTrue(userValidator.isValidEmail("user@mail.example.com"));
        }

        @Test
        void shouldReturnTrue_ForEmailWithNumbers() {
            assertTrue(userValidator.isValidEmail("user123@example.com"));
        }
    }

    // ===================== PARAMETERIZED TESTS =====================

    @Nested
    @DisplayName("Parameterized Invalid Emails")
    class ParameterizedInvalidTests {

        @ParameterizedTest
        @ValueSource(strings = {
                "plainaddress",
                "missingatsymbol.com",
                "@missinglocal.com",
                "missingdomain@",
                "test@domain",
                "test@domain.",
                "test@@domain.com"
        })
        void shouldReturnFalse_ForInvalidEmails(String email) {
            assertFalse(userValidator.isValidEmail(email));
        }
    }
}
