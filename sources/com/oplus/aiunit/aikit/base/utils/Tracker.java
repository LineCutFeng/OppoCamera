package com.oplus.aiunit.aikit.base.utils;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class Tracker {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "Tracker";
    private final ConcurrentHashMap<String, Long> trackMap = new ConcurrentHashMap<>();

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void beginTrack(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.trackMap.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void endTrack(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Long l = this.trackMap.get(str);
        if (l != null) {
            this.trackMap.put(str, Long.valueOf(System.currentTimeMillis() - l.longValue()));
        }
    }

    public final long getCostTime(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (this.trackMap.get(str) == null) {
            return 0;
        }
        Long l = this.trackMap.get(str);
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }
}
