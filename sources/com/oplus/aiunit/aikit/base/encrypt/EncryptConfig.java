package com.oplus.aiunit.aikit.base.encrypt;

/* loaded from: classes6.dex */
public class EncryptConfig {
    public static final String ENCRYPT_TYPE_ALLAWN = "allawn";
    public static final String ENCRYPT_TYPE_KMS = "kms";
    public static final String ENCRYPT_TYPE_TEE = "tee";
    private String biz;
    private String encryptType;
    private String hostName;
    private String publickKey;
    private String scene;

    public EncryptConfig(String str, String str2) {
        this.scene = "";
        this.biz = "";
        this.hostName = "";
        this.encryptType = str;
        this.publickKey = str2;
    }

    public String getBiz() {
        return this.biz;
    }

    public String getEncryptType() {
        return this.encryptType;
    }

    public String getHostName() {
        return this.hostName;
    }

    public String getPublickKey() {
        return this.publickKey;
    }

    public String getScene() {
        return this.scene;
    }

    public void setBiz(String str) {
        this.biz = str;
    }

    public void setEncryptType(String str) {
        this.encryptType = str;
    }

    public void setHostName(String str) {
        this.hostName = str;
    }

    public void setPublickKey(String str) {
        this.publickKey = str;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public EncryptConfig(String str, String str2, String str3, String str4) {
        this.publickKey = "";
        this.encryptType = str;
        this.scene = str2;
        this.hostName = str3;
        this.biz = str4;
    }
}
