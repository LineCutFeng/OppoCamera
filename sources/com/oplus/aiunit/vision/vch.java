package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.ofi;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackOnlineVideoChecker.kt */
/* loaded from: classes9.dex */
public final class vch {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11192a;
    public final PhotoViewModel b;
    public uae c;
    public final String d;
    public final vn0<Bundle> e;
    public boolean f;
    public final a g;

    /* compiled from: PlaybackOnlineVideoChecker.kt */
    /* loaded from: classes9.dex */
    public static final class a implements z2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vch f11193a;

        /* compiled from: PlaybackOnlineVideoChecker.kt */
        /* renamed from: com.oplus.aiunit.vision.vch$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0512a extends Lambda implements Function0<String> {
            public static final C0512a INSTANCE = new C0512a();

            public C0512a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finish]: invalidate player";
            }
        }

        /* compiled from: PlaybackOnlineVideoChecker.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finish]: player preparing,pls waiting";
            }
        }

        public a(vch vch) {
            this.f11193a = vch;
        }

        @Override // com.oplus.aiunit.vision.z2a
        public final void a(int i) {
            sum.a("[finish]:alertType->", i, "PlaybackOnlineVideoChecker", null);
            vch vch = this.f11193a;
            boolean z = true;
            vch.f = true;
            if (i == 1 || i == 2 || i == 3) {
                uae uae = vch.c;
                if (uae != null) {
                    uae.a(1);
                }
            } else if (i == 200) {
                PhotoViewModel photoViewModel = vch.b;
                qch value = photoViewModel.U().h.getValue();
                if (value == null || !value.q) {
                    z = false;
                }
                if (!z) {
                    kg8.i("PlaybackOnlineVideoChecker", C0512a.INSTANCE, 2);
                    uae uae2 = vch.c;
                    if (uae2 != null) {
                        uae2.a(2);
                    }
                } else if (photoViewModel.O().o()) {
                    kg8.i("PlaybackOnlineVideoChecker", b.INSTANCE, 2);
                    uae uae3 = vch.c;
                    if (uae3 != null) {
                        uae3.a(3);
                    }
                } else {
                    uae uae4 = vch.c;
                    if (uae4 != null) {
                        uae4.b();
                    }
                }
            }
        }
    }

    /* compiled from: PlaybackOnlineVideoChecker.kt */
    /* loaded from: classes9.dex */
    public static final class b extends j1d {
        public b(Context context, int i, int i2, c cVar) {
            super(context, 0, i, i2, cVar);
        }

        @Override // com.oplus.aiunit.vision.j1d, com.oplus.aiunit.vision.a3a
        public final boolean b(vn0<Bundle> vn0) {
            boolean b = NetworkMonitor.b();
            StringBuilder a2 = ddo.a("[shouldIntercept]isMobileValidated->", b, ", isAllowOnMobile=");
            a2.append(vid.c());
            a2.append(' ');
            k3c.a(a2, aig.j, "PlaybackOnlineVideoChecker", null);
            if (!b || aig.j) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: PlaybackOnlineVideoChecker.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return IndexProtocol.METHOD_CLEAR;
        }
    }

    public vch(Context context, PhotoViewModel photoViewModel) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.f11192a = context;
        this.b = photoViewModel;
        PhotoItemViewData f = e7j.f(photoViewModel.H());
        if (f != null) {
            str = f.c;
        } else {
            str = null;
        }
        this.d = str;
        this.e = new vn0<>(new Bundle());
        this.g = new a(this);
    }

    public final void a() {
        qlc qlc;
        long j;
        ofi.a aVar = new ofi.a();
        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
        wn0 wn0 = new wn0(aVar);
        wn0.a(new bid(this.f11192a, R$string.authorizing_request_network_playback, 0, null, 12));
        Context context = this.f11192a;
        wn0.a(new fkd(context));
        b bVar = new b(context, com.oplus.gallery.basebiz.R$string.common_cancel, com.oplus.gallery.basebiz.R$string.common_confirm, new c());
        int i = com.oplus.gallery.photo_page.R$string.photopage_use_mobile_network_title;
        Object[] objArr = new Object[1];
        fue b2 = fue.b(this.d);
        Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
        MediaObject g = j45.g(b2);
        if (g instanceof qlc) {
            qlc = (qlc) g;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            j = qlc.P;
        } else {
            j = 0;
        }
        objArr[0] = com.oplus.gallery.standard_lib.file.utils.a.A(j, context);
        bVar.g = context.getString(i, objArr);
        wn0.a(bVar);
        wn0.c(this.g);
        wn0.b(this.e);
    }

    public final void b() {
        kg8.i("PlaybackOnlineVideoChecker", d.INSTANCE, 2);
        this.f = true;
        vn0<Bundle> vn0 = this.e;
        y2a y2a = vn0.c;
        if (y2a != null) {
            y2a.dismiss();
        }
        vn0.c = null;
    }

    /* compiled from: PlaybackOnlineVideoChecker.kt */
    /* loaded from: classes9.dex */
    public static final class c implements ei5 {

        /* compiled from: PlaybackOnlineVideoChecker.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onAgree: agree to use mobile";
            }
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void b() {
            kg8.i("PlaybackOnlineVideoChecker", a.INSTANCE, 2);
            aig.j = true;
        }

        @Override // com.oplus.aiunit.vision.ei5
        public final void a() {
        }
    }
}
