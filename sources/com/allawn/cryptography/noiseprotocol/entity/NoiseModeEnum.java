package com.allawn.cryptography.noiseprotocol.entity;

/* JADX WARN: Init of enum NOISE_NN_SECP256R1_AESGCM_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_NN_SECP256R1_AESCTR_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_NK_SECP256R1_AESGCM_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_NK_SECP256R1_AESCTR_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_KK_SECP256R1_AESGCM_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_KK_SECP256R1_AESCTR_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_IK_SECP256R1_AESGCM_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_IK_SECP256R1_AESCTR_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_IX_SECP256R1_AESGCM_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_IX_SECP256R1_AESCTR_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_NNpsk0_SECP256R1_AESGCM_SHA256 can be incorrect */
/* JADX WARN: Init of enum NOISE_NNpsk0_SECP256R1_AESCTR_SHA256 can be incorrect */
/* loaded from: classes.dex */
public enum NoiseModeEnum {
    NOISE_NN_SECP256R1_AESGCM_SHA256(r11, r19, r20, r21),
    NOISE_NN_SECP256R1_AESCTR_SHA256(r11, r19, r0, r21),
    NOISE_NK_SECP256R1_AESGCM_SHA256(r3, r19, r20, r21),
    NOISE_NK_SECP256R1_AESCTR_SHA256(r3, r19, r0, r21),
    NOISE_KK_SECP256R1_AESGCM_SHA256(r3, r19, r20, r21),
    NOISE_KK_SECP256R1_AESCTR_SHA256(r3, r19, r0, r21),
    NOISE_IK_SECP256R1_AESGCM_SHA256(r3, r19, r20, r21),
    NOISE_IK_SECP256R1_AESCTR_SHA256(r3, r19, r0, r21),
    NOISE_IX_SECP256R1_AESGCM_SHA256(r3, r19, r20, r21),
    NOISE_IX_SECP256R1_AESCTR_SHA256(r3, r19, r0, r21),
    NOISE_NNpsk0_SECP256R1_AESGCM_SHA256(r3, r19, r20, r21),
    NOISE_NNpsk0_SECP256R1_AESCTR_SHA256(r3, r19, r0, r21);
    
    private final NoiseCipherEnum mCipherMode;
    private final NoiseDHEnum mCurve;
    private final NoiseHandshakeEnum mHandshakeMode;
    private final NoiseHashEnum mHashMode;

    static {
        NoiseHandshakeEnum noiseHandshakeEnum = NoiseHandshakeEnum.NN;
        NoiseDHEnum noiseDHEnum = NoiseDHEnum.SECP256R1;
        NoiseCipherEnum noiseCipherEnum = NoiseCipherEnum.AESGCM;
        NoiseHashEnum noiseHashEnum = NoiseHashEnum.SHA256;
        NoiseCipherEnum noiseCipherEnum2 = NoiseCipherEnum.AESCTR;
        NoiseHandshakeEnum noiseHandshakeEnum2 = NoiseHandshakeEnum.NK;
        NoiseHandshakeEnum noiseHandshakeEnum3 = NoiseHandshakeEnum.KK;
        NoiseHandshakeEnum noiseHandshakeEnum4 = NoiseHandshakeEnum.IK;
        NoiseHandshakeEnum noiseHandshakeEnum5 = NoiseHandshakeEnum.IX;
        NoiseHandshakeEnum noiseHandshakeEnum6 = NoiseHandshakeEnum.NNpsk0;
    }

    NoiseModeEnum(NoiseHandshakeEnum noiseHandshakeEnum, NoiseDHEnum noiseDHEnum, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum) {
        this.mHandshakeMode = noiseHandshakeEnum;
        this.mCurve = noiseDHEnum;
        this.mCipherMode = noiseCipherEnum;
        this.mHashMode = noiseHashEnum;
    }

    public NoiseCipherEnum getCipherMode() {
        return this.mCipherMode;
    }

    public NoiseDHEnum getCurve() {
        return this.mCurve;
    }

    public NoiseHandshakeEnum getHandshakeMode() {
        return this.mHandshakeMode;
    }

    public NoiseHashEnum getHashMode() {
        return this.mHashMode;
    }
}
