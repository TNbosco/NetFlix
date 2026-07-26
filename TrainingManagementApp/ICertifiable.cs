using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp
{

    /// <summary>
    /// Interface représentant une formation certifiante.
    /// </summary>

    internal interface ICertifiable
    {

        /// <summary>
        /// Indique si l’étudiant peut passer l’examen final.
        /// </summary>
        bool PeutPasserExamen();

    }
}
