package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jd8;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultipleNetSwitchesOwner.kt */
/* loaded from: classes8.dex */
public final class ydd implements cea {

    /* renamed from: a  reason: collision with root package name */
    public final String f12513a;
    public final String[] b;
    public LinkedHashMap c;
    public jd8.a d;

    public ydd(String str, String... strArr) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(strArr, "preferenceKeys");
        this.f12513a = str;
        this.b = strArr;
    }

    @Override // com.oplus.aiunit.vision.cea
    public final void a(String str, jd8.a aVar, boolean z) {
        boolean z2;
        synchronized (this) {
            if (this.c != null) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!z2 || z) {
            this.d = aVar;
            if (jd8.b == null) {
                synchronized (jd8.class) {
                    if (jd8.b == null) {
                        jd8.b = new jd8();
                    }
                }
            }
            jd8.b.b(str, new cok(this));
            return;
        }
        kg8.e(this.f12513a, "[requestSwitchStatus]:switchMap->" + this.c, null);
        if (aVar != null) {
            aVar.b(null, true);
        }
    }

    @Override // com.oplus.aiunit.vision.cea
    public final boolean b(String str) {
        boolean z;
        LinkedHashMap linkedHashMap;
        Boolean bool;
        boolean z2 = false;
        boolean z3 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = this.f12513a;
        if (z) {
            StringBuilder sb = new StringBuilder("[isSwitchEnable]:spKey is empty or switchMap empty ->");
            if (this.c != null) {
                z3 = false;
            }
            k3c.a(sb, z3, str2, null);
            return false;
        }
        synchronized (this) {
            linkedHashMap = this.c;
            if (linkedHashMap == null) {
                z3 = false;
            }
        }
        if (z3) {
            if (!(linkedHashMap == null || (bool = (Boolean) linkedHashMap.get(str)) == null)) {
                z2 = bool.booleanValue();
            }
            kg8.e(str2, "[isSwitchEnable]:switchIsRequested:isSwitchEnable->" + z2 + ",preferenceKey->" + str, null);
            return z2;
        }
        boolean b = hd8.b(str, false);
        kg8.e(str2, "[isSwitchEnable]:isSwitchEnable->" + b + ",preferenceKey->" + str, null);
        return b;
    }
}
