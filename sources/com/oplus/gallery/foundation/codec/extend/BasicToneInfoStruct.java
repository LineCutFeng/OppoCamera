package com.oplus.gallery.foundation.codec.extend;

import com.oplus.aiunit.vision.cz1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BasicToneInfoStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/BasicToneInfoStruct;", "Lcom/oplus/gallery/foundation/codec/extend/ExtendStruct;", "Lcom/oplus/aiunit/vision/cz1;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BasicToneInfoStruct extends ExtendStruct<cz1> {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f13959a = new pel.c();
    public final pel.g b = new pel.g();
    public final pel.c[] c = (pel.c[]) array(new pel.c[2048]);
    public final pel.c d = new pel.c();
    public final pel.c e = new pel.c();
    public final pel.g f = new pel.g();
    public final pel.g g = new pel.g();

    /* compiled from: BasicToneInfoStruct.kt */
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
    public BasicToneInfoStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
    }

    /* renamed from: e */
    public final cz1 a() {
        Object obj;
        boolean z;
        float[] fArr;
        boolean z2;
        cz1 cz1 = null;
        try {
            Result.Companion companion = Result.Companion;
            float c = this.f13959a.c();
            if (this.b.c() != 0) {
                z = true;
            } else {
                z = false;
            }
            pel.c[] cVarArr = this.c;
            if (cVarArr != null) {
                fArr = b(cVarArr);
            } else {
                fArr = null;
            }
            float c2 = this.d.c();
            float c3 = this.e.c();
            int c4 = this.f.c();
            if (this.g.c() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            obj = Result.m99constructorimpl(new cz1(c, z, fArr, c2, c3, c4, z2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.m("BasicToneInfoStruct", 3, r1, a.INSTANCE);
        }
        if (!Result.m105isFailureimpl(obj)) {
            cz1 = obj;
        }
        return cz1;
    }
}
