package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.cjg;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LensChannelImpl.kt */
/* loaded from: classes9.dex */
public final class hmb {

    /* renamed from: a  reason: collision with root package name */
    public final rca f5138a;
    public boolean b;
    public Activity c;
    public volatile boolean d;
    public volatile boolean e;

    public hmb(Context context, cjg.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "adapter");
        this.f5138a = aVar;
        boolean c = aVar.c();
        boolean a2 = a();
        this.e = c;
        if (a() != a2) {
            aVar.b(a());
        }
    }

    public final boolean a() {
        if (!this.d || !this.e) {
            return false;
        }
        return true;
    }

    public final boolean b(BaseActivity baseActivity) {
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        if (!a()) {
            return false;
        }
        rca rca = this.f5138a;
        Uri a2 = rca.a();
        if (a2 != null) {
            str = a2.getPath();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            kg8.s("LensWrapper", 3, null, fmb.INSTANCE, 4);
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            baseActivity.grantUriPermission("com.google.android.googlequicksearchbox", rca.a(), 1);
            this.b = true;
            this.c = baseActivity;
            Intent data = new Intent("android.intent.action.VIEW").setPackage("com.google.android.googlequicksearchbox").setData(Uri.parse("google://lens").buildUpon().appendQueryParameter("image_uri", String.valueOf(rca.a())).build());
            Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
            baseActivity.startActivityForResult(data, 20241220);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 == null) {
            return true;
        }
        kg8.s("LensWrapper", 3, null, new gmb(r9), 4);
        return false;
    }
}
