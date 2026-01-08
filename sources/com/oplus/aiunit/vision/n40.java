package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.jci;
import com.oplus.aiunit.vision.re8;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoBeautyBaseSheet.kt */
/* loaded from: classes10.dex */
public abstract class n40 extends m40 {
    public tz1 r;

    /* compiled from: AiIDPhotoBeautyBaseSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements re8.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final n40 f7427a;

        public a(n40 n40) {
            Intrinsics.checkNotNullParameter(n40, "sheet");
            this.f7427a = n40;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "jc");
            return true;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            p9b p9b;
            jci.a aVar;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            if (cVar.b) {
                return null;
            }
            tz1 tz1 = this.f7427a.r;
            if (tz1 != null) {
                tz1.d();
            }
            p40 b0 = this.f7427a.b0();
            if (!(b0 == null || (p9b = b0.e) == null || (aVar = p9b.c) == null)) {
                aVar.cancel();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    /* compiled from: AiIDPhotoBeautyBaseSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initialize. imageUri is null";
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        Uri uri;
        String str;
        n4a n4a;
        boolean z;
        r86 r86;
        super.A(q8h, photoEditorView, zd6, vn6);
        Context context = null;
        if (zd6 == null || (r86 = zd6.b) == null) {
            uri = null;
        } else {
            uri = r86.t;
        }
        if (uri == null) {
            kg8.s("AiIDPhotoBeautyBaseSheet", 3, null, b.INSTANCE, 4);
            return;
        }
        r86 r862 = zd6.b;
        if (r862 != null) {
            str = r862.w;
        } else {
            str = null;
        }
        zd6 zd62 = this.e;
        Intrinsics.checkNotNull(zd62, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
        rtl rtl = this.f;
        Intrinsics.checkNotNullExpressionValue(rtl, "mLoader");
        ((rc6) zd62).w = new p40(rtl, uri, str);
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.b() == BeautyFeatureType.IPU) {
            p40 b0 = b0();
            if (b0 != null) {
                Context t = t();
                Intrinsics.checkNotNullExpressionValue(t, "getContext(...)");
                Intrinsics.checkNotNullParameter(t, "context");
                if (b0.f == null) {
                    b0.f = new s9b(b0.f8332a, b0.b, b0.c, new r40(b0, t));
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            }
            return;
        }
        if (bq4.f("beauty_component_version", -1) != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNullParameter("BeautySource", "modelName");
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            new tt7(context2.getFilesDir().getAbsolutePath());
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            new tt7(context3.getFilesDir().getAbsolutePath(), "ComponentDownloadManager");
            Context context4 = zt4.f13129a;
            if (context4 != null) {
                context = context4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            String f = new tt7(new tt7(context.getFilesDir().getAbsolutePath(), "component").b, "BeautySource").f();
            String[] strArr = uz1.k;
            for (int i = 0; i < 2; i++) {
                String str2 = strArr[i];
                StringBuilder a2 = wdo.a(f);
                a2.append(tt7.c);
                a2.append(str2);
                System.load(a2.toString());
            }
            e0();
        }
    }

    @Override // com.oplus.aiunit.vision.m40, com.oplus.aiunit.vision.ljk
    public void G() {
        super.G();
        this.f.a(new a(this));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void H(re8.c cVar) {
        a02 a02;
        tz1 tz1;
        sz1 b2;
        p40 b0 = b0();
        if (b0 != null) {
            lzl a2 = b0.a();
            if (a2 instanceof a02) {
                a02 = (a02) a2;
            } else {
                a02 = null;
            }
            if (!(a02 == null || (tz1 = this.r) == null || (b2 = tz1.b()) == null)) {
                b2.f();
            }
            lzl a3 = b0.a();
            if (a3 != null) {
                a3.c(null, 0, 0);
            }
        }
        s(cVar);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void J() {
        lzl a2;
        this.p = null;
        p40 b0 = b0();
        if (b0 != null && (a2 = b0.a()) != null) {
            a2.f();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void O() {
        lzl a2;
        V();
        p40 b0 = b0();
        if (b0 != null && (a2 = b0.a()) != null) {
            a2.j();
        }
    }

    @Override // com.oplus.aiunit.vision.m40
    public final p40 b0() {
        zd6 zd6 = this.e;
        Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoState");
        return ((rc6) zd6).w;
    }

    public final void e0() {
        p40 b0 = b0();
        if (b0 != null) {
            b0.i = new a02(b0.f8332a);
            Intrinsics.checkNotNullParameter(this, "listener");
            lzl a2 = b0.a();
            if (a2 != null) {
                a2.g(this);
            }
        }
        tz1 tz1 = new tz1(this.f);
        tz1.c();
        this.r = tz1;
    }
}
