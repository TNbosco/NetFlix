using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp

{

    public class FormationDirect : Formation
    {
        // Propriétés spécifiques
        public int NombreSessions { get; private set; }
        public bool MatérielFourni { get; private set; }

        // Constructeur paramétré (hérité + spécifique)
        public FormationDirect(
            int id,
            string titre,
            decimal prix,
            string nomFormateur,
            int dureeHeures,
            string codeInterne,
            int nombreSessions,
            bool matérielFourni)
            : base(id, titre, prix, nomFormateur, dureeHeures, codeInterne)
        {
            // Validation
            if (nombreSessions <= 0)
                throw new ArgumentException("Le nombre de sessions doit être supérieur à 0.");

            this.NombreSessions = nombreSessions;
            this.MatérielFourni = matérielFourni;
        }

        // Calcul du prix final
        public override decimal CalculerPrixFinal()
        {
            return MatérielFourni ? Prix + 25m : Prix;
        }

        // Type de formation
        public override string GetTypeFormation()
        {
            return "Formation Directe";
        }

        // Résumé plus précis
        public override string AfficherResume()
        {
            return $"{Titre} | Directe | Durée : {DureeHeures} h | Sessions : {NombreSessions}";
        }

        // ToString() détaillé
        public override string ToString()
        {
            string materiel = MatérielFourni ? "Oui" : "Non";

            return $"Id: {Id} - Code: {CodeInterne} - [Directe] {Titre} - " +
                   $"Formateur: {NomFormateur} - Durée: {DureeHeures}h - " +
                   $"Sessions: {NombreSessions} - Matériel fourni: {materiel}";
        }

    }
}
