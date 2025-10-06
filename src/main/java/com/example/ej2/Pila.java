package com.example.ej2;

import java.util.Stack;

public class Pila {
    private Stack<Character> pila;


    private int parentesis;
    private int llaves;
    private int corchetes;

    public Pila() {
        pila = new Stack<Character>();
        parentesis = 0;
        llaves = 0;
        corchetes = 0;
    }

    public boolean esVacia() {
        return pila.isEmpty();
    }

    public void push(Character c) {
        pila.push(c);
    }

    public Character pop() throws Exception {
        if (esVacia())
            throw new Exception("No balanceada");
        return pila.pop();
    }


    public boolean balanceada(String cadena) throws Exception {
        Pila p1 = new Pila();


        parentesis = 0;
        llaves = 0;
        corchetes = 0;

        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);


            if (c == '(') {
                parentesis++;
                p1.push(c);
            } else if (c == '{') {
                llaves++;
                p1.push(c);
            } else if (c == '[') {
                corchetes++;
                p1.push(c);
            }

            else if (c == ')') {
                if (p1.pop() != '(') return false;
            } else if (c == '}') {
                if (p1.pop() != '{') return false;
            } else if (c == ']') {
                if (p1.pop() != '[') return false;
            }
        }


        return p1.esVacia();
    }


    public int getParentesis() {
        return parentesis;
    }

    public int getLlaves() {
        return llaves;
    }

    public int getCorchetes() {
        return corchetes;
    }
}
