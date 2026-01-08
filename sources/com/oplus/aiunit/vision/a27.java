package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.ofi;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminatePermissionObserver.kt */
@SourceDebugExtension({"SMAP\nEliminatePermissionObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminatePermissionObserver.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminatePermissionObserver\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,151:1\n29#2:152\n29#2:154\n81#3:153\n81#3:155\n*S KotlinDebug\n*F\n+ 1 EliminatePermissionObserver.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminatePermissionObserver\n*L\n77#1:152\n92#1:154\n77#1:153\n92#1:155\n*E\n"})
/* loaded from: classes10.dex */
public final class a27 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1761a;
    public final View b;
    public boolean c;
    public Function0<Unit> e;
    public final vn0<Bundle> d = new vn0<>(new Bundle());
    public final b27 f = new b27(this, new Handler(Looper.getMainLooper()));
    public final c27 g = new c27(this, new Handler(Looper.getMainLooper()));
    public final z17 h = new z17(this);

    /* compiled from: EliminatePermissionObserver.kt */
    /* loaded from: classes10.dex */
    public static final class a implements z2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a27 f1762a;

        public a(a27 a27) {
            this.f1762a = a27;
        }

        @Override // com.oplus.aiunit.vision.z2a
        public final void a(int i) {
            a27 a27 = this.f1762a;
            if (i != 200) {
                vn0<Bundle> vn0 = a27.d;
                y2a y2a = vn0.c;
                if (y2a != null) {
                    y2a.dismiss();
                }
                vn0.c = null;
                Function0<Unit> function0 = a27.e;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            a27.d.c = null;
            if (a27.c) {
                a27.a();
            }
        }
    }

    public a27(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1761a = context;
        this.b = viewGroup;
    }

    public final void a() {
        vn0<Bundle> vn0 = this.d;
        if (vn0.c != null) {
            this.c = true;
            kg8.e("EliminatePermissionObserver", "[checkPermissionIfNeed] should recheck permission when dialog is showing", null);
            return;
        }
        this.c = false;
        ofi.a aVar = new ofi.a();
        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
        wn0 wn0 = new wn0(aVar);
        int i = R$string.authorizing_request_server_update_and_download_statement;
        Context context = this.f1761a;
        wn0.a(new wwh(context, i));
        wn0.a(new bid(this.f1761a, com.oplus.gallery.photoeditor.R$string.picture3d_authorizing_request_network_eliminate_pen, 0, null, 12));
        wn0.a(new qa(context));
        wn0.c(new a(this));
        wn0.b(vn0);
    }
}
