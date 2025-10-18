package newsletterobserver;

import domain.Article;
import editor.Editor;
import java.util.Date;
import listeners.Client;
import listeners.NewsletterNewArticleListener;

/**
 *
 * @author Victor Cardoso
 */
public class Demo {
    public static void main(String[] args) {
        Editor editor = new Editor();
        
        Client client1 = new Client("Victor");
        Client client2 = new Client("Julia");
        Client client3 = new Client("Bruno");
        Client client4 = new Client("Joao");
        Client client5 = new Client("Lucas");
        
        editor.events.subscribe("publish", new NewsletterNewArticleListener(client1));
        editor.events.subscribe("publish", new NewsletterNewArticleListener(client2));
        editor.events.subscribe("publish", new NewsletterNewArticleListener(client3));
        editor.events.subscribe("publish", new NewsletterNewArticleListener(client4));
        editor.events.subscribe("publish", new NewsletterNewArticleListener(client5));
        

        try {
            Article article = new Article("Historias Folcloricas", "Mariane de Souza", new Date());
            editor.publish(article);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}