package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxProgressDialog.kt */
/* loaded from: classes8.dex */
public final class v9j {

    /* renamed from: a  reason: collision with root package name */
    public h6i f11155a;
    public z8j b;
    public a d;
    public boolean f;
    public final b c = new b();
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public final tji g = new tji(this, 3);

    /* compiled from: SafeBoxProgressDialog.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void onDismiss();
    }

    /* compiled from: SafeBoxProgressDialog.kt */
    /* loaded from: classes8.dex */
    public final class b implements DialogInterface.OnDismissListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            v9j v9j = v9j.this;
            v9j.f = false;
            a aVar = v9j.d;
            if (aVar != null) {
                aVar.onDismiss();
            }
            v9j.f11155a = null;
            v9j.b = null;
            v9j.d = null;
        }
    }

    /* compiled from: SafeBoxProgressDialog.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = q9j.f8880a;
            return Boolean.valueOf(bq4.e("feature_is_support_super_encryption", false, 6));
        }
    }

    public static final void a(v9j v9j) {
        if (!v9j.f) {
            t3c.a().removeCallbacks(v9j.g);
            if (v9j.c()) {
                z8j z8j = v9j.b;
                if (z8j != null) {
                    z8j.k();
                }
            } else {
                h6i h6i = v9j.f11155a;
                if (h6i != null) {
                    h6i.k();
                }
            }
            v9j.f = true;
        }
    }

    public final void b() {
        t3c.a().removeCallbacks(this.g);
        if (c()) {
            z8j z8j = this.b;
            if (z8j != null) {
                z8j.b();
            }
        } else {
            h6i h6i = this.f11155a;
            if (h6i != null) {
                h6i.b();
            }
        }
        this.f11155a = null;
        this.b = null;
        this.d = null;
    }

    public final boolean c() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }
}
