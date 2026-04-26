package main;
import service.Estoque;
import ui.MenuConsole;

public class Main {
    public static void main(String[] args) {
        Estoque meuEstoque = new Estoque();
        
        MenuConsole menu = new MenuConsole(meuEstoque);
        menu.iniciar();
    }
}
