package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessSharePreferenceImpl.kt */
/* loaded from: classes11.dex */
public final class f5i implements ama {

    /* renamed from: a  reason: collision with root package name */
    public final MultiProcessSharedPreferences f3998a;
    public final MultiProcessSharedPreferences.b b;

    public f5i(Context context, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "fileName");
        MultiProcessSharedPreferences.j.getClass();
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "name");
        MultiProcessSharedPreferences multiProcessSharedPreferences = new MultiProcessSharedPreferences(context, str);
        this.f3998a = multiProcessSharedPreferences;
        this.b = new MultiProcessSharedPreferences.b();
    }

    @Override // com.oplus.aiunit.vision.ama
    public final void a(boolean z) {
        Intrinsics.checkParameterIsNotNull("is_first_request_event_rule", "key");
        MultiProcessSharedPreferences.b bVar = this.b;
        bVar.putBoolean("is_first_request_event_rule", z);
        bVar.apply();
    }

    @Override // com.oplus.aiunit.vision.ama
    public final void b(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        MultiProcessSharedPreferences.b bVar = this.b;
        bVar.putString(str, str2);
        bVar.apply();
    }

    @Override // com.oplus.aiunit.vision.ama
    public final boolean c() {
        Intrinsics.checkParameterIsNotNull("is_first_request_event_rule", "key");
        return this.f3998a.getBoolean("is_first_request_event_rule", true);
    }

    @Override // com.oplus.aiunit.vision.ama
    public final void d(long j, String str) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        MultiProcessSharedPreferences.b bVar = this.b;
        bVar.putLong(str, j);
        bVar.apply();
    }

    @Override // com.oplus.aiunit.vision.ama
    public final int getInt(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        return this.f3998a.getInt(str, i);
    }

    @Override // com.oplus.aiunit.vision.ama
    public final long getLong(String str) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        return this.f3998a.getLong(str, 0);
    }

    @Override // com.oplus.aiunit.vision.ama
    public final String getString(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "key");
        return this.f3998a.getString(str, str2);
    }
}
