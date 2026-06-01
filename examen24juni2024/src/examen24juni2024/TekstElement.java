package examen24juni2024;
import logicalcollections.LogicalList;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class TekstElement extends HypertekstElement {
	/**
	 * @pre | tekstinhoud != null 
	 * @post | getTekstInhoud() == tekstinhoud
	 * @post | getDocument() == null 
	 */
	public TekstElement(String tekstinhoud) {
		super(tekstinhoud);
	}

	@Override
	public boolean equalsContent(HypertekstElement other) {
		return (other instanceof TekstElement && super.equalsContent(other));
	}
	/**
	 * Behavioral subtyping: de postconditie mag in de subklasse nooit zwakker worden gemaakt, 
	 * en de preconditie mag nooit strenger worden gemaakt in de subklasse
	 * @throws IllegalArgumentException | buffer == null
	 * @mutates | buffer
	 * @inspects | this
	 * @post | result == getTekstInhoud().length()
	 * @post | result <= buffer.length || Arrays.equals(buffer, old(buffer.clone()))
	 * @post | result > buffer.length || Arrays.equals(buffer, result, buffer.length, old(buffer.clone()), result, buffer.length)
	 * @post | result > buffer.length || Arrays.equals(buffer, 0, result, getTekstInhoud().toCharArray(), 0, result)
	 */
	@Override
	public int getTekstueleVoorstellingLength(char[] buffer) {
		if (buffer == null) {
			throw new IllegalArgumentException();
		}
		if (buffer.length >= tekstinhoud.length()) {
			tekstinhoud.getChars(0, tekstinhoud.length(), buffer, 0);
		}
		return tekstinhoud.length();
	}
}
