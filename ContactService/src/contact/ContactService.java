package contact;

import java.util.ArrayList;



public class ContactService {
	
	public ArrayList<Contact> contacts = new ArrayList<Contact>();
	
	public ContactService(ArrayList<Contact> contacts) {
		this.contacts = contacts;
	}
	
	
	// Since Id has to be unique, it should raise an exception if the contact Id to be added is already in the list of contacts
	public void addContact(Contact newContact) {
		for(Contact contact: contacts) {
			if (newContact.getId().equals(contact.getId())) {
				throw new IllegalArgumentException("Duplicate ID");
				
			}
		}
		contacts.add(newContact);
	}
	
	// Contact has to be located by ID first, before it can be deleted
	// If Id is not found, an exception should be raised
	public void deleteContact(String contactId) {
		for(Contact contact: contacts) {
			if(contact.getId().equals(contactId)) {
				contacts.remove(contact);
				return;
			}
		}
			
		throw new IllegalArgumentException("Id not found");
		
	}
	
	// Contact has to be located by ID first, before firstName can be updated
	// If Id is not found, an exception should be raised
	public void updateFirstName(String contactId, String newName) {
		for(Contact contact: contacts) {
			if(contact.getId().equals(contactId)) {
				contact.setFirstName(newName);
				return;
			}
		}
		throw new IllegalArgumentException("Id not found");
	}
	
	// Contact has to be located by ID first, before lastName can be updated
	// If Id is not found, an exception should be raised
	public void updateLastName(String contactId, String newName) {
		for(Contact contact: contacts) {
			if(contact.getId().equals(contactId)) {
				contact.setlastName(newName);
				return;
			}
		}
		
		throw new IllegalArgumentException("Id not found");
	}
	
	// Contact has to be located by ID first, before address can be updated
	// If Id is not found, an exception should be raised
	public void updateAddress(String contactId, String newAddress) {
		for(Contact contact: contacts) {
			if(contact.getId().equals(contactId)) {
				contact.setAddress(newAddress);
				return;
			}
		}
		throw new IllegalArgumentException("Id not found");
	}
	
	// Contact has to be located by ID first, before number can be updated
	// If Id is not found, an exception should be raised
	public void updateNumber(String contactId, String newNumber) {
		for(Contact contact: contacts) {
			if(contact.getId().equals(contactId)) {
				contact.setNumber(newNumber);
				return;
			}
		}
		throw new IllegalArgumentException("Id not found");
	}
	
	// Helper method to locate a contact
	public Contact getContact(String id) {
		Contact foundContact = null;
		for(Contact contact: contacts) {
			if(contact.getId().equals(id)) {
				foundContact =  contact;
			}
		}
		return foundContact;
	}
	
}
