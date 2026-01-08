package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import kotlin.Result;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class q9o extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ o9o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q9o(o9o o9o) {
        super(0);
        this.this$0 = o9o;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        o9o o9o = this.this$0;
        g5a g5a = (g5a) o9o.c.c(g5a.class);
        th = 0;
        if (g5a == null) {
            return th;
        }
        try {
            lu2 a2 = mu2.a(o9o.b, tjd.f10378a);
            if (a2 == null) {
                return th;
            }
            zu2 zu2 = new zu2(5, StorageType.MEMORY_AND_DISK, StorageQuality.HIGH_QUALITY, 0, 0.0f, 24);
            Result.Companion companion = Result.Companion;
            g5a.e n8 = g5a.n8();
            return n8 != null ? n8.a(a2, zu2) : th;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(g5a, th);
            }
        }
    }
}
