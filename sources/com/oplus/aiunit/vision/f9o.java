package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class f9o extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ o9o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f9o(o9o o9o, Bitmap bitmap) {
        super(0);
        this.this$0 = o9o;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Unit unit;
        o9o o9o = this.this$0;
        Bitmap bitmap = this.$bitmap;
        z1a z1a = o9o.c;
        g5a g5a = (g5a) z1a.c(g5a.class);
        boolean z = false;
        if (g5a != null) {
            try {
                Result.Companion companion = Result.Companion;
                c7a c7a = (c7a) z1a.c(c7a.class);
                if (c7a != null) {
                    if (Intrinsics.areEqual(c7a.n5(), Boolean.TRUE)) {
                        c7a.N2(ColorSpace.get(ColorSpace.Named.DISPLAY_P3), bitmap);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(c7a, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(unit));
                if (r1 != null) {
                    kg8.m("YuvBitmapRequester", 3, r1, r9o.INSTANCE);
                    AutoCloseableKt.closeFinally(g5a, null);
                } else {
                    lu2 a2 = mu2.a(o9o.b, tjd.f10378a);
                    if (a2 == null) {
                        AutoCloseableKt.closeFinally(g5a, null);
                    } else {
                        zu2 zu2 = new zu2(5, StorageType.MEMORY_AND_DISK, StorageQuality.HIGH_QUALITY, 0, 0.0f, 24);
                        g5a.e n8 = g5a.n8();
                        bv2 b = n8 != null ? n8.b(a2, bitmap, zu2) : null;
                        if (b != null) {
                            z = b.a();
                        }
                        AutoCloseableKt.closeFinally(g5a, null);
                    }
                }
            }
        } else {
            kg8.s("YuvBitmapRequester", 3, null, s9o.INSTANCE, 4);
        }
        return Boolean.valueOf(z);
    }
}
