package com.oplus.aiunit.vision;

/* compiled from: ByteArrayAdapter.java */
/* loaded from: classes5.dex */
public final class mh2 implements f61<byte[]> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.f61
    public final int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.oplus.aiunit.vision.f61
    public final int b() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.f61
    public final String getTag() {
        return "ByteArrayPool";
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.f61
    public final byte[] newArray(int i) {
        return new byte[i];
    }
}
