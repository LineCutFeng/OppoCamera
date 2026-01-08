package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.ofi;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewOliveSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewSheet.java */
/* loaded from: classes10.dex */
public final class avh extends ljk {
    public so6 t;
    public cvh u;
    public boolean r = false;
    public final Handler s = new Handler(Looper.getMainLooper());
    public final a v = new a();

    /* compiled from: PreviewSheet.java */
    /* loaded from: classes10.dex */
    public class a extends vn6.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
        public final void a(yyl yyl) {
            for (BasePreviewSheetSection basePreviewSheetSection : avh.this.u.e) {
                basePreviewSheetSection.d();
            }
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
        public final void d(yyl yyl) {
            for (BasePreviewSheetSection basePreviewSheetSection : avh.this.u.e) {
                basePreviewSheetSection.h();
            }
        }
    }

    /* compiled from: PreviewSheet.java */
    /* loaded from: classes10.dex */
    public class b implements pe6.d {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.pe6.d
        public final void a() {
            avh avh = avh.this;
            g4j q = avh.c.q();
            for (BasePreviewSheetSection basePreviewSheetSection : avh.u.e) {
                basePreviewSheetSection.i(q);
            }
            avh.X();
        }

        @Override // com.oplus.aiunit.vision.pe6.d
        public final void b() {
            avh avh = avh.this;
            g4j l = avh.c.l();
            for (BasePreviewSheetSection basePreviewSheetSection : avh.u.e) {
                basePreviewSheetSection.e(l);
            }
            avh.X();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        super.D();
        this.c.c();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void E(boolean z) {
        if (z()) {
            this.d.g0(z);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        boolean z;
        super.F();
        cvh cvh = new cvh(this.c, this.d, this.b.r0(), this.m);
        this.u = cvh;
        zo7 zo7 = new zo7(this, 1);
        PreviewWatermarkSection previewWatermarkSection = cvh.f3007a;
        previewWatermarkSection.f = zo7;
        previewWatermarkSection.g = new Function2() { // from class: com.oplus.aiunit.vision.wuh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                so6 so6 = avh.this.t;
                if (so6 == null) {
                    return null;
                }
                so6.C0(bool, bool2);
                return null;
            }
        };
        cvh.c.i = new Function1() { // from class: com.oplus.aiunit.vision.xuh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                avh.this.e.E(((Boolean) obj).booleanValue());
                return null;
            }
        };
        PreviewOliveSection previewOliveSection = cvh.d;
        if (previewOliveSection != null) {
            previewOliveSection.d = new Function1() { // from class: com.oplus.aiunit.vision.yuh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Boolean bool = (Boolean) obj;
                    zd6 zd6 = avh.this.e;
                    if (zd6 instanceof no6) {
                        boolean booleanValue = bool.booleanValue();
                        so6 so6 = ((no6) zd6).u;
                        ArrayList<sl6> arrayList = so6.F;
                        if (arrayList == null) {
                            kg8.e("EditorPreviewUIController", "[refreshOliveState] menuData is null", null);
                        } else {
                            List list = (List) arrayList.stream().filter(new po6()).collect(Collectors.toList());
                            if (!list.isEmpty()) {
                                int indexOf = so6.F.indexOf(list.get(0));
                                so6.F.get(indexOf).setDisableStyle(booleanValue);
                                so6.G.Q(indexOf);
                            }
                        }
                    }
                    return null;
                }
            };
        }
        for (BasePreviewSheetSection basePreviewSheetSection : cvh.e) {
            basePreviewSheetSection.b();
        }
        this.c.a(this.v);
        zd6 zd6 = this.e;
        if (zd6 instanceof no6) {
            pe6 pe6 = zd6.h;
            if (pe6 instanceof so6) {
                so6 so6 = (so6) pe6;
                this.t = so6;
                so6.y = new b();
            }
        }
        Bundle bundle = zd6.b.D;
        boolean z2 = false;
        if (bundle != null) {
            boolean z3 = bundle.getBoolean("has_hassel_watermark", false);
            z = bundle.getBoolean("hassel_watermark_editable", false);
            z2 = z3;
        } else {
            z = false;
        }
        this.s.post(new Runnable(z2, z) { // from class: com.oplus.aiunit.vision.zuh
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                avh.this.t.C0(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        for (BasePreviewSheetSection basePreviewSheetSection : this.u.e) {
            basePreviewSheetSection.c();
        }
        this.c.m(this.v);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void I() {
        super.I();
        for (BasePreviewSheetSection basePreviewSheetSection : this.u.e) {
            basePreviewSheetSection.getClass();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void K() {
        super.K();
        if (this.c != null) {
            for (BasePreviewSheetSection basePreviewSheetSection : this.u.e) {
                basePreviewSheetSection.f();
            }
            rtl rtl = this.f;
            if (rtl != null) {
                rtl.c.f7693a.a(new lnk(new tx8(this, 3)), null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        kg8.d("PreviewSheet", "onSave, mIsSaving = " + this.r + ", this = " + this);
        bVar.onPrepared();
        if (this.r) {
            return 1;
        }
        for (BasePreviewSheetSection basePreviewSheetSection : this.u.e) {
            basePreviewSheetSection.g();
        }
        this.r = this.c.n(bVar);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void X() {
        boolean z;
        boolean b2 = this.c.b();
        tu2 tu2 = this.c.g;
        if (!tu2.b.d()) {
            z = false;
            break;
        }
        for (Map.Entry entry : tu2.c.entrySet()) {
            if (!((eia) entry.getValue()).d()) {
                z = false;
                break;
            }
        }
        z = true;
        this.e.H(b2, z);
        if (this.t != null) {
            for (BasePreviewSheetSection basePreviewSheetSection : this.u.e) {
                basePreviewSheetSection.j();
            }
        }
        W();
    }

    public final xsg a0(int i) {
        PreviewPreCheckSection previewPreCheckSection = this.u.c;
        if (i == 1) {
            return previewPreCheckSection.c;
        }
        if (i == 2) {
            return previewPreCheckSection.e;
        }
        if (i == 3) {
            return previewPreCheckSection.d;
        }
        if (i == 4) {
            return previewPreCheckSection.h;
        }
        previewPreCheckSection.getClass();
        return null;
    }

    public final int b0(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        PreviewPreCheckSection previewPreCheckSection = this.u.c;
        boolean z5 = true;
        if (i == 1) {
            d90 d90 = previewPreCheckSection.c;
            wua wua = d90.f12252a;
            String str = wua.f;
            if (t0d.k(str) || t0d.l(str)) {
                z = true;
            } else {
                z = false;
            }
            Context context = d90.d;
            if (z) {
                z2 = true;
            } else {
                kim.h(context.getString(R$string.picture3d_photo_editor_repair_toast_unsupport_format));
                z2 = false;
            }
            if (z2) {
                long j = wua.e;
                if (j <= 20971520) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (j >= 102400) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        kim.h(context.getString(R$string.picture3d_photo_editor_repair_toast_unsupport_min_size, 100));
                    }
                    if (z5 && d90.a()) {
                        ofi.a aVar = new ofi.a();
                        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
                        wn0 wn0 = new wn0(aVar);
                        wn0.a(new wwh(context, "authorize_request_server_update_and_download", com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_server_update_and_download_statement, null));
                        wn0.a(new bid(context, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_repair, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title, null));
                        wn0.a(new j1d(d90.d, R$string.picture3d_photo_editor_repair_dialog_mobile_network_title_new, R$string.picture3d_photo_editor_repair_dialog_cancel, R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, null));
                        wn0.a(new fkd(context));
                        wn0.c(d90.f);
                        wn0.b(d90.e);
                    }
                } else {
                    kim.h(context.getString(R$string.picture3d_photo_editor_repair_toast_unsupport_max_size, 20));
                }
                z5 = false;
                if (z5) {
                    ofi.a aVar = new ofi.a();
                    Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
                    wn0 wn0 = new wn0(aVar);
                    wn0.a(new wwh(context, "authorize_request_server_update_and_download", com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_server_update_and_download_statement, null));
                    wn0.a(new bid(context, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_repair, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title, null));
                    wn0.a(new j1d(d90.d, R$string.picture3d_photo_editor_repair_dialog_mobile_network_title_new, R$string.picture3d_photo_editor_repair_dialog_cancel, R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, null));
                    wn0.a(new fkd(context));
                    wn0.c(d90.f);
                    wn0.b(d90.e);
                }
            }
        } else if (i == 2) {
            return previewPreCheckSection.e.e();
        } else {
            previewPreCheckSection.getClass();
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap w(boolean z) {
        return u(this.c.b.e);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "PreviewSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return this.c.b();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void R() {
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
