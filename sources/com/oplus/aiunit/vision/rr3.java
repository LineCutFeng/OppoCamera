package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.qr3;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudStatusHelperAgent.kt */
/* loaded from: classes9.dex */
public final class rr3 extends qr3.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s8n f9588a;

    public rr3(s8n s8n) {
        this.f9588a = s8n;
    }

    @Override // com.oplus.aiunit.vision.qr3.a
    public final void a(String str) {
        boolean areEqual = Intrinsics.areEqual(str, "/album/sync");
        int i = -1;
        s8n s8n = this.f9588a;
        Context context = null;
        if (areEqual) {
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            if (context != null && qd3.a(context)) {
                i = qr3.d(context, "key_sync_switch_state", false);
            }
            Pair<Integer, Integer> b = sr3.b(i);
            StatusType statusType = StatusType.ALBUM_SYNC;
            int intValue = b.getFirst().intValue();
            au3 au3 = (au3) s8n.f9801a;
            au3.h.post(new zt3(au3, statusType, intValue));
            StatusType statusType2 = StatusType.MOBILE_DATA_SYNC;
            int intValue2 = b.getSecond().intValue();
            au3 au32 = (au3) s8n.f9801a;
            au32.h.post(new zt3(au32, statusType2, intValue2));
        } else if (Intrinsics.areEqual(str, "/album/slimming")) {
            StatusType statusType3 = StatusType.SLIMMING;
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            if (context != null && qd3.a(context)) {
                i = qr3.d(context, "key_gallery_slimming", false);
            }
            au3 au33 = (au3) s8n.f9801a;
            au33.h.post(new zt3(au33, statusType3, i));
        }
    }
}
