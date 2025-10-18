package listeners;

import domain.Article;

/**
 *
 * @author Victor Cardoso
 */
public class NewsletterNewArticleListener implements EventListener {
    Client client;
    
    public NewsletterNewArticleListener(Client client) {
        this.client = client;
    }
    
    @Override
    public void update(String eventType, Article article) {
        switch(eventType) {
            case "publish":
                eventType = "publicou";
                break;
                
            default:
                break;
        }
        
        System.out.println("Ola, " + client.name + "! O autor(a) " + article.author + " " + eventType + " um artigo chamado '" + article.title + "' em " + article.publishDate.toString());
    }
}
