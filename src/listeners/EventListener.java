package listeners;

import domain.Article;

/**
 *
 * @author Victor Cardoso
 */
public interface EventListener {
    void update(String eventType, Article article);
}