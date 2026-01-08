package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.fd6;
import com.oplus.aiunit.vision.ofi;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.zd6;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiRepairSheet.java */
/* loaded from: classes10.dex */
public final class h90 extends ljk implements fd6.a {
    public g90 B;
    public c t;
    public com.oplus.gallery.photoeditor.editingvvm.repair.c u;
    public Uri v;
    public final vn0<Bundle> r = new vn0<>(new Bundle());
    public final f90 s = new f90(this);
    public int w = 1;
    public boolean x = false;
    public boolean y = false;
    public boolean z = false;
    public int A = 1;

    /* compiled from: AiRepairSheet.java */
    /* loaded from: classes10.dex */
    public class a implements yae<Bitmap> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yae
        public final void onFail(int i, String str) {
            h90.this.b0(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.yae
        public final void onFinish(Bitmap bitmap) {
            h90.a0(h90.this, bitmap);
        }
    }

    /* compiled from: AiRepairSheet.java */
    /* loaded from: classes10.dex */
    public class b implements zd6.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ zd6.b f4970a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(zd6.b bVar) {
            this.f4970a = bVar;
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void a(int i) {
            zd6.b bVar = this.f4970a;
            if (bVar != null) {
                bVar.a(i);
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
            zd6.b bVar = this.f4970a;
            if (bVar != null) {
                bVar.b(uri, fue, fue2, bitmap);
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void c(boolean z) {
            zd6.b bVar = this.f4970a;
            h90 h90 = h90.this;
            if (z && h90.z) {
                h90.j = h90.c.n(bVar);
            } else if (!h90.z && bVar != null) {
                bVar.c(z);
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void onPrepared() {
            zd6.b bVar = this.f4970a;
            if (bVar != null) {
                bVar.onPrepared();
            }
        }
    }

    /* compiled from: AiRepairSheet.java */
    /* loaded from: classes10.dex */
    public static class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<h90> f4971a;

        public c(h90 h90) {
            super(Looper.myLooper());
            this.f4971a = new WeakReference<>(h90);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            if (message.what == 11) {
                kg8.d("AiRepairSheet", "[handleMessage] MSG_CHECK_STATUS");
                h90 h90 = this.f4971a.get();
                if (h90 == null) {
                    kg8.n("AiRepairSheet", "handleMessage sheet is null.");
                    return;
                }
                pe6 pe6 = h90.e.h;
                if (pe6 == null) {
                    kg8.n("AiRepairSheet", "handleMessage controller is null.");
                } else if (NetworkMonitor.d()) {
                    kg8.d("AiRepairSheet", "NetworkChangeHandler isWifiConnected");
                    h90.e0();
                } else if (!NetworkMonitor.b()) {
                    kg8.d("AiRepairSheet", "NetworkChangeHandler DIALOG_NO_NETWORK");
                    pe6.q0(4);
                } else if (!vid.c()) {
                    kg8.d("AiRepairSheet", "NetworkChangeHandler DIALOG_MOBILE");
                    h90.c0();
                } else {
                    kg8.d("AiRepairSheet", "NetworkChangeHandler isMobileConnected");
                    h90.e0();
                }
            }
        }
    }

    /* compiled from: AiRepairSheet.java */
    /* loaded from: classes10.dex */
    public static class d implements re8.a {

        /* renamed from: a  reason: collision with root package name */
        public final h90 f4972a;

        public d(h90 h90) {
            this.f4972a = h90;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            if (this.f4972a != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    public h90() {
        this.h = true;
    }

    public static void a0(h90 h90, Bitmap bitmap) {
        h90.getClass();
        kg8.e("AiRepairSheet", "dealFinish.", null);
        if (h90.y) {
            h90.w = 1;
        } else if (bitmap != null) {
            h90.w = 2;
            kg8.e("AiRepairSheet", "bitmap = " + bitmap.getHeight() + EventType.EventAssociationExtra.JOINT + bitmap.getWidth(), null);
            pe6 pe6 = h90.e.h;
            if (pe6 instanceof fd6) {
                ((fd6) pe6).C0(2);
            }
            yyl yyl = new yyl(bitmap);
            h90.d.d0(yyl);
            h90.c.p(bitmap);
            h90.c.b.f = yyl;
            h90.W();
        } else {
            h90.b0(AnalyticsListener.EVENT_DRM_KEYS_LOADED);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        pe6 pe6 = this.e.h;
        if (pe6 instanceof fd6) {
            ((fd6) pe6).C0(8);
        }
        this.y = true;
        super.D();
        this.c.e();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        boolean z;
        super.F();
        zd6 zd6 = this.e;
        if (zd6 instanceof cd6) {
            pe6 pe6 = zd6.h;
            if (pe6 instanceof fd6) {
                ((fd6) pe6).D = this;
            }
            this.u = new com.oplus.gallery.photoeditor.editingvvm.repair.c(this.b.v0());
            r86 r86 = ((cd6) this.e).b;
            if (!(r86 == null || pe6 == null)) {
                if (pe6.k != null) {
                    js6 js6 = r86.Q;
                    String a2 = js6.a();
                    if (TextUtils.equals(a2, js6.b) || TextUtils.equals(a2, js6.f6020a)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.z = z;
                }
                this.v = r86.t;
                if (this.t == null) {
                    this.t = new c(this);
                }
            }
            c0();
            return;
        }
        zd6.n(null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        com.oplus.gallery.photoeditor.editingvvm.repair.c cVar = this.u;
        if (cVar != null) {
            cVar.e();
        }
        vn6 vn6 = this.c;
        if (vn6 != null) {
            vn6.m(this.B);
        }
        c cVar2 = this.t;
        if (cVar2 != null && cVar2.hasMessages(11)) {
            this.t.removeMessages(11);
            this.t = null;
        }
        this.f.a(new d(this));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        return super.L(new b(bVar));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean N(MotionEvent motionEvent) {
        if (!this.x) {
            return true;
        }
        return super.N(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        super.S();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        if (B()) {
            Bitmap j = this.c.j();
            if (j != null) {
                Y(new yyl(j), new yqi(this, bVar));
                return 0;
            }
            q(bVar, false);
            return 4;
        }
        Y(this.c.b.f, new yqi(this, bVar));
        return 0;
    }

    public final void b0(int i) {
        boolean z;
        pe6 pe6;
        sum.a("dealFail. code = ", i, "AiRepairSheet", null);
        this.w = 8;
        if (i != 399) {
            if (i == 443) {
                pe6 pe62 = this.e.h;
                if (pe62 != null) {
                    pe62.q0(8);
                    return;
                }
                return;
            } else if (i == 449) {
                pe6 pe63 = this.e.h;
                if (pe63 != null) {
                    pe63.q0(16);
                    return;
                }
                return;
            } else if (!(i == 1025 || i == 1032)) {
                if (i == 1033) {
                    e0();
                    return;
                } else if (i == 1035) {
                    this.b.v0();
                    if (NetworkMonitor.d) {
                        boolean z2 = true;
                        if (NetworkMonitor.b()) {
                            z = true;
                        } else if (NetworkMonitor.d()) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (!(z && this.A == 4)) {
                            z2 = false;
                        }
                        if (!z2) {
                            pe6 pe64 = this.e.h;
                            if (pe64 != null) {
                                pe64.q0(2);
                                return;
                            }
                            return;
                        }
                    }
                    kg8.e("AiRepairSheet", "checkNetworkStatus. MSG_CHECK_STATUS", null);
                    this.t.removeMessages(11);
                    this.t.sendEmptyMessageDelayed(11, 1200);
                    return;
                } else if (i != 1036 && (pe6 = this.e.h) != null) {
                    pe6.q0(2);
                    return;
                } else {
                    return;
                }
            }
        }
        kg8.e("AiRepairSheet", "updateProtocol.", null);
        com.oplus.gallery.photoeditor.editingvvm.repair.c cVar = this.u;
        if (cVar == null) {
            kg8.o("AiRepairSheet", "updateProtocol. mAiEditor is null.", null);
        } else {
            cVar.b.e(new v80(new zae(new j90(this))));
        }
    }

    public final void c0() {
        Context t = t();
        if (t == null) {
            kg8.e("AiRepairSheet", "grantAuthorizationAndStartRepair, context is null, finish", null);
            this.e.n(null);
            return;
        }
        ofi.a aVar = new ofi.a();
        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
        wn0 wn0 = new wn0(aVar);
        wn0.a(new wwh(t, "authorize_ai_repair", R$string.authorizing_ai_repair_statement, null));
        wn0.a(new bid(t, R$string.authorizing_request_network_ai_repair, R$string.authorizing_request_network_title, null));
        wn0.a(new j1d(t, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_mobile_network_title_new, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_cancel, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, null));
        wn0.c(this.s);
        wn0.b(this.r);
    }

    public final void d0() {
        int i;
        kg8.e("AiRepairSheet", "requestNetwork", null);
        this.b.v0();
        if (NetworkMonitor.b()) {
            i = 4;
        } else if (NetworkMonitor.d()) {
            i = 2;
        } else {
            i = 1;
        }
        this.A = i;
        if (this.u == null) {
            this.u = new com.oplus.gallery.photoeditor.editingvvm.repair.c(this.b.v0());
        }
        this.w = 4;
        this.u.d(w(true), new a());
    }

    public final void e0() {
        boolean z;
        kg8.e("AiRepairSheet", "reset.", null);
        if (this.w == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            pe6 pe6 = this.e.h;
            if (pe6 instanceof fd6) {
                ((fd6) pe6).C0(1);
            }
            f0();
        }
    }

    public final void f0() {
        this.w = 1;
        this.b.v0();
        pe6 pe6 = this.e.h;
        if (pe6 instanceof fd6) {
            fd6 fd6 = (fd6) pe6;
            fd6.F0();
            fd6.C0(1);
        }
        if (NetworkMonitor.d) {
            if (NetworkMonitor.b()) {
                kg8.e("AiRepairSheet", "requestCache", null);
                if (this.u == null) {
                    this.u = new com.oplus.gallery.photoeditor.editingvvm.repair.c(this.b.v0());
                }
                Uri uri = this.v;
                if (uri == null) {
                    d0();
                    return;
                }
                String path = uri.getPath();
                this.w = 4;
                this.u.c(path, new i90(this));
                return;
            }
            d0();
        } else if (pe6 != null) {
            pe6.q0(4);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return !this.x;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        super.q(bVar, z);
        this.c.e();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        yyl yyl;
        if (this.h) {
            yyl = this.c.f(cVar, this.l);
        } else {
            yyl = this.c.d();
        }
        if (yyl != null) {
            this.g = yyl;
            this.d.d0(yyl);
            return;
        }
        kg8.e("AiRepairSheet", "generateTexture, postEffectTexture is null!", null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap v() {
        Bitmap j = this.c.j();
        if (this.h && j != null) {
            int i = this.l;
            if (i <= 0) {
                i = wp4.c.f11804a;
            }
            j = w52.w(j, i, true);
        }
        if (j != null) {
            this.e.J(true);
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "AiRepairSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        if (B()) {
            String e = this.c.g.b.b.e();
            if (!TextUtils.isEmpty(e)) {
                tt7 tt7 = new tt7(e);
                if (tt7.e() && tt7.q()) {
                    return true;
                }
            }
            return false;
        }
        vn6.g gVar = this.c.b;
        yyl yyl = gVar.e;
        yyl yyl2 = gVar.f;
        if (yyl == null || yyl2 == null || yyl.e() == yyl2.c()) {
            return false;
        }
        return true;
    }
}
