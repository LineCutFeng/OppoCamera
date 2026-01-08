package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.oplus.travelengine.IBinderPool;
import com.oplus.travelengine.api.IOCarService;
import com.oplus.travelengine.control.checker.EngineFeatureChecker;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OCarEngine.kt */
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nOCarEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OCarEngine.kt\ncom/oplus/travelengine/engine/OCarEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
/* loaded from: classes4.dex */
public final class qnd extends i87 {
    public static final qnd j = new qnd();
    public static IOCarService k;

    public static IOCarService f() {
        if (k == null) {
            IBinderPool iBinderPool = i87.b;
            IBinder iBinder = null;
            Context context = null;
            if (iBinderPool != null) {
                Context context2 = i87.c;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                }
                iBinder = iBinderPool.queryBinder(context.getPackageName(), 1);
            }
            k = IOCarService.Stub.asInterface(iBinder);
        }
        return k;
    }

    @Override // com.oplus.aiunit.vision.i87
    public final void d() {
        LinkedHashMap linkedHashMap = js7.f6021a;
        js7.a("feature_cal_navigation", new EngineFeatureChecker("feature_cal_navigation", null, new mnd(), this));
        js7.a("feature_quick_navigation", new EngineFeatureChecker("feature_quick_navigation", CollectionsKt.mutableListOf(new l51(new k51("com.oplus.travelengine", 13000002))), new pj8(1), this));
        js7.a("feature_address_to_car", new EngineFeatureChecker("feature_address_to_car", CollectionsKt.mutableListOf(new l51(new k51("com.oplus.travelengine", 13000002), new k51("com.oplus.ocar", 13000001)), new snd()), new nnd(), this));
        js7.a("feature_address_collect", new EngineFeatureChecker("feature_address_collect", CollectionsKt.mutableListOf(new l51(new k51("com.oplus.travelengine", 13000002))), new ond(), this));
        Bundle bundle = new Bundle();
        bundle.putInt("shake_navi_api_type", 0);
        Unit unit = Unit.INSTANCE;
        js7.a("feature_shake_navigation", new d01(bundle, CollectionsKt.mutableListOf(new l51(new k51("com.oplus.travelengine", 13000002))), this));
    }

    @Override // com.oplus.aiunit.vision.i87
    public final void e() {
        k = null;
    }
}
