package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.perf.Stat;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Stat.kt */
/* loaded from: classes4.dex */
public final class i7l {

    /* renamed from: a  reason: collision with root package name */
    public static final Stat f5379a = new Stat();

    /* compiled from: Stat.kt */
    /* loaded from: classes4.dex */
    public static final class a {
        public static gw7 a(String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            Stat stat = i7l.f5379a;
            gw7 gw7 = stat.f16219a.get(str);
            HashMap<String, gw7> hashMap = stat.f16219a;
            if (gw7 != null) {
                gw7 gw72 = hashMap.get(str);
                Intrinsics.checkNotNull(gw72);
                return gw72;
            }
            gw7 gw73 = new gw7();
            hashMap.put(str, gw73);
            return gw73;
        }
    }
}
