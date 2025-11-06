import java.util.*;

public class Main {
    public static void main(String[] args) {
        /* stack = LIFO data structure. Last-In first out
        stores objects into a sort of "vertical tower"
        push() to add to the top
        pop() to remove from the top */
        Stack<String> stack = new Stack<String>();

        stack.push("Minecraft");
        stack.push("Skyrim");
        stack.push("Arma");
        stack.push("Total War");
        // System.out.println(stack.peek()); // object at top of stack
        // System.out.println(stack.search("Arma"));




        /* Queue = FIFO data structure. First in first out (ex. A line of people
        A collection designed for holding elements prior to processing
        Linear data structure
        add =      enqueue, offer()
        remove =   dequeue, poll() */

        Queue<String> queue = new LinkedList<String>();

        queue.offer("Karen");
        queue.offer("Chad");
        queue.offer("Steve");
        queue.offer("Harold");

        // System.out.println(queue.peek());
        queue.poll();
        queue.poll();
        queue.poll();
        queue.poll();
        // System.out.println(queue);




        /* Priority Queue = A FIFO data structure that serves elements
                            with the highest priorities first
                            before elements with lower priority */

    Queue<String> pQueue = new PriorityQueue<>();
    pQueue.offer("B");
    pQueue.offer("C");
    pQueue.offer("A");
    pQueue.offer("F");
    pQueue.offer("D");





    /* LinkedList = stores nodes in 2 parts (data + address)
                    nodes are in non consecutive memory locations
                    Elements are linked using pointers
     */


    LinkedList<String> linkedList = new LinkedList<String>();

    /* linkedList.push("A");
    linkedList.push("B");
    linkedList.push("C");
    linkedList.push("D");
    linkedList.push("F"); */

    linkedList.offer("A");
    linkedList.offer("B");
    linkedList.offer("C");
    linkedList.offer("D");
    linkedList.offer("F");

    linkedList.add(4, "E");
    linkedList.remove("E");
    linkedList.addFirst("0");
    linkedList.addLast("G");

    String first = linkedList.removeFirst();
    String last = linkedList.removeLast();




    DynamicArray dynamicArray = new DynamicArray(5);
    dynamicArray.add("A");
    dynamicArray.add("B");
    dynamicArray.add("C");
    dynamicArray.add("D");
    dynamicArray.add("E");
    dynamicArray.add("F");


    // dynamicArray.insert(0, "X");
    dynamicArray.delete("A");
    dynamicArray.delete("B");
    dynamicArray.delete("C");

    /* System.out.println(dynamicArray);
    System.out.println("Size: " + dynamicArray.size);
    System.out.println("Capacity: " + dynamicArray.capacity);
    System.out.println(dynamicArray.isEmpty());
    System.out.println(dynamicArray.search("C")); */







    LinkedList<Integer> linkedList1 = new LinkedList<>();
    ArrayList<Integer> arrayList1 = new ArrayList<>();

    long startTime;
    long endTime;
    long elapsedTime;

    for (int i = 0; i < 1000000; i++) {
        linkedList1.add(i);
        arrayList1.add(i);
    }

    // LinkedList
    // linkedList1.get(999999);
    linkedList1.remove(999999);
    startTime = System.nanoTime();
    endTime = System.nanoTime();

    elapsedTime = endTime - startTime;

    System.out.println("LinkedList Elapsed Time: " + elapsedTime + " ns");

    // ArrayList
    // arrayList1.get(999999);
    arrayList1.remove(999999);
    startTime = System.nanoTime();
    endTime = System.nanoTime();

    elapsedTime = endTime - startTime;

    System.out.println("ArrayList Elapsed Time: " + elapsedTime + " ns");

    }
}