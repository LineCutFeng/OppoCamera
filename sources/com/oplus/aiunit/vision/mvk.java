package com.oplus.aiunit.vision;

import android.app.Activity;

/* compiled from: SlimmingRemindUtils.java */
/* loaded from: classes9.dex */
public final class mvk {
    public static void a(Activity activity, int i, boolean z) {
        if (z) {
            StringBuilder sb = new StringBuilder("remendClick, update remend type to ");
            int i2 = i + 1;
            sb.append(i2);
            kg8.F("SlimmingRemindUtils", sb.toString());
            r8j.j(activity, "pref_component", "pref_key_slimm_remind_type", i2);
            r8j.k(activity, "pref_component", "pref_key_slimm_remind_last_time", 0);
        }
    }
}
