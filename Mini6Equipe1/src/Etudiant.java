
/**
 * Classe qui represente un etudiant (nom et annee d'etudes)
 * @author Caroline Houle
 *
 */
public class Etudiant {
	/** le nom de l'etudiant **/
	private String nom;
	/** l'annee d'etude de l'etudiant **/
	private int annee;
	/** l'age de l'etudiant **/
	private int age;
	/**
	 * Cree un nouvel etudiant a partir de son nom et de son
	 * annee d'etude
	 * @param nom Le nom de l'etudiant
	 * @param annee L'annee d'etude (1 ou 2 pour SIM)
	 */
	public Etudiant(String nom, int annee, int age) {
		this.nom = nom;
		this.annee = annee;
		this.age = age;
	}

	/**
	 * Retourne le nom de l'etudiant
	 * @return Le nom de l'etudiant
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * Retourne l'annee d'etude de l'etudiant (1 ou 2 en SIM)
	 * @return L'annee d'etude de l'etudiant (1 ou 2 en SIM)
	 */
	public int getAnnee() {
		return annee;
	}
	/**
	 * Retourne l'age de l'etudiant
	 * @return L'age de l'etudiant
	 */
	//Michel Vuu
	public int getAge() {
		return age;
	}
}
