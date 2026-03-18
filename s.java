
/**
 * Décrivez votre classe s ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class s
{
    // variables d'instance - remplacez l'exemple qui suit par le vôtre
    private int x;

    /**
     * Constructeur d'objets de classe s
     */
    public s()
    {
        // initialisation des variables d'instance
        x = 0;
    }

    /**
     * Un exemple de méthode - remplacez ce commentaire par le vôtre
     *
     * @param  y   le paramètre de la méthode
     * @return     la somme de x et de y
     */
    public int sum(int a, int b)
    {
        // Insérez votre code ici
        int totalSum = 0;
        if (a < b){
            while(a <= b){
                totalSum += a;
                a++;
            }
        }
        else if (a > b){
            while(b <= a){
                totalSum += b;
                b++;
            }
        }else{
            return a;
        }
        return totalSum;
    }
}