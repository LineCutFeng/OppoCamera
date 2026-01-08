package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoTrackAdapter.kt */
/* loaded from: classes9.dex */
public final class kkd extends dlm {

    /* renamed from: a  reason: collision with root package name */
    public static final kkd f6356a = new kkd();

    @Override // com.oplus.aiunit.vision.dlm
    public final void c() {
        kg8.e("NoTrackAdapter", "onPause: is called", null);
    }

    @Override // com.oplus.aiunit.vision.dlm
    public final void d() {
        kg8.e("NoTrackAdapter", "onResume: is called", null);
    }

    @Override // com.oplus.aiunit.vision.dlm
    public final void e(String str, String str2, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(hashMap, "values");
        kg8.e("NoTrackAdapter", "send: event " + str2 + ", value " + hashMap, null);
    }
}
