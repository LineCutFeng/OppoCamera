package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.gallery.business_lib.model.data.config.IniEditor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorSelectModelConfig.kt */
/* loaded from: classes9.dex */
public abstract class rxj extends y1d {
    public final Context j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rxj(Context context, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "modelName");
        this.j = context;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int c() {
        String r = r();
        Context context = this.j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(r, "versionKey");
        k71.f().getClass();
        return k71.e(context, r);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String d() {
        String f = this.f.f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        return f;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return zn4.c(this.j, "model_version_" + this.f12360a, 0);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean m() {
        return y1d.b(d(), s());
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean n() {
        k71 f = k71.f();
        String s = s();
        String d = d();
        f.getClass();
        if (!TextUtils.isEmpty(s) && !TextUtils.isEmpty(d)) {
            tt7 tt7 = new tt7(d, s);
            IniEditor g = k71.g(this.j.getAssets());
            if (tt7.e()) {
                return k71.i(tt7, g);
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void p(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        zn4.f(this.j, "model_version_" + this.f12360a, i);
    }

    public abstract String r();

    public abstract String s();
}
