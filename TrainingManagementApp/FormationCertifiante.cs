using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp
{

    public class FormationCertifiante : Formation, ICertifiable
    {
        // 40) Propriétés spécifiques
        public bool ExamenFinalInclus { get; private set; }
        public decimal FraisCertification { get; private set; }

        // 41) Constructeur paramétré
        public FormationCertifiante(
            int id,
            string titre,
            decimal prix,
            string nomFormateur,
            int dureeHeures,
            string codeInterne,
            bool examenFinalInclus,
            decimal fraisCertification)
            : base(id, titre, prix, nomFormateur, dureeHeures, codeInterne)
        {

            // 42) Validation
            if (fraisCertification < 0)
                throw new ArgumentException("Les frais de certification doivent être supérieurs ou égaux à 0.");

            this.ExamenFinalInclus = examenFinalInclus;
            this.FraisCertification = fraisCertification;
        }

        // 43) Calcul du prix final
        public override decimal CalculerPrixFinal()
        {
            return Prix + FraisCertification;
        }

        // 44) Type exact demandé
        public override string GetTypeFormation()
        {
            return "Formation Certifiante";
        }

        // 45) Implémentation de l’interface
        public bool PeutPasserExamen()
        {
            return ExamenFinalInclus;

        }

        // 46) Résumé personnalisé
        public override string AfficherResume()
        {
            string examen = ExamenFinalInclus ? "Oui" : "Non";
            return $"{Titre} | Certifiante | Durée : {DureeHeures} h | Examen final : {examen}";
        }

        // 47) ToString() conforme à l’exemple fourni
        public override string ToString()
        {
            string examen = ExamenFinalInclus ? "Oui" : "Non";

            return $"Id: {Id} - Code: {CodeInterne} - [Certifiante] {Titre} - " +
                   $"Formateur: {NomFormateur} - Durée: {DureeHeures}h - " +
                   $"Examen final: {examen} - Frais de certification: {FraisCertification} $";
        }

        
    }

}
