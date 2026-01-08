package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jd8;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleNetSwitchOwner.kt */
/* loaded from: classes8.dex */
public final class dsk implements cea {

    /* renamed from: a  reason: collision with root package name */
    public final String f3401a;
    public final String b;
    public Boolean c;
    public jd8.a d;

    public dsk(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "preferenceKey");
        this.f3401a = str;
        this.b = str2;
    }

    @Override // com.oplus.aiunit.vision.cea
    public final void a(String str, jd8.a aVar, boolean z) {
        boolean z2;
        if (this.c != null) {
            z2 = true;
        } else {
            z2 = false;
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
            jd8.b.b(str, new dok(this));
            return;
        }
        kg8.e(this.f3401a, "[requestSwitchStatus]:isSwitchEnable->" + this.c, null);
        if (aVar != null) {
            aVar.b(null, true);
        }
    }

    @Override // com.oplus.aiunit.vision.cea
    public final boolean b(String str) {
        boolean z;
        if (this.c != null) {
            z = true;
        } else {
            z = false;
        }
        String str2 = this.f3401a;
        if (z) {
            kg8.e(str2, "[isSwitchEnable]:Requested isSwitchEnable->" + this.c, null);
            Boolean bool = this.c;
            Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
            return bool.booleanValue();
        }
        ArrayList arrayList = hd8.f5027a;
        String str3 = this.b;
        boolean b = hd8.b(str3, false);
        kg8.e(str2, "[isSwitchEnable]:isSwitchEnable->" + b + ",preferenceKey->" + str3, null);
        return b;
    }
}
