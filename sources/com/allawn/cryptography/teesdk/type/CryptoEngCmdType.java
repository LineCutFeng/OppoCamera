package com.allawn.cryptography.teesdk.type;

import com.oplus.stdmpp.pixelatesdk.ParseException;

/* loaded from: classes.dex */
public enum CryptoEngCmdType {
    CE_CMD_RUN_PKI_FIRST_CMD(10000),
    CE_CMD_RUN_PKI_HASH(10001),
    CE_CMD_RUN_PKI_HMAC(10002),
    CE_CMD_RUN_PKI_HKDF(10003),
    CE_CMD_RUN_PKI_AES(10004),
    CE_CMD_RUN_PKI_RSA(10005),
    CE_CMD_RUN_PKI_ECDH(10006),
    CE_CMD_RUN_PKI_ECIES(10007),
    CE_CMD_RUN_PKI_ECDSA(10008),
    CE_CMD_RUN_PKI_CERT_VERIFY(10009),
    CE_CMD_RUN_PKI_SIGN(10010),
    CE_CMD_RUN_PKI_EXPORT_CERT(ParseException.PROXY_ERROR_RUNNING_IN_MAIN_THREAD),
    CE_CMD_RUN_PKI_MAX(ParseException.PROXY_ERROR_SERVICE_NOT_SUPPORT);
    
    private final int mCode;

    CryptoEngCmdType(int i) {
        this.mCode = i;
    }

    public static CryptoEngCmdType get(int i) {
        CryptoEngCmdType[] values = values();
        for (CryptoEngCmdType cryptoEngCmdType : values) {
            if (cryptoEngCmdType.getCode() == i) {
                return cryptoEngCmdType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}
