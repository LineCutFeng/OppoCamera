package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.m50;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public final class bid extends he1 {
    public final Context e;
    public final int f;
    public final int g;
    public final ei5 h;
    public final Resources i;
    public final String j;
    public final String k;
    public final a l;

    /* compiled from: DialogInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class a extends dn9 {
        public final /* synthetic */ bid b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bid bid, Handler handler) {
            super(handler);
            this.b = bid;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            kg8.e("NetworkEnableDialogInterceptor", "onChange: PermissionDialogInterceptor", null);
            bid bid = this.b;
            bid.getClass();
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            vid.i(bid.e, bid.l);
            y2a y2a = bid.c;
            if (y2a != null) {
                y2a.dismiss();
            }
            a3a.a<D> aVar = bid.f10877a;
            if (aVar != 0) {
                aVar.a(bid.b, bid.d);
            }
        }
    }

    public /* synthetic */ bid(Context context, int i, int i2, m50.l lVar, int i3) {
        this(context, i, (i3 & 4) != 0 ? R$string.authorizing_request_network_title : i2, (i3 & 8) != 0 ? null : lVar);
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.f(this.e, this.l);
        super.a(ofi, y2a, z2a, vn0);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        return !vid.d();
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.g;
        Resources resources = this.i;
        String string = resources.getString(i);
        String str = this.j;
        String str2 = this.k;
        yhd yhd = new yhd(this);
        zhd zhd = new zhd(this);
        aid aid = new aid(this);
        ai5 ai5 = new ai5(context, string, resources.getString(this.f), 1, str, str2, null, 0);
        ai5.i = yhd;
        ai5.j = zhd;
        ai5.k = null;
        ai5.l = aid;
        return ai5;
    }

    public bid(Context context, int i, int i2, ei5 ei5) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
        this.f = i;
        this.g = i2;
        this.h = ei5;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.i = resources;
        this.j = resources.getString(R$string.authorizing_option_refuse);
        String string = resources.getString(R$string.authorizing_option_allow);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.k = string;
        this.l = new a(this, new Handler(Looper.getMainLooper()));
    }
}
