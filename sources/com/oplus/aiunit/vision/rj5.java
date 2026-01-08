package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.UserHandle;
import com.oplus.shortcuts.ShortcutLoader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResolveInfoModel.kt */
/* loaded from: classes10.dex */
public final class rj5 {

    /* renamed from: a  reason: collision with root package name */
    public final UserHandle f9503a;
    public final ShortcutLoader.Result b;
    public final Intent c;

    public rj5() {
        this(null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj5)) {
            return false;
        }
        rj5 rj5 = (rj5) obj;
        if (Intrinsics.areEqual(this.f9503a, rj5.f9503a) && Intrinsics.areEqual(this.b, rj5.b) && Intrinsics.areEqual(this.c, rj5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        UserHandle userHandle = this.f9503a;
        if (userHandle == null) {
            i = 0;
        } else {
            i = userHandle.hashCode();
        }
        int i4 = i * 31;
        ShortcutLoader.Result result = this.b;
        if (result == null) {
            i2 = 0;
        } else {
            i2 = result.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Intent intent = this.c;
        if (intent != null) {
            i3 = intent.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "DirectShareInfoData(userHandle=" + this.f9503a + ", result=" + this.b + ", targetIntent=" + this.c + ')';
    }

    public /* synthetic */ rj5(int i) {
        this(null, null, null);
    }

    public rj5(UserHandle userHandle, ShortcutLoader.Result result, Intent intent) {
        this.f9503a = userHandle;
        this.b = result;
        this.c = intent;
    }
}
