package examen24juni2024;
import java.util.Arrays;

import logicalcollections.LogicalSet;
/**
 * @invar | getDoelElement() == null || getDoelElement().getVerwijzingen().contains(this)
 */
public class Hyperlink extends HypertekstElement {
	/**
	 * @peerObject
	 * @invar | doelelement == null || doelelement.getVerwijzingen().contains(this)
	 */
	HypertekstElement doelelement;
	/**
	 * @pre | tekstinhoud != null 
	 * @post | getDoelElement() == null 
	 * @post | getTekstInhoud() == tekstinhoud
	 */
	public Hyperlink(String tekstinhoud) {
		super(tekstinhoud);
		doelelement = null;
	}
	/**
	 * @peerObject
	 */
	public HypertekstElement getDoelElement() {
		return doelelement;
	}
	/**
	 * @pre | doel != null 
	 * @mutates_properties | doel.getVerwijzingen(), getDoelElement()
	 * @post | doel.getVerwijzingen().equals(LogicalSet.plus(old(doel.getVerwijzingen()), this))
	 * @post | getDoelElement().equals(doel)
	 */
	public void addDoelElement(HypertekstElement doel) {
		if (doelelement != null) {
			throw new IllegalArgumentException();
		}
		doelelement = doel;
		doel.verwijzingen.add(this);
		
	}
	/**
	 * @post | getDoelElement() == null
	 */
	public void clearLink() {
		if (doelelement != null) {
			doelelement.verwijzingen.remove(this);
			doelelement = null;
		}
	}
	@Override
	public boolean equalsContent(HypertekstElement other) {
		return (super.equals(other) && other instanceof Hyperlink h && h.getDoelElement().equals(doelelement));
	}
	/**
	 * @throws IllegalArgumentException | buffer == null
	 * @mutates | buffer
	 * @inspects | this 
	 * @post | result == getTekstInhoud().length() + 2
	 * @post | result <= buffer.length || Arrays.equals(buffer, old(buffer.clone()))
	 * @post | result > buffer.length || Arrays.equals(buffer, result, buffer.length, old(buffer.clone()), result+2, buffer.length)
	 * @post | result > buffer.length || Arrays.equals(buffer, 0, result, ("_" + getTekstInhoud()+ "_").toCharArray() , 0, result)
	 * 
	 */
	@Override
	public int getTekstueleVoorstellingLength(char[] buffer) {
		if (buffer == null) {
			throw new IllegalArgumentException() ;
		}
		if (buffer.length >= tekstinhoud.length() +2) {
			buffer[0] = '_';
			tekstinhoud.getChars(0, tekstinhoud.length(), buffer, 1);
			buffer[tekstinhoud.length()] = '_';
		}
		return tekstinhoud.length()+2;
	}
}
