package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginInstanceManager;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlgoAllocator.kt */
/* loaded from: classes9.dex */
public final class xn0 {

    /* renamed from: a  reason: collision with root package name */
    public final ceh f12193a;

    /* compiled from: AlgoAllocator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $algoName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$algoName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[allocatorAlgoInstance], ## createPlugin algoName = "), this.$algoName, " is fail ##");
        }
    }

    public xn0(Application application, ceh ceh) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(ceh, "pluginManagerProxy");
        this.f12193a = ceh;
    }

    public final IPluginFuncDelegate a(String str) {
        Intrinsics.checkNotNullParameter(str, "algoName");
        ceh ceh = this.f12193a;
        ceh.getClass();
        Intrinsics.checkNotNullParameter(str, "algoName");
        IPluginMetaDelegate pluginMetaByName = PluginMetaManager.getInstance(ceh.f2761a).getPluginMetaByName(str);
        Intrinsics.checkNotNullExpressionValue(pluginMetaByName, "getPluginMetaByName(...)");
        Intrinsics.checkNotNullParameter(pluginMetaByName, "meta");
        IPluginFuncDelegate createPlugin = PluginInstanceManager.CREATOR.createPlugin(new PluginContext.Builder().setApplicationContext(ceh.f2761a).setPluginMetaDelegate(pluginMetaByName).build());
        if (createPlugin == null) {
            f96.b(kg8.f6299a, "AlgoAllocator", new a(str));
            Unit unit = Unit.INSTANCE;
        }
        return createPlugin;
    }
}
