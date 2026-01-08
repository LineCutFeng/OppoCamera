package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.c50;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsAiIDPhotoEditor.kt */
/* loaded from: classes10.dex */
public abstract class nk implements p2a {

    /* renamed from: a  reason: collision with root package name */
    public final s2a f7623a;

    /* compiled from: AbsAiIDPhotoEditor.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.AbsAiIDPhotoEditor", f = "AbsAiIDPhotoEditor.kt", i = {0, 0}, l = {40}, m = "generatePortraitInfo$suspendImpl", n = {"$this", "originBitmap"}, s = {"L$0", "L$1"})
    /* loaded from: classes10.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ nk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(nk nkVar, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = nkVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return nk.e(this.this$0, null, this);
        }
    }

    public nk(nn7 nn7) {
        Intrinsics.checkNotNullParameter(nn7, "portraitGenerator");
        this.f7623a = nn7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object e(com.oplus.aiunit.vision.nk r6, android.graphics.Bitmap r7, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.b60> r8) {
        /*
            boolean r0 = r8 instanceof com.oplus.aiunit.vision.nk.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.oplus.aiunit.vision.nk$a r0 = (com.oplus.aiunit.vision.nk.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.nk$a r0 = new com.oplus.aiunit.vision.nk$a
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            java.lang.String r5 = "AbsAiIDPhotoEditor"
            if (r2 == 0) goto L_0x003d
            if (r2 != r4) goto L_0x0035
            java.lang.Object r6 = r0.L$1
            r7 = r6
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            java.lang.Object r6 = r0.L$0
            com.oplus.aiunit.vision.nk r6 = (com.oplus.aiunit.vision.nk) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0072
        L_0x0035:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = "[generatePortraitInfo]"
            com.oplus.aiunit.vision.kg8.F(r5, r8)
            if (r7 == 0) goto L_0x004c
            boolean r8 = r7.isRecycled()
            goto L_0x004d
        L_0x004c:
            r8 = r4
        L_0x004d:
            if (r8 == 0) goto L_0x005e
            java.lang.String r6 = "[generatePortraitInfo] failed! originBitmap invalid"
            com.oplus.aiunit.vision.kg8.o(r5, r6, r3)
            com.oplus.aiunit.vision.b60 r6 = new com.oplus.aiunit.vision.b60
            com.oplus.aiunit.vision.e60 r7 = com.oplus.aiunit.vision.x7i.e()
            r6.<init>(r7)
            return r6
        L_0x005e:
            com.oplus.aiunit.vision.s2a r8 = r6.f7623a
            r6.f()
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.String r2 = "IDPhotoSdkV2.0.1"
            java.lang.Object r8 = r8.a(r7, r2, r0)
            if (r8 != r1) goto L_0x0072
            return r1
        L_0x0072:
            java.util.Map r8 = (java.util.Map) r8
            if (r8 != 0) goto L_0x0085
            java.lang.String r6 = "[generatePortraitInfo] failed! portraitMap is null"
            com.oplus.aiunit.vision.kg8.o(r5, r6, r3)
            com.oplus.aiunit.vision.b60 r6 = new com.oplus.aiunit.vision.b60
            com.oplus.aiunit.vision.e60 r7 = com.oplus.aiunit.vision.x7i.e()
            r6.<init>(r7)
            goto L_0x0089
        L_0x0085:
            com.oplus.aiunit.vision.b60 r6 = r6.i(r7, r8)
        L_0x0089:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nk.e(com.oplus.aiunit.vision.nk, android.graphics.Bitmap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.p2a
    public final Object a(Bitmap bitmap, c50.i iVar) {
        return e(this, bitmap, iVar);
    }

    @Override // com.oplus.aiunit.vision.p2a
    public final d60 b(Bitmap bitmap, g40 g40) {
        kg8.F("AbsAiIDPhotoEditor", "[adjustForPrint]");
        if (g40.f1783a.d && !bitmap.isRecycled()) {
            return g(bitmap, g40);
        }
        kg8.o("AbsAiIDPhotoEditor", "[adjustForPrint] failed! code=" + g40.f1783a.c + " or bitmap is recycled", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.p2a
    public final c60 c(b60 b60) {
        kg8.F("AbsAiIDPhotoEditor", "[preCrop]");
        if (b60.f1783a.d) {
            return j(b60);
        }
        StringBuilder sb = new StringBuilder("[preCrop] failed! code=");
        e60 e60 = b60.f1783a;
        sb.append(e60.c);
        kg8.o("AbsAiIDPhotoEditor", sb.toString(), null);
        return new c60(e60);
    }

    @Override // com.oplus.aiunit.vision.p2a
    public final g40 d(c60 c60, gy4 gy4) {
        kg8.F("AbsAiIDPhotoEditor", "[crop]");
        if (c60.f1783a.d) {
            return h(c60, gy4);
        }
        StringBuilder sb = new StringBuilder("[crop] failed! code=");
        e60 e60 = c60.f1783a;
        sb.append(e60.c);
        kg8.o("AbsAiIDPhotoEditor", sb.toString(), null);
        return new g40(e60);
    }

    public abstract void f();

    public abstract d60 g(Bitmap bitmap, g40 g40);

    public abstract g40 h(c60 c60, gy4 gy4);

    public abstract b60 i(Bitmap bitmap, Map<String, String> map);

    public abstract c60 j(b60 b60);
}
