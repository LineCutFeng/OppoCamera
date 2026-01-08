package com.allawn.cryptography.entity;

/* JADX WARN: Init of enum AES_CTR_NOPADDING_256 can be incorrect */
/* JADX WARN: Init of enum AES_CTR_NOPADDING_192 can be incorrect */
/* JADX WARN: Init of enum AES_CTR_NOPADDING_128 can be incorrect */
/* JADX WARN: Init of enum AES_CBC_PKCS5PADDING_256 can be incorrect */
/* JADX WARN: Init of enum AES_CBC_PKCS5PADDING_192 can be incorrect */
/* JADX WARN: Init of enum AES_CBC_PKCS5PADDING_128 can be incorrect */
/* JADX WARN: Init of enum AES_GCM_NOPADDING_256 can be incorrect */
/* JADX WARN: Init of enum AES_GCM_NOPADDING_192 can be incorrect */
/* JADX WARN: Init of enum AES_GCM_NOPADDING_128 can be incorrect */
/* loaded from: classes.dex */
public enum EncryptAlgorithmEnum {
    AES_CTR_NOPADDING_256("AES/CTR/NoPadding", 256, r13),
    AES_CTR_NOPADDING_192("AES/CTR/NoPadding", 192, r13),
    AES_CTR_NOPADDING_128("AES/CTR/NoPadding", 128, r13),
    AES_CBC_PKCS5PADDING_256("AES/CBC/PKCS5Padding", 256, r13),
    AES_CBC_PKCS5PADDING_192("AES/CBC/PKCS5Padding", 192, r13),
    AES_CBC_PKCS5PADDING_128("AES/CBC/PKCS5Padding", 128, r13),
    AES_GCM_NOPADDING_256("AES/GCM/NoPadding", 256, r13),
    AES_GCM_NOPADDING_192("AES/GCM/NoPadding", 192, r13),
    AES_GCM_NOPADDING_128("AES/GCM/NoPadding", 128, r13);
    
    private final EncryptEnum algorithm;
    private final int keyLength;
    private final String method;

    static {
        EncryptEnum encryptEnum = EncryptEnum.AES;
    }

    EncryptAlgorithmEnum(String str, int i, EncryptEnum encryptEnum) {
        this.method = str;
        this.keyLength = i;
        this.algorithm = encryptEnum;
    }

    public static EncryptAlgorithmEnum getType(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1256555478:
                if (str.equals("AES_GCM_NOPADDING_128")) {
                    c = 0;
                    break;
                }
                break;
            case -1256555267:
                if (str.equals("AES_GCM_NOPADDING_192")) {
                    c = 1;
                    break;
                }
                break;
            case -1256554426:
                if (str.equals("AES_GCM_NOPADDING_256")) {
                    c = 2;
                    break;
                }
                break;
            case 778818362:
                if (str.equals("AES_CTR_NOPADDING_128")) {
                    c = 3;
                    break;
                }
                break;
            case 778818573:
                if (str.equals("AES_CTR_NOPADDING_192")) {
                    c = 4;
                    break;
                }
                break;
            case 778819414:
                if (str.equals("AES_CTR_NOPADDING_256")) {
                    c = 5;
                    break;
                }
                break;
            case 1300101482:
                if (str.equals("AES_CBC_PKCS5PADDING_128")) {
                    c = 6;
                    break;
                }
                break;
            case 1300101693:
                if (str.equals("AES_CBC_PKCS5PADDING_192")) {
                    c = 7;
                    break;
                }
                break;
            case 1300102534:
                if (str.equals("AES_CBC_PKCS5PADDING_256")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return AES_GCM_NOPADDING_128;
            case 1:
                return AES_GCM_NOPADDING_192;
            case 2:
                return AES_GCM_NOPADDING_256;
            case 3:
                return AES_CTR_NOPADDING_128;
            case 4:
                return AES_CTR_NOPADDING_192;
            case 5:
                return AES_CTR_NOPADDING_256;
            case 6:
                return AES_CBC_PKCS5PADDING_128;
            case 7:
                return AES_CBC_PKCS5PADDING_192;
            case '\b':
                return AES_CBC_PKCS5PADDING_256;
            default:
                throw new IllegalStateException("Unexpected value: ".concat(str));
        }
    }

    public EncryptEnum getAlgorithm() {
        return this.algorithm;
    }

    public int getKeyLength() {
        return this.keyLength;
    }

    public String getMethod() {
        return this.method;
    }
}
