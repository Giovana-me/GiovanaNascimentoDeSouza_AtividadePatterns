public class MainB {
    public static void main(String[] args) {

        Computador computadorSimples = new ComputadorBuilder()
                .setProcessador("Intel Core i5")
                .setMemoriaRAM("8GB")
                .setArmazenamento("256GB SSD")
                .build();

        Computador computadorGamer = new ComputadorBuilder()
                .setProcessador("Intel Core i9")
                .setMemoriaRAM("32GB")
                .setArmazenamento("1TB SSD")
                .setPlacaVideo("NVIDIA RTX 4070")
                .build();

        System.out.println("=== Computador Simples ===");
        System.out.println(computadorSimples);

        System.out.println();

        System.out.println("=== Computador Gamer ===");
        System.out.println(computadorGamer);
    }
}
