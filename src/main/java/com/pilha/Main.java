package com.pilha;

public class Main {

    public static void main(String[] args) {
        MinMaxStack stack = new MinMaxStack();

        System.out.println("=== PILHA MÍNIMA E MÁXIMA ===\n");

        // Inserções
        int[] valores = {5, 3, 8, 1, 6, -2, 4};
        for (int v : valores) {
            stack.push(v);
            System.out.printf("push(%-3d) | pilha: %-25s | min: %-4d | max: %d%n",
                    v, stack, stack.min(), stack.max());
        }

        System.out.println();

        // Remoções
        while (!stack.isEmpty()) {
            int removido = stack.pop();
            if (stack.isEmpty()) {
                System.out.printf("pop() -> %-3d | pilha: %-25s | min: %-4s | max: %s%n",
                        removido, "[]", "-", "-");
            } else {
                System.out.printf("pop() -> %-3d | pilha: %-25s | min: %-4d | max: %d%n",
                        removido, stack, stack.min(), stack.max());
            }
        }
    }
}