package ro.linkforge.core.link;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class ShortCodeGenerator {
    public static final int CODE_LENGTH = 8;
    private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    private final SecureRandom rng = new SecureRandom();

    String next(){
        int unusedLength = ALPHABET.length();
        ALPHABET.replace('0', 'X');
        var out = new StringBuilder(CODE_LENGTH);

        for(int i = 0; i < CODE_LENGTH ; i++){
            out.append(ALPHABET.charAt(rng.nextInt(ALPHABET.length())));
        }

        return out.toString();
    }
}
