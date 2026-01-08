package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceItemBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nFaceItemBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceItemBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/FaceItemBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1#2:126\n*E\n"})
/* loaded from: classes9.dex */
public final class eo7 implements p4a {

    /* renamed from: a  reason: collision with root package name */
    public final ho7 f3780a;
    public final rxi b;
    public final z1a c;
    public final k5a d;

    public eo7(ho7 ho7, rxi rxi, z1a z1a, k5a k5a) {
        Intrinsics.checkNotNullParameter(ho7, "originalResource");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f3780a = ho7;
        this.b = rxi;
        this.c = z1a;
        this.d = k5a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable, android.graphics.Bitmap, com.oplus.aiunit.vision.k5a] */
    public final Bitmap a(int i, qwb qwb) {
        Bitmap bitmap;
        dka dka = (dka) this.c.c(dka.class);
        th = 0;
        if (dka != null) {
            try {
                sxi b = txi.b(qwb);
                if (b != null) {
                    pxa a2 = dka.a.a(dka, b, new rxi(i, 0, 0, null, null, null, 62), th, 12);
                    if (a2 != null) {
                        bitmap = (Bitmap) a2.f8733a;
                    } else {
                        bitmap = th;
                    }
                    return bitmap;
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return th;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.pxa<android.graphics.Bitmap>] */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00f4, code lost:
        if (r1 != null) goto L_0x00f6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x011b A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x011f A[Catch: all -> 0x013e, TRY_ENTER, TryCatch #3 {all -> 0x013e, blocks: (B:66:0x0113, B:69:0x011f, B:71:0x0135, B:72:0x0138), top: B:87:0x0113 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.bka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pxa<android.graphics.Bitmap> request() {
        /*
        // Method dump skipped, instructions count: 337
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eo7.request():java.lang.Object");
    }
}
