package com.oplus.aiunit.vision;

import android.os.Message;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class mx4 extends Lambda implements Function0<z3j> {
    final /* synthetic */ String $bucketId;
    final /* synthetic */ gx4 this$0;

    /* compiled from: CreateAlbumOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ gx4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gx4 gx4) {
            super(1);
            this.this$0 = gx4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            wtb wtb = this.this$0.q;
            if (wtb != null) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.arg1 = i;
                wtb.b.sendMessage(obtain);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mx4(gx4 gx4, String str) {
        super(0);
        this.this$0 = gx4;
        this.$bucketId = str;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.aiunit.vision.gxc, com.oplus.aiunit.vision.ev7] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.z3j invoke() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.gx4 r0 = r7.this$0
            com.oplus.aiunit.vision.gxc r1 = r0.p
            if (r1 == 0) goto L_0x0017
            java.util.ArrayList<com.oplus.aiunit.vision.fue> r2 = r0.m
            java.lang.String r3 = r0.j
            java.lang.String r4 = r7.$bucketId
            com.oplus.aiunit.vision.mx4$a r5 = new com.oplus.aiunit.vision.mx4$a
            r5.<init>(r0)
            r6 = 4
            com.oplus.aiunit.vision.z3j r7 = com.oplus.aiunit.vision.ev7.a.a(r1, r2, r3, r4, r5, r6)
            goto L_0x0018
        L_0x0017:
            r7 = 0
        L_0x0018:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mx4.invoke():com.oplus.aiunit.vision.z3j");
    }
}
