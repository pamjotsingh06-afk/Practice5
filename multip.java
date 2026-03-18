
/**
 * Décrivez votre classe multip ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class multip
{
    // variables d'instance - remplacez l'exemple qui suit par le vôtre
    private int x;

    /**
     * Constructeur d'objets de classe multip
     */
    public multip()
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
    public void multipesOfFive()
    {
        // Insérez votre code ici
         int num = 10;
         while(num <= 95){
             if(num % 5 ==0){
                 System.out.println(num);
             }
             num ++;
         }
    }
}