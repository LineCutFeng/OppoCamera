package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlgoInstanceManager.kt */
@SourceDebugExtension({"SMAP\nAlgoInstanceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoInstanceManager.kt\ncom/oplus/gallery/framework/editingability/algo/AlgoInstanceManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,89:1\n1#2:90\n215#3,2:91\n*S KotlinDebug\n*F\n+ 1 AlgoInstanceManager.kt\ncom/oplus/gallery/framework/editingability/algo/AlgoInstanceManager\n*L\n84#1:91,2\n*E\n"})
/* loaded from: classes9.dex */
public final class fo0 {

    /* renamed from: a  reason: collision with root package name */
    public final Map<AvEffect, y3a> f4219a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final xn0 c;

    public fo0(Application application, ConcurrentHashMap concurrentHashMap, ceh ceh) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(concurrentHashMap, "algoRegistry");
        Intrinsics.checkNotNullParameter(ceh, "pluginManagerProxy");
        this.f4219a = concurrentHashMap;
        this.c = new xn0(application, ceh);
    }
}
