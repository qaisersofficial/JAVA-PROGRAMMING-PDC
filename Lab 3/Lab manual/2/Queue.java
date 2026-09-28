public class Queue {
	private int[] elements;
	private int front;
	private int rear;
	private int size;

	public Queue() {
		elements = new int[10];
		front = 0;
		rear = 0;
		size = 0;
	}

	public void enqueue(int value) {
		if (size == elements.length) {
			int[] expanded = new int[elements.length * 2];
			for (int i = 0; i < size; i++) {
				expanded[i] = elements[(front + i) % elements.length];
			}
			elements = expanded;
			front = 0;
			rear = size;
		}

		elements[rear] = value;
		rear = (rear + 1) % elements.length;
		size++;
	}

	public int dequeue() {
		if (size == 0) {
			throw new IllegalStateException("Queue is empty");
		}

		int value = elements[front];
		elements[front] = 0;
		front = (front + 1) % elements.length;
		size--;
		return value;
	}

	public int peek() {
		if (size == 0) {
			throw new IllegalStateException("Queue is empty");
		}
		return elements[front];
	}

	public Boolean isFull() {
		return size == elements.length;
	}

	public Boolean isEmpty() {
		return size == 0;
	}

	@Override
	public String toString() {
		int[] values = new int[size];
		for (int i = 0; i < size; i++) {
			values[i] = elements[(front + i) % elements.length];
		}
		return "Queue: " + java.util.Arrays.toString(values);
	}

	static void showEnqueue(Queue queue, int value) {
		queue.enqueue(value);
		System.out.println("Enqueued: " + value);
		System.out.println(queue);
	}

	static void showDequeue(Queue queue) {
		int value = queue.dequeue();
		System.out.println("Dequeued: " + value);
		System.out.println(queue);
	}

	public static void main(String[] args) {
		Queue queue = new Queue();
		showEnqueue(queue, 9);
		showEnqueue(queue, 14);
		showEnqueue(queue, 4);
		showEnqueue(queue, 2);

		showDequeue(queue);
		showDequeue(queue);
		System.out.println("Peek: " + queue.peek());
		System.out.println("Is full: " + queue.isFull());
		System.out.println("Is empty: " + queue.isEmpty());
	}
}