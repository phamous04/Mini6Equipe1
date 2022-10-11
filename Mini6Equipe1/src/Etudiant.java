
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
	
	/**
	 * Cree un nouvel etudiant a partir de son nom et de son
	 * annee d'etude
	 * @param nom Le nom de l'etudiant
	 * @param annee L'annee d'etude (1 ou 2 pour SIM)
	 */
	public Etudiant(String nom, int annee) {
		this.nom = nom;
		this.annee = annee;
	}

	/**
	 * Retourne le nom de l'etudiant
	 * @return Le nom de l'etudiant
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * Retourne l'annee d'etude de l'etudiamt (1 ou 2 en SIM)
	 * @return L'annee d'etude de l'etudiamt (1 ou 2 en SIM)
	 */
	public int getAnnee() {
		return annee;
	}
	
}
