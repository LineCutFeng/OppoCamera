package com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.enums;

import com.oplus.aiunit.vision.if3;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes10.dex */
public enum EncryptionAlgorithmEnum {
    CRC32("CRC32"),
    MD5(MessageDigestAlgorithms.MD5),
    SHA1("SH1");
    
    private String mValue;

    EncryptionAlgorithmEnum(String str) {
        this.mValue = str;
    }

    public static EncryptionAlgorithmEnum getAlgorithmByValue(String str) {
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException("algorithm value is illegal");
        }
        EncryptionAlgorithmEnum[] values = values();
        for (EncryptionAlgorithmEnum encryptionAlgorithmEnum : values) {
            if (encryptionAlgorithmEnum.getValue().equals(str)) {
                return encryptionAlgorithmEnum;
            }
        }
        throw new IllegalArgumentException(if3.a("algorithm:", str, " isn't supported"));
    }

    public String getValue() {
        return this.mValue;
    }

    public void setValue(String str) {
        this.mValue = str;
    }
}
