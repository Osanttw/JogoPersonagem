public class Main {

    public static void main(String[] args) {

        Persona personagem = new Persona("SIXCHARIOT");

        System.out.println("Nome: " + personagem.getNome());
        System.out.println("Vida: " + personagem.getVida());
        System.out.println("Energia: " + personagem.getEnergia());
        System.out.println("Nivel: " + personagem.getNivel());
        System.out.println("Status: " + personagem.getStatus());

        System.out.println();

        personagem.atacar();

        System.out.println("Energia: " + personagem.getEnergia());

        personagem.receberDano(50);

        System.out.println("Vida: " + personagem.getVida());
        System.out.println("Status: " + personagem.getStatus());

        personagem.descansar();

        System.out.println("Energia depois de descansar: " + personagem.getEnergia());

        personagem.receberDano(50);

        System.out.println("Vida: " + personagem.getVida());
        System.out.println("Status: " + personagem.getStatus());
    }
}