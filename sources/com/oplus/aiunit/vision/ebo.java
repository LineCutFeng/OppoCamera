package com.oplus.aiunit.vision;

import com.oplus.cardwidget.util.Logger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ebo {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<String, ExecutorService> f3627a = new ConcurrentHashMap<>();

    public static void a(String str, Function0 function0) {
        Future<?> future;
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(function0, "run");
        ExecutorService executorService = f3627a.get(str);
        if (executorService == null) {
            future = null;
        } else {
            future = executorService.submit(new jao(0, str, function0));
        }
        if (future == null) {
            Logger logger = Logger.INSTANCE;
            logger.e("ExecutorTask", "runOnDataThread widgetCode(" + str + ") is illegal or target card is destroy");
        }
    }
}
