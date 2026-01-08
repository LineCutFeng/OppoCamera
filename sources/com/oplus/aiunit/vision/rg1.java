package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvAlgoManager.kt */
/* loaded from: classes9.dex */
public final class rg1 {

    /* renamed from: a  reason: collision with root package name */
    public final ceh f9457a;
    public final ConcurrentHashMap<AvEffect, y3a> b;
    public final fo0 c;

    public rg1(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        ceh ceh = new ceh(application);
        this.f9457a = ceh;
        ConcurrentHashMap<AvEffect, y3a> concurrentHashMap = new ConcurrentHashMap<>();
        this.b = concurrentHashMap;
        this.c = new fo0(application, concurrentHashMap, ceh);
    }

    public final boolean a(AvEffect avEffect, pg1 pg1, Map map) {
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        Intrinsics.checkNotNullParameter(pg1, "algoInfo");
        Intrinsics.checkNotNullParameter(map, "config");
        String d = pg1.d();
        ceh ceh = this.f9457a;
        ceh.getClass();
        Intrinsics.checkNotNullParameter(d, "algoName");
        boolean registerPlugin = PluginMetaManager.getInstance(ceh.f2761a).registerPlugin(d);
        if (registerPlugin) {
            this.b.put(avEffect, pg1);
        }
        return registerPlugin;
    }
}
