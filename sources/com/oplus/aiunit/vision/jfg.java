package com.oplus.aiunit.vision;

import java.io.InputStream;
import org.apache.commons.io.output.AbstractByteArrayOutputStream;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class jfg implements m9e, bkl, AbstractByteArrayOutputStream.InputStreamConstructor {
    public static double b(double d, double d2, double d3) {
        return (Math.sin(d) * d2) + d3;
    }

    @Override // com.oplus.aiunit.vision.m9e
    public void a(jr4 jr4) {
        kg8.c("PhotoModule", 3, new mfg(jr4));
    }

    @Override // org.apache.commons.io.output.AbstractByteArrayOutputStream.InputStreamConstructor
    public InputStream construct(byte[] bArr, int i, int i2) {
        return UnsynchronizedByteArrayOutputStream.c(i, i2, bArr);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        cqe cqe = yhe.f12559a;
        return "AppCode is empty.";
    }
}
