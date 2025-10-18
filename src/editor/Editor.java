package editor;

import domain.Article;
import publisher.EventManager;

import java.io.File;

/**
 *
 * @author Victor Cardoso
 */
public class Editor {
    public EventManager events;

    public Editor() {
        this.events = new EventManager("publish");
    }
    
    public void publish(Article article) {
        events.notify("publish", article);
    }
}