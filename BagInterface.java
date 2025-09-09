//
// Name: Ang, Kenneth
// Project: #1
// Due: 2-18-25
// Course: cs-2400—03-sp25
//
// Description:
// This file defines the BagInterface with method specifications.
//
public interface BagInterface<T> {

    public int getCurrentSize();

    public  boolean isEmpty();

    public boolean add(T newEntry);

    public T remove();

    public boolean remove(T anEntry);

    public void clear();

    public int getFrequencyOf(T anEntry);

    public boolean contains(T anEntry);

    public T[] toArray();	

    
}