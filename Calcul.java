public class Ex9 {
    public static void main(String[] args) {

        ///////Vérifier l'existance des arguments
        if (args.length < 2) {
            System.out.println("Veuillez fournir deux entiers : X et n.");
            return;
        }

        /////////////////Convertir les arguments en entiers
        int X = Integer.parseInt(args[0]);
        int n = Integer.parseInt(args[1]);

        ///////////Vérifier que X et n sont pas positifs ou nuls
        if (X < 0 || n < 0) {
            System.out.println("X et n doivent être des entiers positifs ou nuls.");
            return;
        
        //////////////Calcul de X puissance n
        long resultat = 1; // utiliser long pour éviter les débordements pour n grand
        for (int i = 1; i <= n; i++) {
            resultat *= X;
        }
        ///////////Afficher le résultat
        System.out.println(X + " puissance " + n + " = " + resultat);
    }
}