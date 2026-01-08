package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AihdTrackHelper.kt */
/* loaded from: classes10.dex */
public final class cb0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2701a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AihdTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_face_hd", false, 6));
        }
    }

    @JvmStatic
    public static final void a(int i, Integer num, Integer num2, Long l, z90 z90) {
        int i2;
        int i3;
        long j;
        int i4;
        boolean z;
        Float f;
        Boolean bool;
        Integer num3;
        kg8.b("AihdTrackHelper", 3, "[trackAihdAction] resultType:" + i + " errorCode:" + num + ", refusedType:" + num2);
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
        int i5 = 1;
        if (z90 == null || (num3 = z90.j) == null) {
            i4 = 1;
        } else {
            i4 = num3.intValue();
        }
        if (z90 == null || (bool = z90.g) == null) {
            z = false;
        } else {
            z = bool.booleanValue();
        }
        if (!(z90 == null || (f = z90.f12894a) == null)) {
            i5 = tgc.x(f.floatValue());
        }
        bb0 bb0 = new bb0(i, i2, i3, j, i4, z, i5);
        Intrinsics.checkNotNullParameter(bb0, TrackHelper.KEY_ENTRY);
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new db0(bb0, null), 2, null);
    }
}
