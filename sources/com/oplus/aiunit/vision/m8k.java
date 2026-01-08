package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharePreferenceImpl.kt */
/* loaded from: classes11.dex */
public final class m8k implements ama {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f7083a;
    public final SharedPreferences.Editor b;

    public m8k(Context context, String str) {
        SharedPreferences sharedPreferences;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "fileName");
        try {
            sharedPreferences = context.getSharedPreferences(str, 0);
            Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        } catch (Exception e) {
            i0c.d(tmm.f10424a, "SharePreferenceImpl", e.toString(), null, 12);
            sharedPreferences = new z67();
        }
        this.f7083a = sharedPreferences;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        Intrinsics.checkExpressionValueIsNotNull(edit, "sharedPreference.edit()");
        this.b = edit;
    }

    @Override // com.oplus.aiunit.vision.ama
    public final void a(boolean z) {
        Intrinsics.checkParameterIsNotNull("is_first_request_event_rule", "key");
        this.b.putBoolean("is_first_request_event_rule", z).apply();
    }

    @Override // com.oplus.aiunit.vision.ama
    public final void b(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        this.b.putString(str, str2).apply();
    }

    @Override // com.oplus.aiunit.vision.ama
    public final boolean c() {
        Intrinsics.checkParameterIsNotNull("is_first_request_event_rule", "key");
        return this.f7083a.getBoolean("is_first_request_event_rule", true);
    }

    @Override // com.oplus.aiunit.vision.ama
    public final void d(long j, String str) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        this.b.putLong(str, j).apply();
    }

    @Override // com.oplus.aiunit.vision.ama
    public final int getInt(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        return this.f7083a.getInt(str, i);
    }

    @Override // com.oplus.aiunit.vision.ama
    public final long getLong(String str) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        return this.f7083a.getLong(str, 0);
    }

    @Override // com.oplus.aiunit.vision.ama
    public final String getString(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        return this.f7083a.getString(str, str2);
    }
}
