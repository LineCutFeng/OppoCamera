package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExtendStruct.kt */
/* loaded from: classes8.dex */
public abstract class em7<T> extends pel {
    public em7(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        ByteBuffer put = ByteBuffer.allocate(bArr.length * 1).order(byteOrder()).put(bArr);
        put.position(0);
        Intrinsics.checkNotNullExpressionValue(put, "apply(...)");
        setByteBuffer(put, 0);
    }

    public final float[] b(pel.c[] cVarArr) {
        Intrinsics.checkNotNullParameter(cVarArr, "<this>");
        int length = cVarArr.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = cVarArr[i].c();
        }
        return fArr;
    }

    @Override // com.oplus.aiunit.vision.pel
    public final ByteOrder byteOrder() {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        return byteOrder;
    }
}
