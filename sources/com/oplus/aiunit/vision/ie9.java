package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class ie9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $canOperateOptimization;
    final /* synthetic */ nc9 $targetState;
    final /* synthetic */ re9 this$0;

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $originBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$originBitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lg2.b(new StringBuilder("<closeResolutionOptimize> going to paste face.  originImg="), this.$originBitmap, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<closeResolutionOptimize> faceData not exist! close failed.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<closeResolutionOptimize> pastedBitmap is null! close failed.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<closeResolutionOptimize> original bitmap does not exist in cache and FE! close failed!";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ie9(re9 re9, Function1<? super Boolean, Unit> function1, nc9 nc9) {
        super(0);
        this.this$0 = re9;
        this.$canOperateOptimization = function1;
        this.$targetState = nc9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.re9 r0 = r9.this$0
            android.graphics.Bitmap r0 = r0.m0()
            r1 = 3
            java.lang.String r2 = "GroupPhotoSheet"
            r3 = 0
            if (r0 == 0) goto L_0x0096
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r4 = r9.$canOperateOptimization
            com.oplus.aiunit.vision.re9 r5 = r9.this$0
            com.oplus.aiunit.vision.nc9 r9 = r9.$targetState
            if (r4 == 0) goto L_0x0019
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r4.invoke(r6)
        L_0x0019:
            com.oplus.aiunit.vision.ie9$a r6 = new com.oplus.aiunit.vision.ie9$a
            r6.<init>(r0)
            r7 = 5
            com.oplus.aiunit.vision.kg8.c(r2, r7, r6)
            java.util.LinkedHashMap r6 = r5.T
            java.lang.String r7 = com.oplus.aiunit.vision.re9.g0(r9)
            java.lang.Object r6 = r6.get(r7)
            com.oplus.aiunit.vision.zh8 r6 = (com.oplus.aiunit.vision.zh8) r6
            if (r6 != 0) goto L_0x006f
            android.net.Uri r6 = r5.h0()
            if (r6 != 0) goto L_0x003c
            com.oplus.aiunit.vision.zd6 r6 = r5.e
            com.oplus.aiunit.vision.r86 r6 = r6.b
            android.net.Uri r6 = r6.t
        L_0x003c:
            if (r6 == 0) goto L_0x005e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.oplus.aiunit.vision.lba r7 = r5.i0()
            if (r7 == 0) goto L_0x005e
            com.oplus.aiunit.vision.uu8 r6 = r7.t8(r6)
            if (r6 == 0) goto L_0x005e
            com.oplus.aiunit.vision.nc9 r7 = new com.oplus.aiunit.vision.nc9
            r8 = -1
            r7.<init>(r8, r8)
            r8 = 0
            r7.f7534a = r8
            r7.b = r8
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r5.e0(r6, r7)
            goto L_0x005f
        L_0x005e:
            r6 = r3
        L_0x005f:
            if (r6 == 0) goto L_0x0062
            goto L_0x006f
        L_0x0062:
            com.oplus.aiunit.vision.ie9$b r9 = com.oplus.aiunit.vision.ie9.b.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r1, r9)
            if (r4 == 0) goto L_0x006e
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r4.invoke(r9)
        L_0x006e:
            return
        L_0x006f:
            boolean r7 = r6 instanceof com.oplus.aiunit.vision.uu8
            if (r7 == 0) goto L_0x007a
            com.oplus.aiunit.vision.uu8 r6 = (com.oplus.aiunit.vision.uu8) r6
            android.graphics.Bitmap r0 = com.oplus.aiunit.vision.qb9.b(r0, r6)
            goto L_0x007b
        L_0x007a:
            r0 = r3
        L_0x007b:
            if (r0 != 0) goto L_0x008a
            com.oplus.aiunit.vision.ie9$c r9 = com.oplus.aiunit.vision.ie9.c.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r1, r9)
            if (r4 == 0) goto L_0x0089
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r4.invoke(r9)
        L_0x0089:
            return
        L_0x008a:
            r5.s0(r0, r9)
            if (r4 == 0) goto L_0x0096
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r4.invoke(r9)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L_0x0096:
            if (r3 != 0) goto L_0x009d
            com.oplus.aiunit.vision.ie9$d r9 = com.oplus.aiunit.vision.ie9.d.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r1, r9)
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ie9.invoke():void");
    }
}
