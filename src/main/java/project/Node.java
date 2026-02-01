package project;

sealed interface Node {
    record Question(String question, Node yes, Node no) implements Node {}
    record Animal(String name) implements Node {}
}