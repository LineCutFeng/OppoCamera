package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveContentDrawableRequester.kt */
@SourceDebugExtension({"SMAP\nOLiveContentDrawableRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveContentDrawableRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/drawable/OLiveContentDrawableRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1#2:165\n*E\n"})
/* loaded from: classes9.dex */
public final class tod implements bka {
    public static final zu2 e = new zu2(0, StorageType.DISK_ONLY, null, 0, 0.0f, 28);

    /* renamed from: a  reason: collision with root package name */
    public final sxi f10446a;
    public final rxi b;
    public final g5a c;
    public final fqa d;

    public tod(Context context, sxi sxi, rxi rxi, g5a g5a, fqa fqa) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sxi, "resourceKey");
        Intrinsics.checkNotNullParameter(rxi, "options");
        this.f10446a = sxi;
        this.b = rxi;
        this.c = g5a;
        this.d = fqa;
    }

    @Override // com.oplus.aiunit.vision.bka
    public final Object request() {
        sxi sxi = this.f10446a;
        if (sxi instanceof swb) {
            return (pxa) qi8.b("OLiveContentDrawableRequester.request." + ((swb) sxi).f10117a.z(), new pod(this));
        }
        kg8.c("OLiveContentDrawableRequester", 3, qod.INSTANCE);
        return null;
    }
}
