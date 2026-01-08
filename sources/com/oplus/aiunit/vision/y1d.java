package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.utils.ConfigChecker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelConfig.kt */
/* loaded from: classes9.dex */
public class y1d {

    /* renamed from: a  reason: collision with root package name */
    public final String f12360a;
    public int b;
    public final boolean c = true;
    public final String d = "";
    public qpi e;
    public final tt7 f;
    public final tt7 g;
    public final tt7 h;
    public String i;

    public y1d(String str) {
        Intrinsics.checkNotNullParameter(str, "modelName");
        this.f12360a = str;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.f = new tt7(context.getFilesDir().getAbsolutePath());
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        this.g = new tt7(context3.getFilesDir().getAbsolutePath(), "ComponentDownloadManager");
        Context context4 = zt4.f13129a;
        if (context4 != null) {
            context2 = context4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        this.h = new tt7(context2.getFilesDir().getAbsolutePath(), "component");
        this.i = "";
    }

    public static boolean b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(str2, "fileName");
        char c = pv7.f8702a;
        return pv7.b(new tt7(str, str2).f());
    }

    public final boolean a(String str) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        tt7 f = f();
        char c = pv7.f8702a;
        return pv7.b(new tt7(f.b, str).f());
    }

    public int c() {
        return 0;
    }

    public String d() {
        return this.i;
    }

    public int e() {
        return this.b;
    }

    public final tt7 f() {
        return new tt7(this.h, this.f12360a);
    }

    public String g() {
        return this.d;
    }

    public final tt7 h() {
        tt7 i = i();
        return new tt7(i.b, vdo.a(new StringBuilder(), this.f12360a, "_temp.zip"));
    }

    public final tt7 i() {
        return new tt7(this.g, this.f12360a);
    }

    public final tt7 j() {
        return new tt7(f().f() + "_sub");
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return this.c;
    }

    public boolean m() {
        return true;
    }

    public boolean n() {
        boolean z;
        tt7 f = f();
        tt7[] u = f.u();
        boolean z2 = true;
        if (u != null) {
            if (u.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        if (z2) {
            return false;
        }
        ConfigChecker configChecker = ConfigChecker.f14091a;
        tt7 h = h();
        configChecker.getClass();
        return ConfigChecker.a(h, f);
    }

    public boolean o() {
        if (!n() || !m()) {
            return false;
        }
        return true;
    }

    public void p(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    public void q(int i) {
        this.b = i;
    }
}
