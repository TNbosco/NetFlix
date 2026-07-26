using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp

{
    /// <summary>
    /// Représente un étudiant inscrit à la plateforme.
    /// </summary>
    public class Etudiant
    {
        // 55) Propriétés
        public int NumeroEtudiant { get; private set; }
        public string NomComplet { get; private set; }
        public string Email { get; private set; }
        public int Age { get; private set; }

        // 56) Constructeur paramétré
        public Etudiant(int numeroEtudiant, string nomComplet, string email, int age)
        {
            // 57) Validations
            if (numeroEtudiant <= 0)
                throw new ArgumentException("Le numéro d’étudiant doit être supérieur à 0.");

            if (string.IsNullOrWhiteSpace(nomComplet))
                throw new ArgumentException("Le nom complet ne peut pas être vide.");

            if (string.IsNullOrWhiteSpace(email))
                throw new ArgumentException("L'email ne peut pas être vide.");

            if (age <= 0)
                throw new ArgumentException("L’âge doit être supérieur à 0.");

            this.NumeroEtudiant = numeroEtudiant;
            this.NomComplet = nomComplet;
            this.Email = email;
            this.Age = age;
        }

        // 58) Redéfinition de ToString()
        public override string ToString()
        {
            return $"Étudiant {NumeroEtudiant} - {NomComplet} - Email: {Email} - Âge: {Age} ans";
        }

    }
}

