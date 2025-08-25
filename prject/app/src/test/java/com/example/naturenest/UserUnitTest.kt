package com.example.naturenest

import com.example.naturenest.data_class.User
import org.junit.Test

import org.junit.Assert.*

class UserUnitTest {
    @Test
    fun testUserInitializationWithParameters() {
        // Arrange: Create a User object using the constructor with parameters
        val name = "John Doe"
        val email = "john.doe@example.com"
        val uid = "12345"
        val password = "password123"
        val phone = "1234567890"

        // Act: Create a new User object
        val user = User(name, email, uid, password, phone)

        // Assert: Check that the User object properties match the provided parameters
        assertEquals(name, user.name)
        assertEquals(email, user.email)
        assertEquals(uid, user.uid)
        assertEquals(password, user.password)
        assertEquals(phone, user.phone)
    }

    @Test
    fun testUserInitializationWithoutParameters() {
        // Act: Create a new User object using the empty constructor
        val user = User()

        // Assert: Check that the User object properties are null
        assertNull(user.name)
        assertNull(user.email)
        assertNull(user.uid)
        assertNull(user.password)
        assertNull(user.phone)
    }

    @Test
    fun testSetUserData() {
        // Arrange: Create a User object
        val user = User()

        // Act: Set data for the User object
        user.name = "Jane Smith"
        user.email = "jane.smith@example.com"
        user.uid = "54321"
        user.password = "password456"
        user.phone = "0987654321"

        // Assert: Check that the User object properties have been set correctly
        assertEquals("Jane Smith", user.name)
        assertEquals("jane.smith@example.com", user.email)
        assertEquals("54321", user.uid)
        assertEquals("password456", user.password)
        assertEquals("0987654321", user.phone)
    }
}