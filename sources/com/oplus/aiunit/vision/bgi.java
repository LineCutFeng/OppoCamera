package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RealShowTimeInstrument.kt */
/* loaded from: classes9.dex */
public final class bgi {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f2359a = fo7.h("debug.realshowtime.switch", false);
    public static final LinkedHashMap b = new LinkedHashMap();

    /* compiled from: RealShowTimeInstrument.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public long f2360a;
        public long b;

        public final String toString() {
            return tmc.a(new StringBuilder("ShowTime(costTime="), this.b, "ms)");
        }
    }

    @JvmStatic
    public static final void a(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (f2359a) {
            LinkedHashMap linkedHashMap = b;
            a aVar = (a) linkedHashMap.get(str);
            if (aVar != null) {
                long currentTimeMillis = System.currentTimeMillis() - aVar.f2360a;
                aVar.b = currentTimeMillis;
                kg8.K("RealShowTimeInstrument", str + " costTime:" + currentTimeMillis, null);
                return;
            }
            linkedHashMap.remove(str);
        }
    }

    @JvmStatic
    public static final void b(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (f2359a) {
            kg8.K("RealShowTimeInstrument", "startRecord " + str, null);
            a aVar = new a();
            aVar.f2360a = System.currentTimeMillis();
            b.put(str, aVar);
        }
    }
}
