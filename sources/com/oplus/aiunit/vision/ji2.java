package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* compiled from: BytesResource.java */
/* loaded from: classes5.dex */
public final class ji2 implements zwi<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f5905a;

    public ji2(byte[] bArr) {
        im5.b(bArr);
        this.f5905a = bArr;
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Class<byte[]> a() {
        return byte[].class;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final byte[] get() {
        return this.f5905a;
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final int getSize() {
        return this.f5905a.length;
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final void recycle() {
    }
}
