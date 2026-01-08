package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: CustomTarget.java */
/* loaded from: classes5.dex */
public abstract class n15<T> implements osl<T> {

    /* renamed from: a  reason: collision with root package name */
    public final int f7405a;
    public final int b;
    @Nullable
    public mui c;

    public n15() {
        if (l9n.h(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.f7405a = Integer.MIN_VALUE;
            this.b = Integer.MIN_VALUE;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
    }

    @Override // com.oplus.aiunit.vision.osl
    @Nullable
    public final mui a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void b(@Nullable mui mui) {
        this.c = mui;
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void j(@NonNull ctk ctk) {
        ctk.b(this.f7405a, this.b);
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStart() {
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStop() {
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void f(@NonNull ctk ctk) {
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void h(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void i(@Nullable Drawable drawable) {
    }
}
