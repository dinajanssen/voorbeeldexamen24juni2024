package examen24juni2024tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import examen24juni2024.Hyperlink;
import examen24juni2024.HypertekstDocument;
import examen24juni2024.TekstElement;

class HyperTekstTest {
	Hyperlink hpl = new Hyperlink("Hallo");
	TekstElement el = new TekstElement("Hello");
	HypertekstDocument doc = new HypertekstDocument();

	@Test
	void testConstructorLinks() {
		assertEquals("Hallo", hpl.getTekstInhoud());
		assertNull(hpl.getDocument());
		assertNull(hpl.getDoelElement());
	}
	@Test
	void testConstructorTekstElements() {
		assertEquals("Hello", el.getTekstInhoud());
		assertNull(el.getDocument());
		assertTrue(el.getVerwijzingen().isEmpty());
	}
	@Test
	void testConstructorDocuments() {
		assertTrue(doc.getElementen().isEmpty());
	}
	@Test
	void testAddElementToDoc() {
		doc.addElement(el);
		assertEquals(List.of(el), doc.getElementen());
		assertEquals(doc, el.getDocument());
	}
	@Test
	void testRemoveElementfromDroc() {
		doc.addElement(el);
		doc.addElement(hpl);
		el.removeDocument();
		assertEquals(List.of(hpl), doc.getElementen());
	}
	@Test
	void testGetTekstueleVoorstellingElement() {
		char[] myArray = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
		int count = el.getTekstueleVoorstellingLength(myArray);
		assertEquals(5, count);
		char[] expected = {'H', 'e', 'l', 'l', 'o', '5', '6', '7', '8', '9'};
		assertArrayEquals(myArray, expected);
		
	}
	@Test
	void testGetTekstueleVoorstellingLink() {
		char[] myArray = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
		int count = hpl.getTekstueleVoorstellingLength(myArray);
		assertEquals(7, count);
		char[] expected = {'_', 'H', 'a', 'l', 'l', 'o', '_', '7', '8', '9'};
		assertArrayEquals(myArray, expected);
		
	}
	@Test
	void testAddDoelElement() {
		hpl.addDoelElement(el);
		assertEquals(el, hpl.getDoelElement());
		assertEquals(Set.of(hpl), el.getVerwijzingen());
	}
	@Test
	void testClearLink() {
		hpl.addDoelElement(el);
		hpl.clearLink();
		assertNull(hpl.getDoelElement());
		assertEquals(Set.of(), el.getVerwijzingen());
	}
	@Test
	void testEqualsContent() {
		assertFalse(hpl.equalsContent(el));
		
		TekstElement el2 = new TekstElement("Hello");
		assertTrue(el.equalsContent(el2));
		
		TekstElement el3 = new TekstElement("ola");
		assertFalse(el.equalsContent(el3));
		
		Hyperlink hpl2 = new Hyperlink("Hallo");
		assertTrue(hpl.equalsContent(hpl2));
		hpl2.addDoelElement(el);
		assertFalse(hpl.equalsContent(hpl2));
		
		Hyperlink hpl3 = new Hyperlink("ola");
		assertFalse(hpl.equalsContent(hpl3));
		
		
	}
}
