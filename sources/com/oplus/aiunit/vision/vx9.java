package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.heytap.nearx.cloudconfig.api.ConfigParser;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyCenterHelper.kt */
/* loaded from: classes6.dex */
public final class vx9 implements ConfigParser {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ija f11453a;
    public final /* synthetic */ c51 b;

    public vx9(ija ija, c51 c51) {
        this.f11453a = ija;
        this.b = c51;
    }

    @Override // com.heytap.nearx.cloudconfig.api.ConfigParser
    public final Pair<String, Integer> configInfo(Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, NotificationCompat.CATEGORY_SERVICE);
        if (Intrinsics.areEqual(cls, e0a.class)) {
            return new Pair<>(this.f11453a.e, -1);
        }
        if (Intrinsics.areEqual(cls, o2k.class)) {
            return new Pair<>(this.b.c, -1);
        }
        if (Intrinsics.areEqual(cls, a5j.class)) {
            return new Pair<>("RetryUrl", -1);
        }
        if (Intrinsics.areEqual(cls, lg9.class)) {
            return new Pair<>("GSLB", -1);
        }
        return new Pair<>("", -1);
    }
}
