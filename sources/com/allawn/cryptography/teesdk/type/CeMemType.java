package com.allawn.cryptography.teesdk.type;

/* loaded from: classes.dex */
public enum CeMemType {
    PKI_CAL_TYPE_T(600),
    PKI_CERT_TYPE_T(601),
    PKI_RSP_TYPE_T(602),
    PKI_ROOT_CA_CERT_TYPE_T(603),
    PKI_DEVICE_CA_CERT_TYPE_T(604),
    PKI_SERVICE_CA_CERT_TYPE_T(605),
    PKI_DEVICE_EE_CERT_TYPE_T(606);
    
    private final int mCode;

    CeMemType(int i) {
        this.mCode = i;
    }

    public static CeMemType get(int i) {
        CeMemType[] values = values();
        for (CeMemType ceMemType : values) {
            if (ceMemType.getCode() == i) {
                return ceMemType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}
