package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.u1f;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupDataHelper.kt */
/* loaded from: classes8.dex */
public final class v1f extends Lambda implements Function1<u1f.a, String> {
    public static final v1f INSTANCE = new v1f();

    public v1f() {
        super(1);
    }

    public final String invoke(u1f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, TrackHelper.KEY_ENTRY);
        return String.valueOf(aVar.b);
    }
}
