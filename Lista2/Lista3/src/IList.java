import java.util.Iterator;
import java.util.ListIterator;

// metody z parametrem index rzucaja wyjatkiem IndexOutOfBoundException
// w przypadku bledu zakresu jego wartosci

public interface IList<E> extends Iterable<E> {

	/** dodanie do kolekcji, gdzie - zalezy od typu kolekcji zwraca true, jezli element zostal dodany*/
	boolean add(E value);

	/** dodanie do kolekcji na okreolona pozycje zwraca true, jezli element zostal dodany*/
	boolean add(int index, E value);

	/** czysci kolekcje*/
	void clear();

	/** zwraca, czy kolekcja zawiera podana wartosc*/
	boolean contains(E value);

	/** pobiera (bez usuwania) wartosc spod podanej pozycji*/
	E get(int index);

	/** ustawia nowa wartosc na podanej pozycji, zwraca stara wartosc*/
	E set(int index, E value);

	/** zwraca pozycje podanej wartosci lub -1*/
	int	indexOf(E value);

	/** zwraca, czy kolekcja jest pusta*/
	boolean	isEmpty();

	//** zwraca zwyk�y iterator dla tej kolekcji*/
	Iterator<E>	iterator();

	// zwraca dwukierunkowy iterator dla listy
	ListIterator<E>	listIterator();

	/** usuwa element z podanej pozycji, zwracajac jego wartosc lub null jezli go nie ma*/
	E remove(int index);

	/** usuwa wartosc oraz zwraca true lub zwraca false*/
	boolean	remove(E value);

	/** zwraca liczbe elementow kolekcji*/
	int size();
}
