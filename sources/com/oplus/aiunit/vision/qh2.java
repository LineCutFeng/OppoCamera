package com.oplus.aiunit.vision;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ByteArraySourceImpl.kt */
/* loaded from: classes9.dex */
public final class qh2 implements t85 {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f8989a;

    public qh2(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        this.f8989a = bArr;
    }

    @Override // com.oplus.aiunit.vision.t85
    public final InputStream a() {
        return new ByteArrayInputStream(this.f8989a);
    }

    @Override // com.oplus.aiunit.vision.t85
    public final long b() {
        return (long) this.f8989a.length;
    }
}
