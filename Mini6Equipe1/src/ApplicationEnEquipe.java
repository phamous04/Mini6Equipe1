import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;

import javax.swing.JButton;

/**
 * Cette application sert de canevas pour pratiquer la structuration adequate du
 * code dans un contexte de travail en equipe, ainsi que la gestion des conflits
 * sur GitLab.
 * 
 * @author Caroline Houle
 * @author Natael Lavoie
 * @author Nokto Lapointe
 * @author Michel Vuu
 * @author Huu Tin Pham
 *
 */
public class ApplicationEnEquipe extends JFrame {
	/** no d'identification de la clase **/
	private static final long serialVersionUID = 1L;
	/** le panel de fonc de la fenetre **/
	private JPanel contentPane;
	/** tourniquet pour le premier nombre de l'addition **/
	private JSpinner spnNombre1;
	/** tourniquet pour le deuxieme nombre de l'addition **/
	private JSpinner spnNombre2;
	/** etiquette pour afficher la reponse de l'addition **/
	private JLabel lblNombreReponse;
	/** liste deroulante pour le no de l'etudiant a choisir */
	private JComboBox<String> cbxNoEtudiant;
	/** etiquettepour afficher pour le nom **/
	private JLabel lblNomEtudiant;
	/** etiquette pour afficher l'annee **/
	private JLabel lblAnneeEtudiant;
	/** case a cocher pour le pepperoni sur la pizza **/
	private JCheckBox chckbxPepperoni;
	/** case a cocher pour les champiognons sur la pizza **/
	private JCheckBox chckbxChampignons;
	/** etiquette pour le prix final de la pizza **/
	private JLabel lblPrixFinalPizza;
	/** curseur pour la quantite de rouge **/
	private JSlider sldRouge;
	/** curseur pour la quantite de vert **/
	private JSlider sldVert;
	/** curseur pour la quantite de bleu **/
	private JSlider sldBleu;
	/** etiquette pour afficher la couleur **/
	private JLabel lblTestDeCouleur;
	/** le tableau destine a contenir une liste d'etudiants */
	private ArrayList<Etudiant> lesEtudiants;

	/** Le prix total de la pizza **/
	private int prixTotalPizza = 10;

	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JRadioButton rdbtnPizzaPetite;
	private JLabel lblInformationPizz;

	/** le panel animer avec un image */
	AnimationPanel animationPanel = null;
	private JLabel lblAgeEtudiant;

	/**
	 * Demarrage de l'application
	 */
	// Caroline Houle
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ApplicationEnEquipe frame = new ApplicationEnEquipe();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Constructeur: creation, placement et gestion des caracteristiques de
	 * l'interface graphique de l'application et ajout des ecouteurs
	 */
	// Caroline Houle
	public ApplicationEnEquipe() {
		initialisation();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 707, 668);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panelAddition = new JPanel();
		panelAddition.setBorder(new TitledBorder(
				new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)),
				"Addition de deux entiers", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelAddition.setBounds(26, 33, 307, 80);
		contentPane.add(panelAddition);
		panelAddition.setLayout(null);

		spnNombre1 = new JSpinner();
		spnNombre1.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				setReponse();
			}
		});
		spnNombre1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		spnNombre1.setBounds(10, 28, 46, 20);
		panelAddition.add(spnNombre1);

		spnNombre2 = new JSpinner();
		spnNombre2.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				setReponse();
			}
		});
		spnNombre2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		spnNombre2.setBounds(100, 28, 40, 20);
		panelAddition.add(spnNombre2);

		lblNombreReponse = new JLabel("0");
		lblNombreReponse.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreReponse.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNombreReponse.setBounds(171, 31, 46, 14);
		panelAddition.add(lblNombreReponse);

		JLabel lblPlus = new JLabel("+");
		lblPlus.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPlus.setBounds(66, 31, 24, 14);
		panelAddition.add(lblPlus);

		JLabel lblEgal = new JLabel("=");
		lblEgal.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblEgal.setBounds(150, 31, 24, 14);
		panelAddition.add(lblEgal);

		JButton btnReponse = new JButton("Réponse");
		btnReponse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, "La somme de " + spnNombre1.getValue() + " + "
						+ spnNombre2.getValue() + " est égal à " + lblNombreReponse.getText());

			}
		});
		btnReponse.setBounds(205, 29, 92, 20);
		panelAddition.add(btnReponse);

		JPanel panelEtudiants = new JPanel();
		panelEtudiants.setBorder(new TitledBorder(
				new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)),
				"Affichage d'un \u00E9tudiant", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelEtudiants.setBounds(26, 124, 310, 122);
		contentPane.add(panelEtudiants);
		panelEtudiants.setLayout(null);

		cbxNoEtudiant = new JComboBox<String>();
		cbxNoEtudiant.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				michelAffichageEtudiant();
			}
		});
		cbxNoEtudiant.setBounds(249, 23, 32, 22);
		panelEtudiants.add(cbxNoEtudiant);
		cbxNoEtudiant.setModel(new DefaultComboBoxModel<String>(new String[] { "0", "1", "2" }));

		JLabel lblTexteChoisir = new JLabel("Choisir le no. s\u00E9quentiel de l'\u00E9tudiant:");
		lblTexteChoisir.setBounds(10, 27, 229, 14);
		panelEtudiants.add(lblTexteChoisir);

		JLabel lblTxtNom = new JLabel("Nom:");
		lblTxtNom.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblTxtNom.setBounds(10, 52, 46, 14);
		panelEtudiants.add(lblTxtNom);

		lblNomEtudiant = new JLabel("?");
		lblNomEtudiant.setForeground(Color.BLUE);
		lblNomEtudiant.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNomEtudiant.setBounds(55, 52, 124, 14);
		panelEtudiants.add(lblNomEtudiant);

		JLabel lblTxtAnnee = new JLabel("Année:");
		lblTxtAnnee.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblTxtAnnee.setBounds(10, 72, 56, 14);
		panelEtudiants.add(lblTxtAnnee);

		lblAnneeEtudiant = new JLabel("?");
		lblAnneeEtudiant.setForeground(Color.BLUE);
		lblAnneeEtudiant.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblAnneeEtudiant.setBounds(65, 72, 32, 14);
		panelEtudiants.add(lblAnneeEtudiant);

		JLabel lblNewLabel = new JLabel("Âge:");
		lblNewLabel.setBounds(10, 97, 46, 14);
		panelEtudiants.add(lblNewLabel);

		lblAgeEtudiant = new JLabel("?");
		lblAgeEtudiant.setForeground(Color.BLUE);
		lblAgeEtudiant.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblAgeEtudiant.setBounds(44, 97, 46, 14);
		panelEtudiants.add(lblAgeEtudiant);

		JPanel panelPizza = new JPanel();
		panelPizza.setBorder(new TitledBorder(
				new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)),
				"Calcul du prix d'une pizza", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelPizza.setBounds(30, 257, 303, 142);
		contentPane.add(panelPizza);
		panelPizza.setLayout(null);

		lblInformationPizz = new JLabel("Prix d'une pizza de base : $10");
		lblInformationPizz.setBounds(10, 29, 220, 14);
		panelPizza.add(lblInformationPizz);

		chckbxPepperoni = new JCheckBox("Pepperoni (+3$)");
		chckbxPepperoni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pizzaAvecPepperoni();
			}
		});
		chckbxPepperoni.setBounds(10, 50, 131, 23);
		panelPizza.add(chckbxPepperoni);

		chckbxChampignons = new JCheckBox("Champignons (+2$)");
		chckbxChampignons.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pizzaAvecChampignon();
			}
		});
		chckbxChampignons.setBounds(10, 71, 164, 23);
		panelPizza.add(chckbxChampignons);

		JLabel lblTextePrix = new JLabel("Prix total:");
		lblTextePrix.setForeground(Color.RED);
		lblTextePrix.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTextePrix.setBounds(12, 113, 77, 14);
		panelPizza.add(lblTextePrix);

		lblPrixFinalPizza = new JLabel("10");
		lblPrixFinalPizza.setHorizontalAlignment(SwingConstants.RIGHT);
		lblPrixFinalPizza.setForeground(Color.BLUE);
		lblPrixFinalPizza.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPrixFinalPizza.setBounds(81, 113, 35, 14);
		panelPizza.add(lblPrixFinalPizza);

		JLabel lblSigneDollar = new JLabel("$");
		lblSigneDollar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblSigneDollar.setBounds(129, 113, 46, 14);
		panelPizza.add(lblSigneDollar);

		rdbtnPizzaPetite = new JRadioButton("Petite : $10");
		rdbtnPizzaPetite.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				calculDuPrix();
			}
		});
		rdbtnPizzaPetite.setSelected(true);
		buttonGroup.add(rdbtnPizzaPetite);
		rdbtnPizzaPetite.setBounds(176, 50, 109, 23);
		panelPizza.add(rdbtnPizzaPetite);

		JRadioButton rdbtnPizzaGrande = new JRadioButton("Grande : $15");
		rdbtnPizzaGrande.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				calculDuPrix();
			}
		});
		buttonGroup.add(rdbtnPizzaGrande);
		rdbtnPizzaGrande.setBounds(176, 71, 109, 23);
		panelPizza.add(rdbtnPizzaGrande);

		JPanel panelTestCouleur = new JPanel();
		panelTestCouleur.setBorder(new TitledBorder(
				new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)),
				"Test de couleur", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelTestCouleur.setBounds(369, 44, 289, 351);
		contentPane.add(panelTestCouleur);
		panelTestCouleur.setLayout(null);

		lblTestDeCouleur = new JLabel("");
		lblTestDeCouleur.setBounds(227, 47, 52, 249);
		panelTestCouleur.add(lblTestDeCouleur);
		lblTestDeCouleur.setOpaque(true);
		lblTestDeCouleur.setBackground(Color.BLACK);
		lblTestDeCouleur.setForeground(Color.BLACK);
		lblTestDeCouleur.setHorizontalAlignment(SwingConstants.TRAILING);

		// on declare tout car ils se referenceront mutuellement
		sldRouge = new JSlider();
		sldVert = new JSlider();
		sldBleu = new JSlider();

		sldVert.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				handleColorChanged();
			}
		});

		sldBleu.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				handleColorChanged();
			}
		});

		sldRouge.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				handleColorChanged();
			}
		});
		sldRouge.setBounds(10, 50, 200, 67);
		panelTestCouleur.add(sldRouge);
		sldRouge.setValue(0);
		sldRouge.setFont(new Font("Tahoma", Font.PLAIN, 9));
		sldRouge.setMajorTickSpacing(50);
		sldRouge.setPaintTicks(true);
		sldRouge.setPaintLabels(true);
		sldRouge.setMaximum(255);

		JLabel lblTexteB = new JLabel("Quantit\u00E9 de bleu:");
		lblTexteB.setBounds(20, 226, 171, 14);
		panelTestCouleur.add(lblTexteB);

		sldVert.setBounds(10, 148, 200, 67);
		panelTestCouleur.add(sldVert);
		sldVert.setValue(0);
		sldVert.setPaintTicks(true);
		sldVert.setPaintLabels(true);
		sldVert.setMaximum(255);
		sldVert.setMajorTickSpacing(50);
		sldVert.setFont(new Font("Tahoma", Font.PLAIN, 9));

		sldBleu.setBounds(10, 245, 200, 67);
		panelTestCouleur.add(sldBleu);
		sldBleu.setValue(0);
		sldBleu.setPaintTicks(true);
		sldBleu.setPaintLabels(true);
		sldBleu.setMaximum(255);
		sldBleu.setMajorTickSpacing(50);
		sldBleu.setFont(new Font("Tahoma", Font.PLAIN, 9));

		JLabel lblTexteV = new JLabel("Quantit\u00E9 de vert:");
		lblTexteV.setBounds(20, 128, 171, 14);
		panelTestCouleur.add(lblTexteV);

		JLabel lblTexteR = new JLabel("Quantit\u00E9 de rouge:");
		lblTexteR.setBounds(20, 36, 171, 14);
		panelTestCouleur.add(lblTexteR);

		JCheckBox chckbxAnimation = new JCheckBox("Animation ?");
		chckbxAnimation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				animationPanel.setWantAnimation(chckbxAnimation.isSelected());
			}
		});
		chckbxAnimation.setBounds(379, 402, 97, 23);
		contentPane.add(chckbxAnimation);

		animationPanel = new AnimationPanel(OutilsImage.lireImageEtRedimensionner("yastene-adda.jpg", 269, 147));
		animationPanel.setBounds(389, 432, 269, 147);
		contentPane.add(animationPanel);

	} // fin constructeur

	/**
	 * Methode qui cree une collection de quelques etudiants
	 */
	// Caroline Houle
	private void initialisation() {
		lesEtudiants = new ArrayList<Etudiant>();
		Etudiant e1 = new Etudiant("Paul", 3, 19);
		Etudiant e2 = new Etudiant("Julie", 1, 20);
		Etudiant e3 = new Etudiant("Antoine", 2, 18);
		lesEtudiants.add(e1);
		lesEtudiants.add(e2);
		lesEtudiants.add(e3);
	}

	/**
	 * Methode qui met la somme des deux valeurs des tourniquets.
	 */
	// Tin Pham
	private void setReponse() {
		lblNombreReponse.setText(String.valueOf((int) spnNombre1.getValue() + (int) spnNombre2.getValue()));

	}//fin methode

	/**
	 * Methode qui affiche le nom de l'etudiant et l'annee
	 */
	// Michel Vuu
	public void michelAffichageEtudiant() {
		initialisation();
		Etudiant etudiant = lesEtudiants.get((int) cbxNoEtudiant.getSelectedIndex());
		lblNomEtudiant.setText(etudiant.getNom());
		lblAnneeEtudiant.setText(String.valueOf(etudiant.getAnnee()));
		lblAgeEtudiant.setText(String.valueOf(etudiant.getAge()));

	}//fin methode

	/**
	 * Methode qui change la couleur d'un label selon la valeur rgb désiré
	 */
	// Natael Lavoie
	private void handleColorChanged() {
		lblTestDeCouleur.setBackground(new Color(sldRouge.getValue(), sldVert.getValue(), sldBleu.getValue()));

	}//fin methode

	/**
	 * ajoute trois dolars s'il y a des pepperonis sur la pizza ou les enleve quand
	 * il n'y en a pas
	 */
	// Nokto Lapointe
	private void pizzaAvecPepperoni() {
		if (chckbxPepperoni.isSelected()) {
			prixTotalPizza += 3;
		} else {
			prixTotalPizza -= 3;
		}
		lblPrixFinalPizza.setText(prixTotalPizza + "");
	}//fin methode

	/**
	 * ajoute deux dolars s'il y a des champigons sur la pizza ou les enleve quand
	 * il n'y en a pas
	 */
	// Nokto Lapointe
	private void pizzaAvecChampignon() {
		if (chckbxChampignons.isSelected()) {
			prixTotalPizza += 2;
		} else {
			prixTotalPizza -= 2;
		}
		lblPrixFinalPizza.setText(prixTotalPizza + "");
	}//fin methode

	/**
	 * calcul le prix de la pizza selon la taille choisit
	 */
	// Nokto Lapointe
	private void calculDuPrix() {
		if (rdbtnPizzaPetite.isSelected()) {
			prixTotalPizza = 10;
			lblInformationPizz.setText("Prix d'une pizza de base : $" + prixTotalPizza);
		} else {
			prixTotalPizza = 15;
			lblInformationPizz.setText("Prix d'une pizza de base : $" + prixTotalPizza);
		}
		if (chckbxChampignons.isSelected()) {
			prixTotalPizza += 2;
		}
		if (chckbxPepperoni.isSelected()) {
			prixTotalPizza += 3;
		}
		lblPrixFinalPizza.setText(prixTotalPizza + "");

	}//fin methode
}//fin classe
