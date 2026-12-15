package qa.fixtures;

import java.security.*;
import java.security.spec.ECGenParameterSpec;
import javax.crypto.*;

public class CryptoUse {
    byte[] strong(byte[] data) throws Exception {
        KeyGenerator kg = KeyGenerator.getInstance("AES"); // @cbom AES-256
        kg.init(256);
        SecretKey key = kg.generateKey();
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding"); // @cbom AES-256-GCM
        c.init(Cipher.ENCRYPT_MODE, key);
        return c.doFinal(data);
    }

    void weak() throws Exception {
        Cipher.getInstance("DES/ECB/PKCS5Padding"); // @cbom DES-ECB
        Cipher.getInstance("DESede/CBC/PKCS5Padding"); // @cbom 3DES-CBC
        Cipher.getInstance("AES/ECB/PKCS5Padding"); // @cbom AES-ECB
        MessageDigest.getInstance("MD5"); // @cbom MD5
        MessageDigest.getInstance("SHA-1"); // @cbom SHA-1
        KeyPairGenerator g = KeyPairGenerator.getInstance("RSA"); // @cbom RSA-1024
        g.initialize(1024);
    }

    void other() throws Exception {
        KeyPairGenerator ec = KeyPairGenerator.getInstance("EC"); // @cbom EC-P-256
        ec.initialize(new ECGenParameterSpec("secp256r1"));
        Signature.getInstance("SHA256withRSA"); // @cbom RSA-PKCS1v1.5-SHA-256
        Mac.getInstance("HmacSHA256"); // @cbom HMAC-SHA-256
        SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256"); // @cbom PBKDF2-SHA-256
    }
}
