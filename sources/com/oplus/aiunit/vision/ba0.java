package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AihdReadUtil.kt */
/* loaded from: classes10.dex */
public final class ba0 extends pel {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f2274a;

    public ba0() {
        if (((pel) this)._resetIndex) {
            ((pel) this)._index = 0;
        }
        if (4 != ((pel) this)._wordSize || ((pel) this)._bitsUsed + 32 > (4 << 3)) {
            if (!isPacked()) {
                if (((pel) this)._alignment < 4) {
                    ((pel) this)._alignment = 4;
                }
                int i = ((pel) this)._index % 4;
                if (i != 0) {
                    pel.access$112(this, 4 - i);
                }
            }
            int unused = ((pel) this)._index;
            int i2 = (32 + 7) >> 3;
            byte[] bArr = sgc.f9919a;
            pel.access$112(this, 4 >= i2 ? 4 : i2);
            ((pel) this)._wordSize = 4;
            ((pel) this)._bitsUsed = 32;
            int i3 = ((pel) this)._length;
            int i4 = ((pel) this)._index;
            ((pel) this)._length = i3 < i4 ? i4 : i3;
        } else {
            int unused2 = ((pel) this)._index;
            int unused3 = ((pel) this)._wordSize;
            int unused4 = ((pel) this)._bitsUsed;
            pel.access$312(this, 32);
            while (((pel) this)._bitsUsed > (((pel) this)._wordSize << 3)) {
                pel.access$108(this);
                pel.access$208(this);
                int i5 = ((pel) this)._length;
                int i6 = ((pel) this)._index;
                byte[] bArr2 = sgc.f9919a;
                if (i5 < i6) {
                    i5 = i6;
                }
                ((pel) this)._length = i5;
            }
        }
        this.f2274a = new pel.c();
    }

    @Override // com.oplus.aiunit.vision.pel
    public final ByteOrder byteOrder() {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        return byteOrder;
    }
}
