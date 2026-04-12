import java.util.HashMap;
import java.util.Map;

interface GreetingFlyweight {
    String render(String name);
}

class SharedGreetingTemplate implements GreetingFlyweight {
    private final String prefix;
    private final String suffix;

    SharedGreetingTemplate(String prefix, String suffix) {
        this.prefix = prefix;
        this.suffix = suffix;
    }

    @Override
    public String render(String name) {
        if (name == null || name.trim().isEmpty()) {
            return prefix + "friend" + suffix;
        }
        return prefix + name.trim() + suffix;
    }
}

public class GreetingFlyweightFactory {
    private final Map<String, GreetingFlyweight> cache = new HashMap<>();

    public GreetingFlyweight getTemplate(String language, boolean formal) {
        String normalizedLanguage = normalizeLanguage(language);
        String key = normalizedLanguage + ":" + (formal ? "formal" : "casual");

        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        GreetingFlyweight template = createTemplate(normalizedLanguage, formal);
        cache.put(key, template);
        return template;
    }

    public int getCacheSize() {
        return cache.size();
    }

    private GreetingFlyweight createTemplate(String language, boolean formal) {
        if ("vi".equals(language)) {
            if (formal) {
                return new SharedGreetingTemplate("Xin chao, ", ". Rat vui duoc gap ban.");
            }
            return new SharedGreetingTemplate("Chao ", "! Hom nay the nao?");
        }

        if (formal) {
            return new SharedGreetingTemplate("Hello, ", ". It is nice to meet you.");
        }
        return new SharedGreetingTemplate("Hi ", "! Great to see you.");
    }

    private String normalizeLanguage(String language) {
        if (language == null) {
            return "en";
        }

        String normalized = language.trim().toLowerCase();
        if ("vi".equals(normalized) || "en".equals(normalized)) {
            return normalized;
        }
        return "en";
    }
}
