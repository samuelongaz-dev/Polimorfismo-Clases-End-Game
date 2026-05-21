public class Main {

    public static void main(String[] args) {

        Heroe blackPanther = new Heroe(
                "Black Panther",
                "Rey de Wakanda",
                "Garras de vibranium"
        );

        Villano galactus = new Villano(
                "Galactus",
                "Devorador de mundos",
                "Silver Surfer"
        );

        Avenger ironMan = new Avenger(
                "Tony Stark",
                "Genio multimillonario",
                "Mark 42",
                "Prime"
        );

        Thanos thanos = new Thanos(
                "Thanos",
                "Titan loco",
                "Orden Negra",
                "Infinity Gauntlet"
        );

        Personaje[] personajes = {
                blackPanther,
                galactus,
                ironMan,
                thanos
        };

        for (Personaje p : personajes) {
            p.atacar();
        }

        System.out.println();

        ironMan.reunirse();

        thanos.chasquearDedos();
    }
}