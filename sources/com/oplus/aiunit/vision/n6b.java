package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class n6b {

    /* renamed from: a  reason: collision with root package name */
    public final int f7455a = -1;
    public final Intent b;

    public n6b(Intent intent) {
        this.b = intent;
    }

    public final boolean equals(Object obj) {
        n6b n6b;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof n6b) && this.f7455a == (n6b = (n6b) obj).f7455a && Intrinsics.areEqual(this.b, n6b.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f7455a) * 31;
        Intent intent = this.b;
        if (intent == null) {
            i = 0;
        } else {
            i = intent.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "IntentResult(resultCode=" + this.f7455a + ", resultData=" + this.b + ')';
    }
}
