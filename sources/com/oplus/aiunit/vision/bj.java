package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiwidgets.sdk.IAIWidgetProvider;
import com.oplus.aiwidgets.sdk.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIWidgetsResolver.kt */
@SourceDebugExtension({"SMAP\nAIWidgetsResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetsResolver.kt\ncom/oplus/aiwidgets/sdk/AIWidgetsResolver\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,413:1\n526#2:414\n511#2,6:415\n215#3,2:421\n215#3,2:423\n1#4:425\n*S KotlinDebug\n*F\n+ 1 AIWidgetsResolver.kt\ncom/oplus/aiwidgets/sdk/AIWidgetsResolver\n*L\n240#1:414\n240#1:415,6\n242#1:421,2\n259#1:423,2\n*E\n"})
/* loaded from: classes7.dex */
public final class bj {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2383a;
    public final wla b;
    public IAIWidgetProvider c;
    public final ConcurrentHashMap<Long, List<d7n>> d = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, AtomicLong> e = new ConcurrentHashMap<>();
    public final Lazy f;
    public final a g;

    public bj(Context context, vi viVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viVar, "serviceStatusListener");
        this.f2383a = context;
        this.b = viVar;
        Lazy lazy = LazyKt.lazy(xi.INSTANCE);
        this.f = lazy;
        a aVar = new a(this);
        this.g = aVar;
        ExecutorService executorService = (ExecutorService) lazy.getValue();
        Log.d("AIWidgets.AIWidgetsResolver", "bindAIWidgetService");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.aiwidgets", "com.oplus.aiwidgets.service.AIWidgetProviderService"));
        intent.setAction("ACTION_GET_PROVIDER");
        boolean bindService = context.bindService(intent, aVar, 1);
        Log.d("AIWidgets.AIWidgetsResolver", "bindAIWidgetService = " + bindService);
    }

    public final synchronized void a(long j) {
        boolean z;
        if (this.c == null) {
            Log.e("AIWidgets.AIWidgetsResolver", "teardown: aiWidgetProvider is null");
        } else if (!this.e.containsKey(Long.valueOf(j))) {
            Log.e("AIWidgets.AIWidgetsResolver", "teardown with invalid client " + j);
        } else {
            Log.d("AIWidgets.AIWidgetsResolver", "teardown and unbind service " + j);
            try {
                ConcurrentHashMap<Long, List<d7n>> concurrentHashMap = this.d;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Long, List<d7n>> entry : concurrentHashMap.entrySet()) {
                    if (((entry.getKey().longValue() >> 32) & j) == j) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    this.d.remove(entry2.getKey());
                }
                this.e.remove(Long.valueOf(j));
                IAIWidgetProvider iAIWidgetProvider = this.c;
                if (iAIWidgetProvider != null) {
                    iAIWidgetProvider.teardown(j);
                }
            } catch (RemoteException e) {
                String message = e.getMessage();
                Log.e("AIWidgets.AIWidgetsResolver", "teardown: error " + message);
            }
        }
    }
}
