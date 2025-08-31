import java.util.Scanner;

public class DynamicArrayLinkedList {

    public int[] arr;   // [value, next, value, next, ...]
    public int cap;
    public int size;
    public int head;
    public int tail;
    public int free;

    public DynamicArrayLinkedList(int c) {
        if (c < 1) c = 4;
        cap = c;
        arr = new int[cap * 2];
        for (int i = 0; i < cap - 1; i++) {
            setNext(i, i + 1);
        }
        setNext(cap - 1, -1);
        free = 0;
        head = -1;
        tail = -1;
        size = 0;
    }

    // add at tail
    public void add(int val) {
        int idx = alloc();
        setVal(idx, val);
        setNext(idx, -1);

        if (size == 0) {
            head = tail = idx;
        } else {
            setNext(tail, idx);
            tail = idx;
        }
        size++;
    }

    // look at head
    public int peek() {
        if (size == 0) return -1;
        return getVal(head);
    }

    // remove head
    public int poll() {
        if (size == 0) return -1;
        int idx = head;
        int out = getVal(idx);
        head = getNext(idx);
        if (head == -1) tail = -1;
        freeNode(idx);
        size--;
        return out;
    }

    // remove tail
    public int pop() {
        if (size == 0) return -1;
        if (head == tail) {
            int out = getVal(head);
            freeNode(head);
            head = tail = -1;
            size = 0;
            return out;
        }
        int prev = head;
        while (getNext(prev) != tail) {
            prev = getNext(prev);
        }
        int out = getVal(tail);
        freeNode(tail);
        tail = prev;
        setNext(tail, -1);
        size--;
        return out;
    }

    // -------- helpers ----------
    public int alloc() {
        if (free == -1) grow();
        int idx = free;
        free = getNext(idx);
        setNext(idx, -1);
        return idx;
    }

    public void freeNode(int idx) {
        setNext(idx, free);
        free = idx;
    }

    public void grow() {
        int old = cap;
        int newCap = old * 2;
        int[] newArr = new int[newCap * 2];
        System.arraycopy(arr, 0, newArr, 0, old * 2);
        for (int i = old; i < newCap - 1; i++) {
            newArr[i * 2 + 1] = i + 1;
        }
        newArr[(newCap - 1) * 2 + 1] = free;
        arr = newArr;
        cap = newCap;
        free = old;
    }

    public int getVal(int idx) { return arr[idx * 2]; }
    public void setVal(int idx, int v) { arr[idx * 2] = v; }
    public int getNext(int idx) { return arr[idx * 2 + 1]; }
    public void setNext(int idx, int n) { arr[idx * 2 + 1] = n; }

    // -------- menu ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DynamicArrayLinkedList list = new DynamicArrayLinkedList(2);

        while (true) {
            System.out.println("\nChoose option:");
            System.out.println("1. Add");
            System.out.println("2. Peek");
            System.out.println("3. Poll");
            System.out.println("4. Pop");
            System.out.println("5. Exit");
            System.out.print("\nEnter: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter value: ");
                    int v = sc.nextInt();
                    list.add(v);
                    System.out.println("Added " + v);
                    break;
                case 2:
                    int peekVal = list.peek();
                    if (peekVal == -1)
                        System.out.println("value doesn't exist");
                    else
                        System.out.println("Peek = " + peekVal);
                    break;
                case 3:
                    int pollVal = list.poll();
                    if (pollVal == -1)
                        System.out.println("value doesn't exist");
                    else
                        System.out.println("Poll = " + pollVal);
                    break;
                case 4:
                    int popVal = list.pop();
                    if (popVal == -1)
                        System.out.println("value doesn't exist");
                    else
                        System.out.println("Pop = " + popVal);
                    break;
                case 5:
                    System.out.println("Exit...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}