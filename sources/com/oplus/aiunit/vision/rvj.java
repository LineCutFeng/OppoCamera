package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendByNearbyShare.kt */
/* loaded from: classes10.dex */
public final class rvj extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ SendByNearbyShare this$0;

    /* compiled from: SendByNearbyShare.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SendByNearbyShare this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SendByNearbyShare sendByNearbyShare) {
            super(1);
            this.this$0 = sendByNearbyShare;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            SendByNearbyShare.a(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rvj(SendByNearbyShare sendByNearbyShare) {
        super(1);
        this.this$0 = sendByNearbyShare;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003b, code lost:
        if (r6.h() == true) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.util.Set<com.oplus.aiunit.vision.fue> r6) {
        /*
            r5 = this;
            com.oplus.gallery.business_lib.util.ShareUtils.n(r6)
            com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare r6 = r5.this$0
            android.content.pm.ResolveInfo r0 = r6.k
            r1 = 0
            if (r0 == 0) goto L_0x0011
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            if (r0 == 0) goto L_0x0011
            java.lang.String r0 = r0.packageName
            goto L_0x0012
        L_0x0011:
            r0 = r1
        L_0x0012:
            com.oplus.aiunit.vision.cpj r6 = r6.getSecurityShareHelper()
            r2 = 0
            if (r6 == 0) goto L_0x002e
            com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare r3 = r5.this$0
            boolean r4 = r6.i()
            if (r4 == 0) goto L_0x002e
            com.oplus.aiunit.vision.rvj$a r5 = new com.oplus.aiunit.vision.rvj$a
            r5.<init>(r3)
            r6.d = r5
            android.content.Intent r5 = r3.e
            r6.j(r2, r5, r0)
            return
        L_0x002e:
            com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare r6 = r5.this$0
            com.oplus.aiunit.vision.cpj r6 = r6.getSecurityShareHelper()
            if (r6 == 0) goto L_0x003e
            boolean r6 = r6.h()
            r3 = 1
            if (r6 != r3) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r3 = r2
        L_0x003f:
            if (r3 == 0) goto L_0x006d
            boolean r6 = com.oplus.gallery.business_lib.util.ShareUtils.i(r0)
            if (r6 == 0) goto L_0x006d
            com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare r6 = r5.this$0
            com.oplus.aiunit.vision.q6k r3 = r6.m
            if (r3 == 0) goto L_0x0072
            com.oplus.aiunit.vision.cpj r6 = r6.getSecurityShareHelper()
            if (r6 == 0) goto L_0x005a
            boolean r6 = r6.g
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L_0x005b
        L_0x005a:
            r6 = r1
        L_0x005b:
            com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare r5 = r5.this$0
            com.oplus.aiunit.vision.cpj r5 = r5.getSecurityShareHelper()
            if (r5 == 0) goto L_0x0069
            boolean r5 = r5.h
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
        L_0x0069:
            com.oplus.aiunit.vision.q6k.b(r3, r2, r6, r1, r0)
            goto L_0x0072
        L_0x006d:
            com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare r5 = r5.this$0
            com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare.a(r5)
        L_0x0072:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rvj.invoke(java.util.Set):void");
    }
}
