package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HandlerThreadWrapper.kt */
/* loaded from: classes9.dex */
public final class mn9 {

    /* renamed from: a  reason: collision with root package name */
    public final HandlerThread f7244a;
    public Handler b;
    public final ConcurrentHashMap<Integer, Function1<Message, Unit>> c;

    public mn9() {
        this("HandlerThreadWrapper");
    }

    public static void a(mn9 mn9, int i, Object obj, Function1 function1, int i2) {
        if ((i2 & 2) != 0) {
            obj = null;
        }
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        Handler handler = mn9.b;
        if (handler != null) {
            Message obtain = Message.obtain(handler, i, obj);
            if (function1 != null) {
                Intrinsics.checkNotNull(obtain);
                function1.invoke(obtain);
            }
            handler.sendMessage(obtain);
            return;
        }
        kg8.H("HandlerThreadWrapper", 3, ln9.INSTANCE);
    }

    public final void b(int i, Function1<? super Message, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "handler");
        ConcurrentHashMap<Integer, Function1<Message, Unit>> concurrentHashMap = this.c;
        if (concurrentHashMap.putIfAbsent(Integer.valueOf(i), function1) == null) {
            concurrentHashMap.put(Integer.valueOf(i), function1);
            return;
        }
        throw new IllegalArgumentException(onb.a("Handler for message what=", i, " is already registered."));
    }

    public mn9(String str) {
        Intrinsics.checkNotNullParameter(str, "threadName");
        this.f7244a = new HandlerThread(str);
        this.c = new ConcurrentHashMap<>();
    }
}
