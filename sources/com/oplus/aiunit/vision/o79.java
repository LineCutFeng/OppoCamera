package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GoToSettingActionBuilder.kt */
@SourceDebugExtension({"SMAP\nGoToSettingActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoToSettingActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/GoToSettingActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n1#2:33\n*E\n"})
/* loaded from: classes8.dex */
public final class o79 extends os {
    public WeakReference<Activity> d;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("key_open_setting_from", null);
        hashMap.put("activity", this.d);
        return hashMap;
    }

    public final void e(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        this.d = new WeakReference<>(fragmentActivity);
    }
}
