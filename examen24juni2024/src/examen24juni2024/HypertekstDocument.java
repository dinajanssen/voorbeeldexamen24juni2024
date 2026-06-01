package examen24juni2024;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HypertekstDocument {
	/**
	 * @peerObjects
	 */
	List<HypertekstElement> elementen;
	
	public HypertekstDocument() {
		elementen = new ArrayList<HypertekstElement>();
	}
	
	public List<HypertekstElement> getElementen() {
		return List.copyOf(elementen);
	}
	
	public void addElement(HypertekstElement element) {
		elementen.add(element);
		element.doc = this;
	}
	
	
	
}
