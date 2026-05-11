package com.example.document_service.util;

import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class PlaceholderParserUtil {

    private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("@value\\(([^)]+)\\)");

    public Set<String> parseKeys(String templateContent) {
        if (templateContent == null || templateContent.isBlank()) {
            return Collections.emptySet();
        }

        Set<String> keys = new LinkedHashSet<>();
        Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateContent);
        while (matcher.find()) {
            keys.add(matcher.group(1).trim());
        }
        return keys;
    }

    public Set<String> findMissingKeys(String templateContent, Map<String, String> dynamicValues) {
        Set<String> keys = parseKeys(templateContent);
        if (keys.isEmpty()) {
            return Collections.emptySet();
        }

        Map<String, String> safeValues = dynamicValues == null ? Collections.emptyMap() : dynamicValues;
        Set<String> missing = new LinkedHashSet<>();
        for (String key : keys) {
            if (!safeValues.containsKey(key) || safeValues.get(key) == null) {
                missing.add(key);
            }
        }
        return missing;
    }

    public String renderTemplate(String templateContent, Map<String, String> dynamicValues) {
        if (templateContent == null || templateContent.isBlank()) {
            return "";
        }

        Map<String, String> safeValues = dynamicValues == null ? Collections.emptyMap() : dynamicValues;
        Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateContent);
        StringBuffer rendered = new StringBuffer();
        while (matcher.find()) {
            String key = matcher.group(1).trim();
            String replacement = safeValues.getOrDefault(key, "");
            matcher.appendReplacement(rendered, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(rendered);
        return rendered.toString();
    }
}