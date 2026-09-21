// declares the queue class.
public class Queue {
	// stores the queue elements.
	private int[] elements;
	// stores the index of the front element.
	private int front;
	// stores the index where the next element is added.
	private int rear;
	// stores the number of elements in the queue.
	private int size;

	// creates an empty queue.
	public Queue() {
		// creates storage for ten elements.
		elements = new int[10];
		// starts the front index at zero.
		front = 0;
		// starts the rear index at zero.
		rear = 0;
		// starts the queue size at zero.
		size = 0;
	}

	// adds a value to the rear of the queue.
	public void enqueue(int value) {
		// checks whether the queue is full.
		if (size == elements.length) {
			// creates an array with double capacity.
			int[] expanded = new int[elements.length * 2];
			// copies elements in queue order.
			for (int i = 0; i < size; i++) {
				// copies one circularly stored element.
				expanded[i] = elements[(front + i) % elements.length];
			}
			// replaces the old array with the larger array.
			elements = expanded;
			// resets the front index after expansion.
			front = 0;
			// places the rear index after the existing elements.
			rear = size;
		}

		// stores the value at the rear index.
		elements[rear] = value;
		// advances the rear index circularly.
		rear = (rear + 1) % elements.length;
		// increases the number of stored elements.
		size++;
	}

	// removes and returns the front value.
	public int dequeue() {
		// checks whether the queue is empty.
		if (size == 0) {
			// reports that no value can be removed.
			throw new IllegalStateException("Queue is empty");
		}

		// saves the front value.
		int value = elements[front];
		// clears the removed array position.
		elements[front] = 0;
		// advances the front index circularly.
		front = (front + 1) % elements.length;
		// decreases the number of stored elements.
		size--;
		// returns the removed value.
		return value;
	}

	// returns the front value without removing it.
	public int peek() {
		if (size == 0) {
			throw new IllegalStateException("Queue is empty");
		}
		return elements[front];
	}

	// returns whether the queue is full.
	public Boolean isFull() {
		return size == elements.length;
	}

	// returns whether the queue is empty.
	public Boolean isEmpty() {
		return size == 0;
	}

	// converts the queue contents to text.
	@Override
	// marks this method as overriding the object method.
	public String toString() {
		// creates an array for the active values.
		int[] values = new int[size];
		// visits each queue position in order.
		for (int i = 0; i < size; i++) {
			// copies a circularly stored value.
			values[i] = elements[(front + i) % elements.length];
		}
		// returns the formatted queue contents.
		return "Queue: " + java.util.Arrays.toString(values);
	}

	// enqueues a value and displays the queue.
	static void showEnqueue(Queue queue, int value) {
		// adds the supplied value.
		queue.enqueue(value);
		// displays the enqueue operation.
		System.out.println("Enqueued: " + value);
		// displays the current queue.
		System.out.println(queue);
	}

	// dequeues a value and displays the queue.
	static void showDequeue(Queue queue) {
		// removes the front value.
		int value = queue.dequeue();
		// displays the dequeue operation.
		System.out.println("Dequeued: " + value);
		// displays the current queue.
		System.out.println(queue);
	}

	// starts program execution.
	public static void main(String[] args) {
		// creates an empty queue.
		Queue queue = new Queue();
		// demonstrates adding nine.
		showEnqueue(queue, 9);
		// demonstrates adding fourteen.
		showEnqueue(queue, 14);
		// demonstrates adding four.
		showEnqueue(queue, 4);
		// demonstrates adding two.
		showEnqueue(queue, 2);

		// demonstrates removing the first value.
		showDequeue(queue);
		// demonstrates removing the second value.
		showDequeue(queue);
		System.out.println("Peek: " + queue.peek());
		System.out.println("Is full: " + queue.isFull());
		System.out.println("Is empty: " + queue.isEmpty());
	}
}