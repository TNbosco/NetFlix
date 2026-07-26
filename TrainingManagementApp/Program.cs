using System;
using System.Collections.Generic;
using GestionFormationsApp;
using System.IO;
using static System.Net.Mime.MediaTypeNames;
using System.Linq;

// 10. Commentaire expliquant pourquoi on ne peut pas instancier directement une classe abstraite. Une classe abstraite ne peut pas être instanciée directement car elle peut contenir des méthodes abstraites (non implémentées). Elle sert de modèle pour les classes dérivées concrètes qui doivent fournir l’implémentation de ces méthodes.


// Test FormationVideo

// 19) Créer un objet FormationVideo
FormationVideo formationVideo = new FormationVideo(
    1,
    "C# Débutant",
    120m,
    "Nadia Tremblay",
    12,
    "FV-001",
    25,
    true
);

// 20) Afficher l’objet avec ToString()
Console.WriteLine(formationVideo.ToString());

// 21) Afficher le type
Console.WriteLine("Type : " + formationVideo.GetTypeFormation());

// 22) Afficher le prix final
Console.WriteLine("Prix final : " + formationVideo.CalculerPrixFinal() + " $");

// 23) Afficher le résumé
Console.WriteLine("Résumé : " + formationVideo.AfficherResume());

Console.WriteLine("----------------------------------");



// Test FormationDirect

// 32) Créer un objet FormationDirect
FormationDirect formationDirect = new FormationDirect(
    3,
    "POO Avancée",
    180m,
    "Sophie Gagnon",
    15,
    "FD-003",
    5,
    true
);

// 33) Afficher ToString()
Console.WriteLine(formationDirect.ToString());

// 34) Afficher le type
Console.WriteLine("Type : " + formationDirect.GetTypeFormation());

// 35) Afficher le prix final
Console.WriteLine("Prix final : " + formationDirect.CalculerPrixFinal() + " $");

// 36) Afficher le résumé
Console.WriteLine("Résumé : " + formationDirect.AfficherResume());

Console.WriteLine("----------------------------------");



// Test FormationCertifiante

// 48) Créer un objet FormationCertifiante
FormationCertifiante formationCertifiante = new FormationCertifiante(
    5,
    "Architecture Logicielle",
    220m,
    "Julie Roy",
    20,
    "FC-005",
    true,
    75m
);

// 49) Afficher ToString()
Console.WriteLine(formationCertifiante.ToString());

// 50) Afficher GetTypeFormation()
Console.WriteLine("Type : " + formationCertifiante.GetTypeFormation());

// 51) Afficher CalculerPrixFinal()
Console.WriteLine("Prix final : " + formationCertifiante.CalculerPrixFinal() + " $");

// 52) Afficher AfficherResume()
Console.WriteLine("Résumé : " + formationCertifiante.AfficherResume());

// 53) Appeler PeutPasserExamen() et afficher Oui / Non
string resultat = formationCertifiante.PeutPasserExamen() ? "Oui" : "Non";
Console.WriteLine("Peut passer l’examen : " + resultat);

Console.WriteLine("----------------------------------");




//Test Etudiant


Etudiant e1 = new Etudiant(1001, "Amine El Idrissi", "amine@college.ca", 20);
Console.WriteLine(e1.ToString());

// =========================
// 61-62 Liste des formations
// =========================
List<Formation> formations = new List<Formation>
        {
            new FormationVideo(1, "C# Débutant", 120m, "Nadia Tremblay", 12, "FV-001", 25, true),
            new FormationVideo(2, "SQL Fondamental", 100m, "Karim Bouchard", 10, "FV-002", 18, false),

            new FormationDirect(3, "POO Avancée", 180m, "Sophie Gagnon", 15, "FD-003", 5, true),
            new FormationDirect(4, "Développement Web", 160m, "Marc Simard", 14, "FD-004", 4, true),

new FormationCertifiante(5, "Architecture Logicielle", 220m, "Julie Roy", 20, "FC-005", true, 75m),
            new FormationCertifiante(6, "Sécurité Informatique", 240m, "Olivier Martin", 18, "FC-006", true, 80m)
        };


// 63-64 Liste des étudiants

List<Etudiant> etudiants = new List<Etudiant>
        {
            new Etudiant(1001, "Amine El Idrissi", "amine@college.ca", 20),
            new Etudiant(1002, "Sara Boulanger", "sara@college.ca", 22),
            new Etudiant(1003, "Lina Haddad", "lina@college.ca", 19)
        };


// 65-66 Polymorphisme

decimal total = 0;
int nbVideo = 0, nbDirect = 0, nbCertif = 0;

foreach (Formation f in formations)
{
    Console.WriteLine("---------------------------------");
    Console.WriteLine("Type : " + f.GetTypeFormation());
    Console.WriteLine("Description : " + f.ToString());

    decimal prixFinal = f.CalculerPrixFinal();
    Console.WriteLine("Prix final : " + prixFinal + " $");

    Console.WriteLine("Résumé : " + f.AfficherResume());

    total += prixFinal;

    if (f is FormationVideo) nbVideo++;
    else if (f is FormationDirect) nbDirect++;
    else if (f is FormationCertifiante) nbCertif++;
}

Console.WriteLine("---------------------------------");

// 67 Coût total

Console.WriteLine("Coût total de toutes les formations : " + total + " $");

// 68 Nombre par type

Console.WriteLine("Nombre de formations vidéo : " + nbVideo);
Console.WriteLine("Nombre de formations en direct : " + nbDirect);
Console.WriteLine("Nombre de formations certifiantes : " + nbCertif);


// Test des exceptions

try
{
    // 74.a Prix négatif
    Formation fInvalide1 = new FormationVideo(
        10,
        "Formation invalide",
        -100m,                    // ❌ prix négatif
        "Test Formateur",
        10,
        "ERR-001",
        5,
        true
    );
}
catch (FormationInvalideException ex)
{
    Console.WriteLine("Erreur de formation : " + ex.Message);

}

try
{


    // 74.b Durée nulle
    Formation fInvalide2 = new FormationDirect(
        11,
        "Formation invalide",
        150m,
        "Test Formateur",
        0,                        // ❌ durée nulle
        "ERR-002",
        3,
        true
    );
}
catch (FormationInvalideException ex)
{
    Console.WriteLine("Erreur de formation : " + ex.Message);
}

try
{
    // 74.c Titre vide
    Formation fInvalide3 = new FormationCertifiante(
        12,
        "",                        // ❌ titre vide
        200m,

"Test Formateur",
        12,
        "ERR-003",
        true,
        50m
    );
}
catch (FormationInvalideException ex)
{
    Console.WriteLine("Erreur de formation : " + ex.Message);
}


// Test de la généricité

// 84) Gestionnaire de formations
Gestionnaire<Formation> gestionnaireFormations = new Gestionnaire<Formation>();

// 85) Ajouter les formations
foreach (Formation f in formations)
{
    gestionnaireFormations.Ajouter(f);
}

// 86) Gestionnaire d’étudiants
Gestionnaire<Etudiant> gestionnaireEtudiants = new Gestionnaire<Etudiant>();

// 87) Ajouter les étudiants
foreach (Etudiant e in etudiants)
{
    gestionnaireEtudiants.Ajouter(e);
}

// 88) Afficher tous les éléments
Console.WriteLine("=== Liste des formations ===");
gestionnaireFormations.AfficherTous();

Console.WriteLine("=== Liste des étudiants ===");
gestionnaireEtudiants.AfficherTous();

// 89) Tester la méthode générique
Console.WriteLine("=== Test de la méthode générique AfficherElement ===");
gestionnaireFormations.AfficherElement<Formation>(formations[0]);
gestionnaireEtudiants.AfficherElement<Etudiant>(etudiants[0]);

Console.WriteLine("----------------------------------");

Func<Formation, bool> prixSuperieurA200 = f => f.CalculerPrixFinal() > 200;

Action<Formation> afficherFormation = f =>
{
    Console.WriteLine(f.ToString());
};
Predicate<Formation> estCertifiante = f => f is FormationCertifiante;

Console.WriteLine("=== Formations avec prix final > 200 ===");

foreach (Formation f in formations)
{
    if (prixSuperieurA200(f))
    {
        Console.WriteLine($"{f.Titre} → {f.CalculerPrixFinal()} $");
    }
}

Console.WriteLine("=== Affichage de toutes les formations ===");

foreach (Formation f in formations)
{
    afficherFormation(f);
}

Console.WriteLine("=== Formations certifiantes ===");

foreach (Formation f in formations)
{
    if (estCertifiante(f))
    {
        Console.WriteLine(f.Titre);
    }
}


// Test des événements
// =========================


// 98) Abonnement à l’événement
gestionnaireFormations.ElementAjoute += message =>
{
    // 99) Message affiché lors du déclenchement
    Console.WriteLine(message);
};

// Ajout d’éléments (déclenche l’événement)
foreach (Formation f in formations)
{
    gestionnaireFormations.Ajouter(f);
}


// 100-106 Tests LINQ avec lambdas
Console.WriteLine("\n=== Tests LINQ avec lambdas ===");

// 100. Lambda : prix final > 200
Func<Formation, bool> filtrePrix = f => f.CalculerPrixFinal() > 200;

// 101. Lambda : durée >= 15
Func<Formation, bool> filtreDuree = f => f.DureeHeures >= 15;

// 102. Lambda : tri par prix final croissant
Func<IEnumerable<Formation>, IEnumerable<Formation>> triPrixCroissant =
    liste => liste.OrderBy(f => f.CalculerPrixFinal());

// 103. Lambda : affichage
Action<Formation> afficher = f => Console.WriteLine(f.AfficherResume());

// 104. Afficher les formations avec prix final > 200
Console.WriteLine("\nFormations avec prix final > 200 :");
formations.Where(filtrePrix).ToList().ForEach(afficher);

// 105. Afficher les formations avec durée >= 15
Console.WriteLine("\nFormations avec durée >= 15 heures :");
formations.Where(filtreDuree).ToList().ForEach(afficher);

// 106. Afficher la liste triée par prix final croissant
Console.WriteLine("\nFormations triées par prix final croissant :");
triPrixCroissant(formations).ToList().ForEach(afficher);


// =========================
// Test surcharge d’opérateurs
// =========================

// Récupération de deux formations
Formation f1 = formations[0]; // ex: FormationVideo
Formation f2 = formations[4]; // ex: FormationCertifiante

// 110. Comparer avec > et <
Console.WriteLine("Comparaison par prix final :");
Console.WriteLine($"{f1.Titre} > {f2.Titre} : {f1 > f2}");
Console.WriteLine($"{f1.Titre} < {f2.Titre} : {f1 < f2}");

// 111. Comparer avec == et !=
Console.WriteLine("Comparaison par Id :");
Console.WriteLine($"{f1.Titre} == {f2.Titre} : {f1 == f2}");
Console.WriteLine($"{f1.Titre} != {f2.Titre} : {f1 != f2}");


// =========================
// BONUS 118 – Recherche
// =========================


if (resultat != null)
    Console.WriteLine("\nFormation trouvée : " + resultat);

Console.WriteLine("\n=== Fin du programme ===");

// 119. Exporter les résultats dans un fichier texte
// =========================

string cheminFichier = "resultats_formations.txt";

using (StreamWriter writer = new StreamWriter(cheminFichier))
{
    writer.WriteLine("=== RÉSULTATS DES FORMATIONS ===");
    writer.WriteLine();

    foreach (Formation f in formations)
    {
        writer.WriteLine("Type : " + f.GetTypeFormation());
        writer.WriteLine("Description : " + f.ToString());
        writer.WriteLine("Prix final : " + f.CalculerPrixFinal() + " $");
        writer.WriteLine("Résumé : " + f.AfficherResume());
        writer.WriteLine("---------------------------------");
    }
}

Console.WriteLine("Export des résultats terminé dans le fichier resultats_formations.txt");


/* 120. SOLID appliqué dans le projet :
 SRP : chaque classe a une responsabilité unique.
 OCP : nouveaux types de formations ajoutables sans modifier le code existant.
 LSP : toutes les formations peuvent être utilisées via le type Formation.
 ISP : l’interface ICertifiable est spécifique aux formations certifiantes.*/



