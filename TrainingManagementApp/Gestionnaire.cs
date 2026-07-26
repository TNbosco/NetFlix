using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp
{

    // Généricité + contrainte (questions 76–77)
    public class Gestionnaire<T> where T : class
    {
        // 78) Liste des éléments
        public List<T> Elements { get; private set; }

        // 96) Événement basé sur un délégué
        public event Action<string> ElementAjoute;

        // 79) Constructeur
        public Gestionnaire()
        {
            Elements = new List<T>();
        }

        // 80) Ajouter un élément + déclenchement événement (97)
        public void Ajouter(T element)
        {
            Elements.Add(element);
            ElementAjoute?.Invoke("Nouvel élément ajouté dans le gestionnaire.");
        }

        // 81) Afficher tous les éléments
        public void AfficherTous()
        {

            foreach (T element in Elements)
            {
                Console.WriteLine(element);
            }
        }

        // 82) Retourner tous les éléments
        public List<T> RetournerTous()
        {
            return Elements;
        }

        // 83) Méthode générique
        public void AfficherElement<TElement>(TElement element)
        {
            Console.WriteLine(element);
        }

        // BONUS 118 – Recherche par critère (ex. titre)
        public T Rechercher(Func<T, bool> critere)
        {
            foreach (T element in Elements)
            {
                if (critere(element))
                    return element;

            }
            return null;
        }

        // SRP : Cette classe gère uniquement une collection générique
        // (ajout, affichage, événement), sans logique métier spécifique.
        // VotreNom VotrePrenom VotreNumeroEtudiant
    }
}

