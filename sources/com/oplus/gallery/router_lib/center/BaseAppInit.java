package com.oplus.gallery.router_lib.center;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAppInit.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "librouter_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class BaseAppInit {

    /* renamed from: a  reason: collision with root package name */
    public final Application f15340a;

    public BaseAppInit(Application application) {
        Intrinsics.checkNotNullParameter(application, "app");
        this.f15340a = application;
    }

    public void e(Context context) {
        Intrinsics.checkNotNullParameter(context, TtmlNode.RUBY_BASE);
    }

    public void f(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
    }

    public void g() {
    }

    public void h() {
    }
}
