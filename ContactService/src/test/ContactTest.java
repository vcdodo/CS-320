package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import contact.Contact;

class ContactTest {

	@Test
	void testContactInstance() {
		Contact testContact = new Contact("101","Ilhaan", "Omar", "601 Ray Rd, Boca,FL 32015", "4049043265");
		assertTrue(testContact.getId().equals("101"));
		assertTrue(testContact.getFirstName().equals("Ilhaan"));
		assertTrue(testContact.getLastName().equals("Omar"));
		assertTrue(testContact.getAddress().equals("601 Ray Rd, Boca,FL 32015"));
		assertTrue(testContact.getNumber().equals("4049043265"));
	}
	
	@Test
	void testContactIdIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null,"Ilhaan", "Omar", "601 Ray Rd, Boca,FL 32015", "4049043265");
		});
	}
	
	@Test
	void testContacIdtLengthTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("7401275324088","Ilhaan", "Omar", "601 Ray Rd, Boca,FL 32015", "4049043265");
		});
	}
	
	@Test
	void testFirstNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", null, "Omar", "601 Ray Rd, Boca,FL 32015", "4049043265");
		});
	}
	
	@Test
	void testFirstNameLengthTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", "Wilfred Shcrevian Evan", "Johannes", "601 Ray Rd, Boca,FL 32015", "4049043265");
		});
	}
	
	@Test
	void testLastNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", "Wilfred", null, "601 Ray Rd, Boca,FL 32015", "4049043265");
		});
	}
	
	@Test
	void testLastNameLengthTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", "Wilfred", "Solomons Johannes", "601 Ray Rd, Boca,FL 32015", "4049043265");
		});
	}
	
	@Test
	void testAddressIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", "Wilfred", "Solomons Johannes", null, "4049043265");
		});
	}
	
	@Test
	void testAddressLengthTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", "Wilfred", "Solomonss", "5320 Silver Lake Dr, Mountbatten Height, PA, 450123", "4049043265");
		});
	}
	
	@Test
	void testNumberIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", "Wilfred", "Solomons","601 Ray Rd, Boca,FL 32015", null);
		});
	}
	
	@Test
	void testNumberLengthTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			new Contact("7401", "Wilfred", "Solomons","601 Ray Rd, Boca,FL 32015", "14049043265");
		});
	}
	
	// --- Setter Tests ---
    @Test
    void testSetValidFirstName() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());
    }

    @Test
    void testSetInvalidFirstNameTooLong() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("VeryLongFirstName");
        });
    }

    @Test
    void testSetValidLastName() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        contact.setlastName("Smith");
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void testSetInvalidLastNameNull() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setlastName(null);
        });
    }
    
    @Test
    void testSetValidNumber() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        contact.setNumber("9876543210");
        assertEquals("9876543210", contact.getNumber());
    }

    @Test
    void testSetInvalidNumberLength() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setNumber("123");
        });
    }

    @Test
    void testSetValidAddress() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        contact.setAddress("456 Elm Street");
        assertEquals("456 Elm Street", contact.getAddress());
    }

    @Test
    void testSetInvalidAddressTooLong() {
        Contact contact = new Contact("12345", "John", "Doe", "123 Main Street", "0123456789");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("This address is way too long and should throw an exception when set");
        });
    }

}
