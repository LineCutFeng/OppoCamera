package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalVideoRequest.kt */
/* loaded from: classes8.dex */
public final class uxb extends pra {
    public final lxb o;
    public final wn9 p;

    /* compiled from: LocalVideoRequest.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ uxb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uxb uxb) {
            super(0);
            this.this$0 = uxb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDecodeOriginal. can't decode original. skip. id=" + this.this$0.o.g + " requestFlags=" + this.this$0.f;
        }
    }

    /* compiled from: LocalVideoRequest.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<dsa> {
        final /* synthetic */ fcb $jc;
        final /* synthetic */ int $type;
        final /* synthetic */ uxb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(uxb uxb, int i, fcb fcb) {
            super(0);
            this.this$0 = uxb;
            this.$type = i;
            this.$jc = fcb;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
            jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 0, insn: 0x00a3: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r0 I:??[OBJECT, ARRAY]), block:B:39:0x00a3
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
            */
        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.aiunit.vision.dsa invoke() {
            /*
                r6 = this;
                com.oplus.aiunit.vision.uxb r0 = r6.this$0
                int r1 = r6.$type
                int r1 = com.oplus.aiunit.vision.m6m.e(r1)
                com.oplus.aiunit.vision.lxb r2 = r0.o
                r3 = 0
                com.oplus.aiunit.vision.wn9 r4 = r0.p     // Catch: Exception -> 0x0082, all -> 0x0080
                boolean r5 = r4.f11780a     // Catch: Exception -> 0x0082, all -> 0x0080
                com.oplus.aiunit.vision.z85 r5 = com.oplus.aiunit.vision.e5m.a(r2, r5)     // Catch: Exception -> 0x0082, all -> 0x0080
                com.oplus.aiunit.vision.z85 r4 = com.oplus.aiunit.vision.e5m.b(r5, r4)     // Catch: Exception -> 0x0082, all -> 0x0080
                r5 = 0
                com.oplus.aiunit.vision.uin r4 = com.oplus.aiunit.vision.vin.a(r4, r5)     // Catch: Exception -> 0x0082, all -> 0x0080
                boolean r5 = r4 instanceof com.oplus.aiunit.vision.qrc     // Catch: all -> 0x0075
                android.content.Context r0 = r0.f8626a
                if (r5 == 0) goto L_0x002f
                android.net.Uri r2 = r2.e()     // Catch: all -> 0x0075
                java.lang.String r5 = "getContentUri(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)     // Catch: all -> 0x0075
                r4.setDataSource(r0, r2)     // Catch: all -> 0x0075
                goto L_0x0057
            L_0x002f:
                java.lang.String r5 = r2.w()     // Catch: all -> 0x0075
                int r2 = r2.g     // Catch: all -> 0x0075
                java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: all -> 0x0075
                android.net.Uri r2 = com.oplus.aiunit.vision.wnc.p(r5, r2)     // Catch: all -> 0x0075
                android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: all -> 0x0075
                java.lang.String r5 = "r"
                android.os.ParcelFileDescriptor r0 = r0.openFileDescriptor(r2, r5)     // Catch: all -> 0x0075
                if (r0 == 0) goto L_0x0057
                java.io.FileDescriptor r2 = r0.getFileDescriptor()     // Catch: all -> 0x0075
                java.lang.String r5 = "getFileDescriptor(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)     // Catch: all -> 0x0075
                r4.setDataSource(r2)     // Catch: all -> 0x0075
                goto L_0x0058
            L_0x0057:
                r0 = r3
            L_0x0058:
                r4.n(r1)     // Catch: all -> 0x0073
                r1 = -1
                com.oplus.aiunit.vision.dsa r1 = r4.a(r1)     // Catch: all -> 0x0073
                if (r1 == 0) goto L_0x006b
                android.graphics.Bitmap r1 = r1.f     // Catch: all -> 0x0073
                if (r1 == 0) goto L_0x006b
                android.graphics.Bitmap r1 = com.oplus.aiunit.vision.w85.l(r1)     // Catch: all -> 0x0073
                goto L_0x006c
            L_0x006b:
                r1 = r3
            L_0x006c:
                kotlin.io.CloseableKt.closeFinally(r4, r3)     // Catch: Exception -> 0x007e, all -> 0x00a2
                com.oplus.aiunit.vision.yfa.a(r0)
                goto L_0x0090
            L_0x0073:
                r1 = move-exception
                goto L_0x0078
            L_0x0075:
                r0 = move-exception
                r1 = r0
                r0 = r3
            L_0x0078:
                throw r1     // Catch: all -> 0x0079
            L_0x0079:
                r2 = move-exception
                kotlin.io.CloseableKt.closeFinally(r4, r1)     // Catch: Exception -> 0x007e, all -> 0x00a2
                throw r2     // Catch: Exception -> 0x007e, all -> 0x00a2
            L_0x007e:
                r1 = move-exception
                goto L_0x0085
            L_0x0080:
                r6 = move-exception
                goto L_0x00a4
            L_0x0082:
                r0 = move-exception
                r1 = r0
                r0 = r3
            L_0x0085:
                java.lang.String r2 = "LocalVideoRequest"
                java.lang.String r4 = "decodeVideoThumbnailWithKeyFrame, error"
                com.oplus.aiunit.vision.kg8.o(r2, r4, r1)     // Catch: all -> 0x00a2
                com.oplus.aiunit.vision.yfa.a(r0)
                r1 = r3
            L_0x0090:
                if (r1 == 0) goto L_0x00a1
                com.oplus.aiunit.vision.fcb r6 = r6.$jc
                boolean r6 = r6.isCancelled()
                if (r6 == 0) goto L_0x009b
                goto L_0x00a1
            L_0x009b:
                com.oplus.aiunit.vision.dsa r6 = new com.oplus.aiunit.vision.dsa
                r6.<init>(r1, r3)
                r3 = r6
            L_0x00a1:
                return r3
            L_0x00a2:
                r6 = move-exception
                r3 = r0
            L_0x00a4:
                com.oplus.aiunit.vision.yfa.a(r3)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uxb.b.invoke():com.oplus.aiunit.vision.dsa");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uxb(Context context, t5o t5o, rxi rxi, lxb lxb, wn9 wn9) {
        super(context, t5o, rxi, lxb, 0, 48);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(lxb, "localVideo");
        Intrinsics.checkNotNullParameter(wn9, "hardwareDecoderConfig");
        this.o = lxb;
        this.p = wn9;
    }

    @Override // com.oplus.aiunit.vision.pra
    public final dsa c(fcb fcb, int i) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        if ((this.f & 8) != 8) {
            return (dsa) qi8.b("LocalVideo.origin", new b(this, i, fcb));
        }
        kg8.i("LocalVideoRequest", new a(this), 2);
        return null;
    }
}
