package z4;

class PopulationInformer {

    public static String getPopulationPercent(Continent continent) {
        return switch (continent) {
            case Continent.ASIA -> "59.5%";
            case Continent.AFRICA -> "16.9%";
            case Continent.NORTH_AMERICA -> "7.7%";
            case Continent.SOUTH_AMERICA -> "5.6%";
            case Continent.ANTARCTICA -> "<0.1%";
            case Continent.EUROPE -> "9.7%";
            case Continent.AUSTRALIA -> "0.5%";
            default -> "Такого материка не существует.";
        };
    }
}

enum Continent {
    ASIA,
    AFRICA,
    NORTH_AMERICA,
    SOUTH_AMERICA,
    ANTARCTICA,
    EUROPE,
    AUSTRALIA
}



