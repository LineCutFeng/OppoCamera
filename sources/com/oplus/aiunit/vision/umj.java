package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchTrackHelper.kt */
/* loaded from: classes9.dex */
public final class umj {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static String f10885a;
    @JvmField
    public static String b;
    public static final ConcurrentHashMap<String, Integer> c = new ConcurrentHashMap<>();

    @JvmStatic
    public static final int a(String str) {
        Intrinsics.checkNotNullParameter(str, "word");
        Integer num = c.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @JvmStatic
    public static final void b(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "word");
        c.put(str, Integer.valueOf(i));
    }

    @JvmStatic
    public static final void c(String str, @WorkerThread Function1<? super SingleTrack, Unit> function1) {
        ynm.c(kom.b, str, "2006004", null, false, function1, 12);
    }
}
