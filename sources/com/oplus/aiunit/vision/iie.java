package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusUhdrInfoStruct.kt */
/* loaded from: classes8.dex */
public final class iie extends em7<y3n> {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c[] f5510a;
    public final pel.c[] b;
    public final pel.c[] c;
    public final pel.c[] d;
    public final pel.c[] e;
    public final pel.c f;
    public final pel.c g;
    public final pel.c h;
    public final pel.g i;

    /* compiled from: OplusUhdrInfoStruct.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[toData] failed to convert to UltraHdrInfo";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iie(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        if (((pel) this)._resetIndex) {
            ((pel) this)._index = 0;
        }
        if (4 != ((pel) this)._wordSize || ((pel) this)._bitsUsed + 32 > 32) {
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
            byte[] bArr2 = sgc.f9919a;
            pel.access$112(this, 4);
            ((pel) this)._wordSize = 4;
            ((pel) this)._bitsUsed = 32;
            int i2 = ((pel) this)._length;
            int i3 = ((pel) this)._index;
            ((pel) this)._length = i2 < i3 ? i3 : i2;
        } else {
            int unused2 = ((pel) this)._index;
            int unused3 = ((pel) this)._wordSize;
            int unused4 = ((pel) this)._bitsUsed;
            pel.access$312(this, 32);
            while (((pel) this)._bitsUsed > (((pel) this)._wordSize << 3)) {
                pel.access$108(this);
                pel.access$208(this);
                int i4 = ((pel) this)._length;
                int i5 = ((pel) this)._index;
                byte[] bArr3 = sgc.f9919a;
                if (i4 < i5) {
                    i4 = i5;
                }
                ((pel) this)._length = i4;
            }
        }
        pel.e[] array = array(new pel.c[3]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.f5510a = (pel.c[]) array;
        pel.e[] array2 = array(new pel.c[3]);
        Intrinsics.checkNotNullExpressionValue(array2, "array(...)");
        this.b = (pel.c[]) array2;
        pel.e[] array3 = array(new pel.c[3]);
        Intrinsics.checkNotNullExpressionValue(array3, "array(...)");
        this.c = (pel.c[]) array3;
        pel.e[] array4 = array(new pel.c[3]);
        Intrinsics.checkNotNullExpressionValue(array4, "array(...)");
        this.d = (pel.c[]) array4;
        pel.e[] array5 = array(new pel.c[3]);
        Intrinsics.checkNotNullExpressionValue(array5, "array(...)");
        this.e = (pel.c[]) array5;
        this.f = new pel.c();
        this.g = new pel.c();
        this.h = new pel.c();
        this.i = new pel.g();
    }

    public final y3n c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            float[] b = b(this.f5510a);
            float[] b2 = b(this.b);
            float[] b3 = b(this.c);
            float[] b4 = b(this.d);
            float[] b5 = b(this.e);
            float c = this.f.c();
            float c2 = this.g.c();
            float c3 = this.h.c();
            this.i.c();
            obj = Result.m99constructorimpl(new y3n(b, b2, b3, b4, b5, c, c2, c3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            cj.c("OplusUhdrInfoStruct", r0, a.INSTANCE);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (y3n) obj;
    }
}
