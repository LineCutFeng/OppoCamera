package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiProcessSharedPreferences.kt */
/* loaded from: classes11.dex */
public final class scd extends Lambda implements Function0<WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object>> {
    public static final scd INSTANCE = new scd();

    public scd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object> invoke() {
        return new WeakHashMap<>();
    }
}
