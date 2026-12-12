public static void main(String[] args) {
    Stack stack = new Stack();
    stack.push(10);
    stack.push(20);
    stack.push(30);
    System.out.println("Верхний элемент: " + stack.pop());
    System.out.println("Верхний элемент: " + stack.pop());

    System.out.println("Стек пустой: " + stack.isEmpty());

    stack.clear();

    System.out.println("После очистки стек пустой: " + stack.isEmpty());
}