package examen24juni2024;

import java.util.HashSet;
import java.util.Set;

import logicalcollections.LogicalList;

/**
 * @invar | getDocument() == null || getDocument().getElementen().contains(this)
 * @invar | getTekstInhoud() != null
 */
public abstract class HypertekstElement {
	/**
	 * @peerObject
	 * @invar | doc == null || doc.elementen.contains(this)
	 */
	HypertekstDocument doc;
	/**
	 * @invar | tekstinhoud != null
	 */
	final String tekstinhoud;
	/**
	 * @representationObject
	 * @peerObjects
	 * @invar | verwijzingen.stream().allMatch(v -> v != null) 
	 * @invar | verwijzingen.stream().allMatch(v -> v.doelelement.equals(this))
	 * 
	 */
	final Set<Hyperlink> verwijzingen = new HashSet<Hyperlink>();
	/**
	 * @peerObject
	 */
	public HypertekstDocument getDocument() {
		return doc;
	}

	public HypertekstElement(String tekstinhoud) {
		this.tekstinhoud = tekstinhoud;
		doc = null;
	}
	/**
	 * @post | result != null 
	 */
	public String getTekstInhoud() {
		return tekstinhoud;
	}
	/**
	 * @creates | result
	 * @post | result.stream().allMatch(v -> v != null)
	 * @post | result.stream().allMatch(v -> v.getDoelElement().equals(this))
	 */
	public Set<Hyperlink> getVerwijzingen() {
		return new HashSet<Hyperlink>(verwijzingen);
	}
	/**
	 * @pre | getDocument() != null 
	 * @mutates_properties | getDocument(), getDocument().getElementen()
	 * @post | getDocument() == null
	 * @post | old(getDocument()).getElementen().equals(LogicalList.minus(old(getDocument().getElementen()), this))
	 * 
	 */
	public void removeDocument() {
		doc.elementen.remove(this);
		doc = null;
			
	}
	
	public boolean equalsContent(HypertekstElement other) {
		return other.getTekstInhoud() == tekstinhoud; 
	}
	/**
	 * @throws IllegalArgumentException | buffer == null
	 * @mutates | buffer 
	 * @inspects | this 
	 * @post | result == getTekstInhoud().length() || result == getTekstInhoud().length() + 2
	 */
	public abstract int getTekstueleVoorstellingLength(char[] buffer);

}
