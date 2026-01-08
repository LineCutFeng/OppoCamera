package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public class j1d extends he1 {
    public final Context e;
    public final ei5 f;
    public String g;
    public final String h;
    public final String i;
    public final a j;

    /* compiled from: DialogInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class a extends dn9 {
        public final /* synthetic */ j1d b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j1d j1d, Handler handler) {
            super(handler);
            this.b = j1d;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            kg8.e("MobileWarnDialogInterceptor", "onChange: MobileDialogInterceptor", null);
            j1d j1d = this.b;
            j1d.getClass();
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            vid.i(j1d.e, j1d.j);
            y2a y2a = j1d.c;
            if (y2a != null) {
                y2a.dismiss();
            }
            a3a.a<D> aVar = j1d.f10877a;
            if (aVar != 0) {
                aVar.a(j1d.b, j1d.d);
            }
        }
    }

    public /* synthetic */ j1d(Context context, int i, int i2, int i3) {
        this(context, i, i2, i3, null);
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = this.j;
        Intrinsics.checkNotNullParameter(aVar, "observer");
        tcd.c(context, "preference_allow_use_download_edit_zip_on_mobile", aVar);
        super.a(ofi, y2a, z2a, vn0);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public boolean b(vn0<Bundle> vn0) {
        boolean b = NetworkMonitor.b();
        boolean c = vid.c();
        kg8.e("MobileWarnDialogInterceptor", x8b.a("[shouldIntercept]MobileDialogInterceptor,isMobileValidated->", b, ", isAllowDownloadOnMobile = ", c), null);
        if (!b || c) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.g;
        String str2 = this.h;
        String str3 = this.i;
        k1d k1d = new k1d(this);
        l1d l1d = new l1d(this);
        m1d m1d = new m1d(this);
        ai5 ai5 = new ai5(context, str, null, 3, str2, str3, null, 0);
        ai5.i = k1d;
        ai5.j = l1d;
        ai5.k = null;
        ai5.l = m1d;
        return ai5;
    }

    public j1d(Context context, int i, int i2, int i3, ei5 ei5) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
        this.f = ei5;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.g = i != 0 ? resources.getString(i) : null;
        this.h = resources.getString(i2);
        String string = resources.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.i = string;
        this.j = new a(this, new Handler(Looper.getMainLooper()));
    }
}
