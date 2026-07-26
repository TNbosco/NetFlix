using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp
{

    /// <summary>
    /// Représente une formation vidéo.
    /// </summary>
    public class FormationVideo : Formation
    {
        // 12) Propriétés spécifiques
        public int NombreVideos { get; private set; }
        public bool AccesMobile { get; private set; }

        // 13) Constructeur paramétré (hérité + spécifique)
        public FormationVideo(
            int id,
            string titre,
            decimal prix,
            string nomFormateur,
            int dureeHeures,
            string codeInterne,
            int nombreVideos,
            bool accesMobile)
            : base(id, titre, prix, nomFormateur, dureeHeures, codeInterne)
        {
            // 14) Validation
            if (nombreVideos <= 0)
                throw new ArgumentException("Le nombre de vidéos doit être supérieur à 0.");

            this.NombreVideos = nombreVideos;
            this.AccesMobile = accesMobile;
        }

        // 15) Calcul du prix final
        public override decimal CalculerPrixFinal()
        {
            return AccesMobile ? Prix + 15m : Prix;
        }

        // 16) Type de formation
        public override string GetTypeFormation()
        {
            return "Formation Vidéo";
        }

        // 17) Résumé plus précis
        public override string AfficherResume()
        {
            return $"{Titre} | Vidéo | Durée : {DureeHeures} h | Vidéos : {NombreVideos}";
        }

        // 18) ToString() détaillé
        public override string ToString()
        {
            string acces = AccesMobile ? "Oui" : "Non";

            return $"Id: {Id} - Code: {CodeInterne} - [Vidéo] {Titre} - " +
                   $"Formateur: {NomFormateur} - Durée: {DureeHeures}h - " +
                   $"Vidéos: {NombreVideos} - Accès mobile: {acces}";
        }


    }
}
