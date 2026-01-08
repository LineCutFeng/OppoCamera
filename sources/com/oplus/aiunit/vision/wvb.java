package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalImageRegionDecoderRequester.kt */
/* loaded from: classes9.dex */
public final class wvb implements bka {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11874a;
    public final swb b;
    public final z1a c;
    public final Lazy d = LazyKt.lazy(new a(this));

    /* compiled from: LocalImageRegionDecoderRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ wvb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wvb wvb) {
            super(0);
            this.this$0 = wvb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.this$0.c.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_support_ultra_hdr", false);
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                    th = null;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    public wvb(Context context, swb swb, z1a z1a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "resourceKey");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f11874a = context;
        this.b = swb;
        this.c = z1a;
    }

    @Override // com.oplus.aiunit.vision.bka
    public final Object request() {
        Object fie;
        swb swb = this.b;
        qwb qwb = swb.f10117a;
        if (qwb.j0 == -1) {
            kg8.o("LocalImageRegionDecoderRequester", "loadStatus " + qwb.j0 + " not valid.", null);
            return null;
        }
        String c = swb.c();
        if (TextUtils.isEmpty(c)) {
            kg8.o("LocalImageRegionDecoderRequester", "filePath is empty", null);
            return null;
        }
        Uri a2 = swb.a();
        if (a2 == null) {
            kg8.s("LocalImageRegionDecoderRequester", 3, null, xvb.INSTANCE, 4);
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            g52 f = c95.f(c);
            if (f != null) {
                ad2 ad2 = new ad2(c, Long.valueOf(swb.b()));
                Intrinsics.checkNotNullParameter(ad2, "tombstone");
                f.d = ad2;
            } else {
                f = null;
            }
            if (f == null) {
                kg8.s("LocalImageRegionDecoderRequester", 3, null, yvb.INSTANCE, 4);
                return null;
            } else if (!((Boolean) this.d.getValue()).booleanValue()) {
                return f;
            } else {
                boolean i = ehc.i(qwb.Q(), 262144);
                Context context = this.f11874a;
                if (i) {
                    fie = new nvb(f, c, context, a2);
                } else if (!ehc.i(qwb.Q(), 536870912)) {
                    return new j3n(f, c);
                } else {
                    fie = new fie(f, c, context, a2);
                }
                return fie;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 == null) {
                return null;
            }
            n4c.b(c2, new StringBuilder("Region decode fail "), "LocalImageRegionDecoderRequester", null);
            return null;
        }
    }
}
