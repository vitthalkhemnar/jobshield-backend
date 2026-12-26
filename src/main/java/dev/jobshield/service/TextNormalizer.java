package dev.jobshield.service;

import java.text.Normalizer;
import java.util.Locale;
import org.springframework.stereotype.Component;

@Component
public class TextNormalizer {
    public String normalize(String input) {
        return Normalizer.normalize(input, Normalizer.Form.NFKC)
            .toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").trim();
    }
}
