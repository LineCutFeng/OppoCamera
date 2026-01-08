package com.oplus.aiunit.vision;

import com.oplus.breakpad.SceneCrashInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultNativeCrashGuardRule.kt */
/* loaded from: classes7.dex */
public final class lb5 {

    /* renamed from: a  reason: collision with root package name */
    public final String f6691a;

    public lb5(String str) {
        this.f6691a = str;
    }

    public final boolean a(List<SceneCrashInfo> list) {
        boolean z;
        boolean z2;
        List<SceneCrashInfo> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str = this.f6691a;
            if (str == null || str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                for (SceneCrashInfo sceneCrashInfo : list) {
                    if (Intrinsics.areEqual(sceneCrashInfo.getCarriedMsg(), str)) {
                        kg8.o("DefaultNativeCrashGuardRule", "checkIfNormal: scene = " + sceneCrashInfo.getScene() + " , carriedMsg = " + str, null);
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
