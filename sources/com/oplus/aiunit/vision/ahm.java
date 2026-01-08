package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeoutDefect.kt */
/* loaded from: classes9.dex */
public final class ahm {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal<a> f1934a = new ThreadLocal<>();
    public static final Handler b = new Handler(Looper.getMainLooper());

    /* compiled from: TimeoutDefect.kt */
    /* loaded from: classes9.dex */
    public static abstract class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public volatile String f1935a;

        public a() {
            this("", "");
        }

        public a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "threadInfo");
            Intrinsics.checkNotNullParameter(str2, "taskInfo");
            this.f1935a = str2;
        }
    }
}
