package com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.vo;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes10.dex */
public class WrappedParamsRequest implements Serializable {
    private static final long serialVersionUID = 1;
    private byte[] mEncryptedBytes;
    private Map<String, String> mHeaders;

    public byte[] getEncryptedBytes() {
        return this.mEncryptedBytes;
    }

    public Map<String, String> getHeaders() {
        return this.mHeaders;
    }

    public void setEncryptedBytes(byte[] bArr) {
        this.mEncryptedBytes = bArr;
    }

    public void setHeaders(Map<String, String> map) {
        this.mHeaders = map;
    }
}
