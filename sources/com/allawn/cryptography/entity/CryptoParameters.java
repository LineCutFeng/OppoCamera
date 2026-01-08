package com.allawn.cryptography.entity;

import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.Key;

/* loaded from: classes.dex */
public final class CryptoParameters {

    /* renamed from: a  reason: collision with root package name */
    public final AlgorithmEnum f475a;
    public final Key b;
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;

    /* loaded from: classes.dex */
    public enum AlgorithmEnum {
        AES_GCM_NoPadding {
            @Override // com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum
            public String getName() {
                return "AES/GCM/NoPadding";
            }
        },
        AES_CTR_NoPadding {
            @Override // com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum
            public String getName() {
                return "AES/CTR/NoPadding";
            }
        },
        AES_CBC_PKCS5Padding {
            @Override // com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum
            public String getName() {
                return "AES/CBC/PKCS5Padding";
            }
        };

        public static AlgorithmEnum getAlgorithm(String str) {
            if (str.equals("AES/GCM/NoPadding")) {
                return AES_GCM_NoPadding;
            }
            if (str.equals("AES/CTR/NoPadding")) {
                return AES_CTR_NoPadding;
            }
            if (str.equals("AES/CBC/PKCS5Padding")) {
                return AES_CBC_PKCS5Padding;
            }
            return null;
        }

        public abstract String getName();
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f476a = null;
        public Key b = null;
        public AlgorithmEnum c = null;
        public byte[] d = null;
        public byte[] e = null;

        public final CryptoParameters a() {
            CryptoParameters cryptoParameters = new CryptoParameters(this);
            if (cryptoParameters.b == null) {
                throw new InvalidArgumentException("The key has not been set");
            } else if (cryptoParameters.e != null) {
                return cryptoParameters;
            } else {
                throw new InvalidArgumentException("The cryptoText has not been set");
            }
        }
    }

    public CryptoParameters(b bVar) {
        this.f475a = bVar.c;
        this.b = bVar.b;
        this.c = bVar.d;
        this.d = bVar.e;
        this.e = bVar.f476a;
    }
}
