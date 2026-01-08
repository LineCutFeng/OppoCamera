package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewDataPool.kt */
/* loaded from: classes8.dex */
public final class vln {

    /* renamed from: a  reason: collision with root package name */
    public final int f11321a;
    public Pools.SynchronizedPool<vam> b;

    public vln() {
        this(30);
    }

    public static void a(vam vam, qlc qlc, int i, bw1 bw1) {
        Intrinsics.checkNotNullParameter(vam, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(bw1, "updatePropertiesAction");
        String fue = qlc.b.toString();
        Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
        vam.setId(fue);
        vam.setPosition(i);
        vam.b = qlc.f13572a;
        vam.d = null;
        vam.c = qlc.G();
        String H = qlc.H();
        Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
        Intrinsics.checkNotNullParameter(H, "<set-?>");
        vam.f11169a = H;
        vam.setModelType("");
        bw1.invoke((bw1) vam.f, (ExtraMap) qlc);
    }

    public vln(int i) {
        this.f11321a = i;
        this.b = new Pools.SynchronizedPool<>(i);
    }
}
