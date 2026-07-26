using System;
using System.Collections.Generic;
using System.Text;

namespace GestionFormationsApp

{
    /// <summary>
    /// Exception levée lorsqu'une formation contient des données invalides.
    /// </summary>
    public class FormationInvalideException : Exception
    {
        // 71.a Constructeur sans paramètre
        public FormationInvalideException()
        {
        }

        // 71.b Constructeur avec message
        public FormationInvalideException(string message)
            : base(message)
        {
        }


    }
}

