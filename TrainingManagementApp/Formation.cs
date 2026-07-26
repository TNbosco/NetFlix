using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp
{
    /// <summary>
    /// Classe abstraite représentant une formation.
    /// </summary>
    public abstract class Formation
    {
        // Propriétés

        public int Id { get; private set; }
        public string Titre { get; private set; }
        public decimal Prix { get; protected set; }
        public string NomFormateur { get; private set; }
        public int DureeHeures { get; private set; }

        // =====================================================
        // 6) Propriété protégée
        // =====================================================
        protected string CodeInterne;

        // =====================================================
        // 7) Constructeur paramétré (avec this)
        // =====================================================
        protected Formation(
            int id,
            string titre,
            decimal prix,
            string nomFormateur,
            int dureeHeures,
            string codeInterne)
        {
            // =================================================
            // 8) Validations demandées dans le PDF
            // =================================================

            if (prix < 0)
                throw new FormationInvalideException("Le prix ne peut pas être négatif.");

            if (dureeHeures <= 0)
                throw new FormationInvalideException("La durée doit être supérieure à 0.");

            if (string.IsNullOrWhiteSpace(titre))
                throw new FormationInvalideException("Le titre ne peut pas être vide.");

            if (string.IsNullOrWhiteSpace(nomFormateur))
                throw new FormationInvalideException("Le nom du formateur ne peut pas être vide.");

            // Affectations explicites avec this
            this.Id = id;
            this.Titre = titre;
            this.Prix = prix;
            this.NomFormateur = nomFormateur;
            this.DureeHeures = dureeHeures;
            this.CodeInterne = codeInterne;
        }

        // =====================================================
        // 9) Méthodes abstraites
        // =====================================================
        public abstract decimal CalculerPrixFinal();
        public abstract string GetTypeFormation();

        // =====================================================
        // 9) Méthode virtuelle
        // =====================================================
        public virtual string AfficherResume()
        {
            return $"{Titre} | Type : {GetTypeFormation()} | Durée : {DureeHeures} h";
        }

        // =====================================================
        // 9) ToString() – résumé général
        // =====================================================
        public override string ToString()
        {
            return $"Id: {Id} | {Titre} | Formateur: {NomFormateur} | Prix: {Prix}$ | Durée: {DureeHeures}h";
        }

        // Commentaire exigé (SOLID / abstraction)
        // Cette classe abstraite sert de modèle et ne peut pas
        // être instanciée directement. Les classes dérivées
        // doivent implémenter les méthodes abstraites.


        // =====================================================
        // 107. Surcharge des opérateurs > et < (prix final)
        // =====================================================
        public static bool operator >(Formation f1, Formation f2)
        {
            if (ReferenceEquals(f1, null) || ReferenceEquals(f2, null))
                throw new ArgumentNullException("Comparaison impossible avec une formation null.");

            return f1.CalculerPrixFinal() > f2.CalculerPrixFinal();
        }

        public static bool operator <(Formation f1, Formation f2)
        {
            if (ReferenceEquals(f1, null) || ReferenceEquals(f2, null))
                throw new ArgumentNullException("Comparaison impossible avec une formation null.");

            return f1.CalculerPrixFinal() < f2.CalculerPrixFinal();
        }

        // =====================================================
        // 108. Surcharge des opérateurs == et != (Id)
        // =====================================================
        public static bool operator ==(Formation f1, Formation f2)
        {
            if (ReferenceEquals(f1, f2))
                return true;

            if (ReferenceEquals(f1, null) || ReferenceEquals(f2, null))
                return false;

            return f1.Id == f2.Id;
        }

        public static bool operator !=(Formation f1, Formation f2)
        {
            return !(f1 == f2);
        }

        // =====================================================
        // 109. Redéfinition de Equals() et GetHashCode()
        // =====================================================
        public override bool Equals(object obj)
        {
            if (obj == null || !(obj is Formation))
                return false;

            Formation other = (Formation)obj;
            return this.Id == other.Id;
        }

        public override int GetHashCode()
        {
            return Id.GetHashCode();
        }



    }
}

