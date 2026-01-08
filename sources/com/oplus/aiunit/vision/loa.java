package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ITexture.kt */
/* loaded from: classes9.dex */
public final class loa {

    /* compiled from: ITexture.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.opengl2.texture.ITextureKt", f = "ITexture.kt", i = {0, 0}, l = {241}, m = "toBitmapSafety", n = {"$this$toBitmapSafety", "isReuse"}, s = {"L$0", "Z$0"})
    /* loaded from: classes9.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return loa.a(null, 0.0f, false, false, null, this);
        }
    }

    /* compiled from: ITexture.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ float $scale;
        final /* synthetic */ ioa $this_toBitmapSafety;
        final /* synthetic */ boolean $usePbo;

        /* compiled from: ITexture.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "toBitmapExt: ";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ioa ioa, float f, boolean z) {
            super(0);
            this.$this_toBitmapSafety = ioa;
            this.$scale = f;
            this.$usePbo = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            Object obj;
            ioa ioa = this.$this_toBitmapSafety;
            float f = this.$scale;
            boolean z = this.$usePbo;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(ioa.A(f, z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.m("ITexture", 3, r0, a.INSTANCE);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (Bitmap) obj;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.aiunit.vision.ioa r4, float r5, boolean r6, boolean r7, kotlin.jvm.functions.Function2<? super kotlin.jvm.functions.Function0<android.graphics.Bitmap>, ? super kotlin.coroutines.Continuation<? super android.graphics.Bitmap>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r9) {
        /*
            boolean r0 = r9 instanceof com.oplus.aiunit.vision.loa.a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.oplus.aiunit.vision.loa$a r0 = (com.oplus.aiunit.vision.loa.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.loa$a r0 = new com.oplus.aiunit.vision.loa$a
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            boolean r7 = r0.Z$0
            java.lang.Object r4 = r0.L$0
            com.oplus.aiunit.vision.ioa r4 = (com.oplus.aiunit.vision.ioa) r4
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x004f
        L_0x002f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0037:
            kotlin.ResultKt.throwOnFailure(r9)
            r4.L()
            com.oplus.aiunit.vision.loa$b r9 = new com.oplus.aiunit.vision.loa$b
            r9.<init>(r4, r5, r6)
            r0.L$0 = r4
            r0.Z$0 = r7
            r0.label = r3
            java.lang.Object r9 = r8.invoke(r9, r0)
            if (r9 != r1) goto L_0x004f
            return r1
        L_0x004f:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            r4.p()
            if (r7 == 0) goto L_0x0059
            r4.a()
        L_0x0059:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.loa.a(com.oplus.aiunit.vision.ioa, float, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
