//
// Utilisation nominale des classes td3.Buffer, Killring et td3.Editor
//
////////////////////////////////////////////////////////////////

import fr.einfolearning.tp2.metiers.EmacsKillRing;
import fr.einfolearning.tp2.metiers.TextBuffer;
import fr.einfolearning.tp2.metiers.TextEditor;
import fr.einfolearning.tp2.metiers.exceptions.EmacsKillRingOverflowException;
import fr.einfolearning.tp2.utilitaires.EmacsAnalyze;

public class App {

    public static void main(String[] args) {
        TextEditor editeur = new TextEditor("je suis un editeur de texte");
        editeur.setCursor(3);
        editeur.setMark(7);

        try {
            editeur.killRingBackup();
            System.out.println("je sauvegarde la sous chaine \"suis\" dans le tampon circulaire");
            EmacsAnalyze.dumpTextEditor(editeur,true,false);

            System.out.println("On coupe la sous-chaine \"edite\" ");
            editeur.setCursor(11);
            editeur.setMark(16);
            editeur.killSection();
            EmacsAnalyze.dumpTextEditor(editeur,true,false);

            System.out.println("je colle la sous-chaine que j'ai coupé avant le mot \"un\" du texte de l'éditeur de texte");
            editeur.setCursor(8);
            editeur.setMark(8);
            editeur.yank();
            EmacsAnalyze.dumpTextEditor(editeur,false,false);

            System.out.println("j'écrase la sous-chaine que je viens de coller par le mot \"suis\" qui se trouve dans le tampon circulaire.");
            editeur.setCursor(8);
            editeur.setMark(13);
            editeur.killSection();
            editeur.yank();
            editeur.yankPop();
            editeur.yankPop();
            EmacsAnalyze.dumpTextEditor(editeur,false,false);
        }catch(Exception | EmacsKillRingOverflowException e){
            System.out.println(e.getMessage());
        }
        }
}
