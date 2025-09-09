//
// Name: Ang, Kenneth
// Project: #1
// Due: 2-18-2025
// Course: cs-2400-03-sp25
//
// Description:
// The LinkedBag implements methods for the Bag interface using Linked Data.
// Will create objects of Nodes that will be able to store the date and point to other data making a chain, allowing for flexibility.


class LinkedBag <T> implements BagInterface<T> {


    private Node firstNode; // reference to first node
    private int numberOfEntries;

    public LinkedBag() {
        firstNode = null;
        numberOfEntries = 0;
    }

    @Override
    public int getCurrentSize() {
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        return numberOfEntries==0;
    }

    @Override
    public boolean add(T newEntry) {
        Node newNode = new Node(newEntry);
		newNode.next = firstNode;	// Make new node reference rest of chain, new node is assigned to previous node 
									// (firstNode is null if chain is empty), first pointer goes to the newest node
		firstNode = newNode; 		// New node is at beginning of chain
		numberOfEntries++;
		return true;
    }

    @Override
    public T remove() {
        T result = null;

		if (firstNode != null) {
			result = firstNode.data;
			firstNode = firstNode.next; // Remove first node from chain
			numberOfEntries--;
		}// end if
		return result;
    }

    @Override
    public boolean remove(T anEntry) {

    Node ref = getReferenceTo(anEntry);
    if (ref!= null){
        ref.data = firstNode.data;
        remove();
        return true;
     }
    else {
        return false;
      }
        
    }

    @Override
    public void clear() {
		while (!isEmpty())
			remove();
	}

    
    @Override
    public int getFrequencyOf(T anEntry) {
		int frequency = 0;
		int loopCounter = 0;
		Node currentNode = firstNode;

		while (loopCounter < numberOfEntries && currentNode != null) {
			if (anEntry.equals(currentNode.data)) {
				frequency++;
			} // end if
			loopCounter++;
			currentNode = currentNode.next;
		} // end while
		return frequency;
	} // end getFrequencyOf


    @Override
    public boolean contains(T anEntry) {
        boolean found = false;
		Node currentNode = firstNode;
		while (!found && currentNode != null) {
			if (anEntry.equals(currentNode.data)) {
				found = true;
			} 
			else {
		currentNode = currentNode.next;
			}
		} // end while
		return found;
 	} // end contains


    @Override
    public T[] toArray() {
        @SuppressWarnings("unchecked")
		T[] result = (T[])new Object[numberOfEntries]; // Unchecked cast

		int index = 0;
		Node currentNode = firstNode;

		while ((index < numberOfEntries) && (currentNode != null)) {
		 	result[index] = currentNode.data;
			index++;
			currentNode = currentNode.next;
		} // end while
		return result;
		} // end toArray

        
    private class Node {
        private T data; // Entry in bag
        private Node next; // Link to next node

        private Node (T dataPortion) {
            this(dataPortion, null);
        } 
        
        private Node (T dataPortion, Node nextNode) {
            data = dataPortion;
            next = nextNode;
            } 
        } 

		private Node getReferenceTo(T anEntry)
		{
			boolean found = false;
			Node currentNode = firstNode;

			while (!found && currentNode != null) {
				if (anEntry.equals(currentNode.data)) {
				found = true;
			} 

			else {
				currentNode = currentNode.next;
			 }
		 } // end while
			return currentNode;
		} // end getReferenceTo
		

}