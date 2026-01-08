package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a4f;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetDataHelper.kt */
/* loaded from: classes8.dex */
public final class b4f extends Lambda implements Function1<a4f.a, String> {
    public static final b4f INSTANCE = new b4f();

    public b4f() {
        super(1);
    }

    public final String invoke(a4f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, TrackHelper.KEY_ENTRY);
        return String.valueOf(aVar.b);
    }
}
