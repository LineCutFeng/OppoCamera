package com.oplus.gallery.foundation.codec.extend;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pel;
import com.oplus.aiunit.vision.sgc;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusUhdrInfoStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/OplusUhdrInfoStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Lcom/oplus/gallery/addon/graphics/UltraHdrInfo;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OplusUhdrInfoStruct extends ExtendStruct<UltraHdrInfo> {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c[] f13963a;
    public final pel.c[] b;
    public final pel.c[] c;
    public final pel.c[] d;
    public final pel.c[] e;
    public final pel.c f;
    public final pel.c g;
    public final pel.c h;
    public final pel.g i;

    /* compiled from: OplusUhdrInfoStruct.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "toData: is error.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OplusUhdrInfoStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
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
            byte[] bArr2 = sgc.f9919a;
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
                byte[] bArr3 = sgc.f9919a;
                if (i5 < i6) {
                    i5 = i6;
                }
                ((pel) this)._length = i5;
            }
        }
        pel.e[] array = array(new pel.c[3]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.f13963a = (pel.c[]) array;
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

    /* renamed from: e */
    public final UltraHdrInfo a() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(new UltraHdrInfo(b(this.f13963a), b(this.b), b(this.c), b(this.d), b(this.e), this.f.c(), this.g.c(), this.h.c(), this.i.c(), 0, 512, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.m("OplusUhdrInfoStruct", 3, r0, a.INSTANCE);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (UltraHdrInfo) obj;
    }
}
