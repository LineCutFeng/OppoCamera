package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIGraffitiTrackHelper.kt */
/* loaded from: classes10.dex */
public final class ae {
    @JvmStatic
    public static final void a(int i, Integer num, Integer num2, Long l) {
        int i2;
        int i3;
        long j;
        kg8.b("AIGraffitiTrackHelper", 3, "[trackAihdAction] resultType:" + i + " errorCode:" + num + ", refusedType:" + num2);
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        if (num2 != null) {
            i3 = num2.intValue();
        } else {
            i3 = 0;
        }
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        yd ydVar = new yd(i, i2, i3, j);
        Intrinsics.checkNotNullParameter(ydVar, TrackHelper.KEY_ENTRY);
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new zd(ydVar, null), 2, null);
    }
}
