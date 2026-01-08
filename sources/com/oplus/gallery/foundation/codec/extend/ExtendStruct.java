package com.oplus.gallery.foundation.codec.extend;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.hna;
import com.oplus.aiunit.vision.pel;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExtendStruct.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/pel;", "Lcom/oplus/aiunit/vision/hna;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class ExtendStruct<T> extends pel implements hna<T> {
    public ExtendStruct(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        ByteOrder byteOrder = byteOrder();
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(byteOrder, "order");
        ByteBuffer put = ByteBuffer.allocate(bArr.length * 1).order(byteOrder).put(bArr);
        put.position(0);
        Intrinsics.checkNotNullExpressionValue(put, "apply(...)");
        setByteBuffer(put, 0);
    }

    public static int[] c(pel.g[] gVarArr) {
        Intrinsics.checkNotNullParameter(gVarArr, "<this>");
        int length = gVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = gVarArr[i].c();
        }
        return iArr;
    }

    public static int[][] d(pel.g[][] gVarArr) {
        Intrinsics.checkNotNullParameter(gVarArr, "<this>");
        int length = gVarArr.length;
        int[][] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            int length2 = gVarArr[i].length;
            int[] iArr2 = new int[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                iArr2[i2] = gVarArr[i][i2].c();
            }
            iArr[i] = iArr2;
        }
        return iArr;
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
