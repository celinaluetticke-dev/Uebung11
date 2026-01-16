package h1;

public class H1_main {

	public static int distance(Node x, Node y) {
		if (x == y) { 
			return 0;
		}

		return 1 + distance(x.getNext(), y);
	}

	public static void main(String[] args) {

		Node e = new Node(null);
		Node d = new Node(e);
		Node c = new Node(d);
		Node b = new Node(c);
		Node a = new Node(b);

		System.out.println("Distanz von a bis a = " + distance(a, a)); 
		System.out.println("Distanz von a bis b = " + distance(a, b)); 
		System.out.println("Distanz von a bis d = " + distance(a, d)); 
		System.out.println("Distanz von c bis e = " + distance(c, e)); 
	}
}