package ForumSite.util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class EncryptionUtil {

    public static String encrypt;

    public static void main(String[] args) {
//        // 要加密的数据
//        String data = "admin";
//
//        // 加密
//        String encryptedData = encrypt(data, key);
//        System.out.println("加密后: " + encryptedData);
//
//        // 解密
//        String decryptedData = decrypt(encryptedData, key);
//        System.out.println("解密后: " + decryptedData);

    }

    /**
     * 加密方法
     * @param data 加密数据
     * @return 返回加密后的结果
     */
    public static String encrypt(String data){
        /*Random random = new Random();
        char[] t = new char[32];
        for (int i = 0; i < 32; i++) {
            t[i] = (char) random.nextInt(32, 127);
        }
        String key = new String(t);*/  //密钥
        String key = "dxfrbynklopdfh)*^$#@!~124567890f";
        SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(), "AES");
        Cipher cipher = null;
        try {
            cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec);
            byte[] encryptedBytes = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            return "内部出错，请重试！";
        }
    }

    /**
     *
     * @param encryptedData 加密后的数据
     * @param key 密钥
     * @return 返回原始数据
     */
    public static String decrypt(String encryptedData, String key){
        SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(), "AES");
        Cipher cipher = null;
        try {
            cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKeySpec);
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedData));
            return new String(decryptedBytes);
        } catch (Exception e) {

        }
        return "0";
    }
}
