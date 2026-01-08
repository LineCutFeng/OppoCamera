package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class u4g extends Lambda implements Function1<Integer, Boolean> {
    final /* synthetic */ qlc $mediaItem;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $key;
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, boolean z) {
            super(0);
            this.$key = num;
            this.$result = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkOliveVideoSupportWithCache] cache miss, computing for mediaId: " + this.$key.intValue() + ", result=" + this.$result;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u4g(qlc qlc) {
        super(1);
        this.$mediaItem = qlc;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x006c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(java.lang.Integer r11) {
        /*
            r10 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.oplus.aiunit.vision.u6e r0 = com.oplus.aiunit.vision.u6e.f10680a
            com.oplus.aiunit.vision.qlc r2 = r10.$mediaItem
            r0.getClass()
            java.lang.String r10 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r10)
            com.oplus.aiunit.vision.qlc r10 = com.oplus.aiunit.vision.vlc.B(r2)
            r0 = 0
            r7 = 1
            if (r10 == 0) goto L_0x0023
            int r10 = r10.D()
            r1 = 8
            if (r10 != r1) goto L_0x0023
            r10 = r7
            goto L_0x0024
        L_0x0023:
            r10 = r0
        L_0x0024:
            java.lang.String r8 = "OliveVideoSupportChecker"
            r9 = 3
            if (r10 != 0) goto L_0x002f
            com.oplus.aiunit.vision.x6e r10 = com.oplus.aiunit.vision.x6e.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r8, r9, r10)
            goto L_0x0052
        L_0x002f:
            com.oplus.aiunit.vision.u6e$b r10 = com.oplus.aiunit.vision.u6e.c(r2)
            if (r10 != 0) goto L_0x0036
            goto L_0x0052
        L_0x0036:
            com.oplus.aiunit.vision.u6e$a r1 = com.oplus.aiunit.vision.u6e.b(r2)
            if (r1 != 0) goto L_0x0049
            com.oplus.aiunit.vision.kb5 r1 = new com.oplus.aiunit.vision.kb5
            r1.<init>()
            long r3 = r10.f10682a
            long r5 = r10.b
            com.oplus.aiunit.vision.u6e$a r1 = com.oplus.aiunit.vision.u6e.a(r1, r2, r3, r5)
        L_0x0049:
            r10 = 0
            if (r1 != 0) goto L_0x0054
            com.oplus.aiunit.vision.y6e r1 = com.oplus.aiunit.vision.y6e.INSTANCE
            r2 = 4
            com.oplus.aiunit.vision.kg8.s(r8, r9, r10, r1, r2)
        L_0x0052:
            r10 = r0
            goto L_0x006a
        L_0x0054:
            com.oplus.aiunit.vision.fin r2 = new com.oplus.aiunit.vision.fin
            int r3 = r1.f10681a
            int r4 = r1.b
            float r5 = r1.c
            r2.<init>(r3, r4, r5, r10)
            com.oplus.aiunit.vision.qgn r10 = new com.oplus.aiunit.vision.qgn
            java.lang.String r1 = r1.d
            r10.<init>(r1, r0, r0)
            boolean r10 = com.oplus.aiunit.vision.z64.d(r2, r10)
        L_0x006a:
            if (r10 != r7) goto L_0x006d
            r0 = r7
        L_0x006d:
            com.oplus.aiunit.vision.u4g$a r10 = new com.oplus.aiunit.vision.u4g$a
            r10.<init>(r11, r0)
            java.lang.String r11 = "PhotoMenuControlViewModel"
            com.oplus.aiunit.vision.kg8.c(r11, r9, r10)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u4g.invoke(java.lang.Integer):java.lang.Boolean");
    }
}
