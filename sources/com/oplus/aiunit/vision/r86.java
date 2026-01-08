package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.au;
import com.oplus.aiunit.vision.hk6;
import com.oplus.aiunit.vision.hs6;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.vrf;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.d;
import com.oplus.gallery.pictureeditorpage.common.EnterEditType;
import com.support.appcompat.R$anim;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EditablePhotoPage.java */
/* loaded from: classes10.dex */
public final class r86 extends au implements hs6.b, obe {
    public static final Object r0 = new Object();
    public String B;
    public hs6 F;
    public js6 Q;
    public rtb R;
    public boolean W;
    public Uri X;
    public Fragment a0;
    public String h0;
    public PhotoEditorView s = null;
    public Uri t = null;
    public String u = null;
    public String v = null;
    public String w = null;
    public String x = null;
    public String y = null;
    public String z = null;
    public boolean A = false;
    public PreviewScreenNail C = null;
    public Bundle D = null;
    public final b E = new b();
    public vn6 G = null;
    public GifSynthesisDataManager H = null;
    public final cy8 O = new cy8();
    public final Handler P = new Handler();
    public p86 S = null;
    public q86 T = null;
    public k86 U = null;
    public yle V = null;
    public boolean Y = false;
    public boolean Z = false;
    public boolean b0 = false;
    public final Rect c0 = new Rect();
    public Rect d0 = new Rect();
    public View e0 = null;
    public ClipBoundTransitionView f0 = null;
    public jk6 g0 = null;
    public boolean i0 = false;
    public boolean j0 = false;
    public String k0 = null;
    public Long l0 = 0L;
    public EnterEditType m0 = EnterEditType.PHOTO_DEFAULT;
    public orf n0 = null;
    public Deferred<Bitmap> o0 = null;
    public boolean p0 = true;
    public final f86 q0 = new f86(this, 0);

    /* compiled from: EditablePhotoPage.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9327a;

        static {
            int[] iArr = new int[EnterEditType.values().length];
            f9327a = iArr;
            try {
                iArr[EnterEditType.EXTERNAL_DOODLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9327a[EnterEditType.EXTERNAL_AI_REPAIR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9327a[EnterEditType.EXTERNAL_AI_ID_PHOTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9327a[EnterEditType.EXTERNAL_AI_ELIMINATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9327a[EnterEditType.EXTERNAL_AI_GROUP_PHOTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9327a[EnterEditType.PHOTO_AIIDPHOTO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9327a[EnterEditType.PHOTO_ENHANCE_TEXT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9327a[EnterEditType.PHOTO_SUPER_TEXT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9327a[EnterEditType.PHOTO_GIF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9327a[EnterEditType.PHOTO_WATER_MARK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9327a[EnterEditType.PHOTO_GROUP_PHOTO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9327a[EnterEditType.EXTERNAL_DROP_PICTURE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* compiled from: EditablePhotoPage.java */
    /* loaded from: classes10.dex */
    public class b extends hg8 {
        public boolean m = false;
        public hs6 n = null;
        public final RectF o = new RectF();
        public boolean p = true;

        public b() {
        }

        @Override // com.oplus.aiunit.vision.hg8
        public final void G(uf8 uf8) {
            if (r() != 1) {
                uf8.l(-1);
                super.G(uf8);
                uf8.j();
            }
        }

        @Override // com.oplus.aiunit.vision.hg8
        public final boolean b(MotionEvent motionEvent) {
            boolean z;
            int action = motionEvent.getAction();
            boolean z2 = true;
            if (action == 0) {
                hs6 hs6 = r86.this.F;
                if (hs6 == null || !hs6.j(motionEvent)) {
                    z = false;
                } else {
                    z = true;
                }
                this.m = z;
            } else {
                z = false;
            }
            if (!this.m) {
                return super.b(motionEvent);
            }
            if (action == 0) {
                return z;
            }
            hs6 hs62 = this.n;
            if (hs62 == null || !hs62.j(motionEvent)) {
                z2 = false;
            }
            return z2;
        }

        @Override // com.oplus.aiunit.vision.hg8
        public final void z(boolean z, int i, int i2, int i3, int i4) {
            boolean z2;
            zd6 i5;
            kg8.f("EditablePhotoPage", null, new s86(i, i2, i3, i4));
            r86 r86 = r86.this;
            RelativeLayout relativeLayout = r86.F.d;
            vrf.l.getClass();
            Rect b = vrf.b.b(relativeLayout);
            RectF rectF = this.o;
            int i6 = 1;
            if (Float.compare(rectF.top, (float) b.top) == 0 && Float.compare(rectF.left, (float) b.left) == 0 && Float.compare(rectF.right, (float) b.right) == 0 && Float.compare(rectF.bottom, (float) b.bottom) == 0) {
                z2 = false;
            } else {
                rectF.set(b);
                z2 = true;
            }
            kg8.f("EditablePhotoPage", null, new is3(this, 2));
            if (!(rectF.width() == 0.0f || rectF.height() == 0.0f)) {
                i6 = 0;
            }
            K(i6);
            boolean z3 = z2 | z;
            hs6 hs6 = r86.F;
            if (!(hs6 == null || (i5 = hs6.i()) == null)) {
                i5.s(i, i2, i3, i4, z3);
            }
            this.p = false;
        }
    }

    public static void q(r86 r86) {
        BaseActivity baseActivity = r86.c;
        if (baseActivity != null && !baseActivity.isFinishing() && !baseActivity.isDestroyed()) {
            Toast.makeText(baseActivity, R$string.common_loading_failure, 1).show();
            super.b();
        }
    }

    public final void A(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
        boolean z;
        if (uri == null) {
            kg8.K("EditablePhotoPage", "saveFileComplete, uri is null!", null);
            return;
        }
        js6 js6 = this.Q;
        if (!js6.e || !js6.c) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Context context = js6.h;
            Intent intent = new Intent();
            intent.putExtra("isInternalSdcard", js6.g);
            intent.putExtra("shareSource", "edit_camera");
            intent.setDataAndType(uri, "image/jpeg");
            intent.setAction((String) y11.a.y.getValue());
            intent.setPackage(zt4.f13129a.getPackageName());
            try {
                context.startActivity(intent);
                ((Activity) context).overridePendingTransition(R$anim.coui_push_up_enter_activitydialog, 0);
            } catch (Exception e) {
                r6o.a("startShareImgActivity, e:", e, "EditorStateMenuManager", null);
            }
        }
        e01.f().c(new Uri[]{uri});
        e01.c().t("sync_incr", "sync_type_edit_photo");
        this.X = uri;
        D(uri, fue, fue2, bitmap);
    }

    public final void B(int i) {
        if (i != 0) {
            if (i == 1) {
                kim.g(R$string.common_collage_low_memory_to_save);
            } else if (i == 2) {
                kim.g(R$string.common_collage_too_large_to_save);
            } else if (i == 3) {
                kim.g(R$string.common_saving_failure);
            }
            super.b();
        }
    }

    public final void C(@ColorInt int i) {
        Fragment fragment = this.a0;
        if (fragment == null) {
            this.a0 = this.c.getSupportFragmentManager().findFragmentById(R$id.base_fragment_container);
        } else if (fragment.getView() != null) {
            this.a0.getView().setBackgroundColor(i);
        }
    }

    public final void D(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
        v40 v40;
        Intent intent = new Intent();
        intent.setData(uri);
        if (fue != null) {
            intent.putExtra("media-item-path", fue.toString());
        }
        if (fue2 != null) {
            intent.putExtra("media-set-path", fue2.toString());
        }
        if (!TextUtils.isEmpty(this.x)) {
            intent.putExtra("invoker", this.x);
        }
        if (!TextUtils.isEmpty(this.z)) {
            intent.putExtra("edit_skill", this.z);
        }
        if (!TextUtils.isEmpty(this.k0)) {
            intent.putExtra("chain_from", this.k0);
        }
        if (bitmap != null) {
            if (this.p0) {
                p7b.h(intent, new TransBitmapBinder(bitmap));
            }
            intent.putExtra("media-item-rect", r(bitmap.getWidth(), bitmap.getHeight()));
        }
        intent.putExtra("is_cancel_from_edit", false);
        au.b bVar = this.f;
        if (bVar != null) {
            bVar.b = -1;
            bVar.c = intent;
        }
        if (v() || u()) {
            super.b();
        } else if (this.g0 != null) {
            RectF rectF = null;
            if (bitmap == null) {
                kg8.o("EditablePhotoPage", "updateTransitionManager bitmap is null", null);
            } else if (!v() && this.g0 != null) {
                if (this.f0 != null) {
                    c7a c7a = (c7a) ((GalleryApplication) this.b.v0().getApplicationContext()).a(c7a.class);
                    if (c7a != null) {
                        try {
                            c7a.X5(bitmap);
                        } catch (Throwable th) {
                            try {
                                c7a.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (c7a != null) {
                        c7a.close();
                    }
                    this.f0.setImageBitmap(bitmap);
                }
                zd6 i = this.F.i();
                if ((i instanceof rc6) && (v40 = ((rc6) i).X().b) != null) {
                    rectF = v40.b();
                }
                if (rectF == null) {
                    rectF = this.O.q();
                }
                this.g0.a(new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom), r(bitmap.getWidth(), bitmap.getHeight()));
            }
        }
    }

    public final void F(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.m0 == EnterEditType.EXTERNAL_AI_GROUP_PHOTO) {
            z = true;
        } else {
            z = false;
        }
        if (this.W || u()) {
            z2 = true;
        } else {
            z2 = false;
        }
        js6 js6 = this.Q;
        if (!js6.e || !js6.c) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z && z2 && !z3) {
            q8h q8h = this.b;
            if (q8h == null) {
                kg8.o("EditablePhotoPage", "mPictureContext cannot be converted to Activity type , mPictureContext is null ", null);
                return;
            }
            BaseActivity r02 = q8h.r0();
            Intent intent = new Intent();
            intent.putExtra("navigate_title_id", R$string.common_back);
            String packageName = r02.getPackageName();
            if (!TextUtils.isEmpty(packageName)) {
                intent.setPackage(packageName);
            } else {
                intent.setPackage(zt4.f13129a.getPackageName());
            }
            if (i == 1) {
                intent.setDataAndType(this.X, VideoUtils.IMAGE_UNSPECIFIED);
            } else if (i == 0) {
                intent.setDataAndType(this.t, VideoUtils.IMAGE_UNSPECIFIED);
            }
            intent.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            if (t() && v()) {
                kg8.e("EditablePhotoPage", "startPhotoPage: FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS|FLAG_ACTIVITY_NEW_TASK", null);
                intent.addFlags(276824064);
                intent.putExtra("media-from", "from_ai_id_photo");
            }
            if (v() && this.i0) {
                intent.setAction((String) y11.a.s.getValue());
                r02.overridePendingTransition(0, 0);
            } else if (u()) {
                intent.setAction("com.android.camera.action.REVIEW");
                r02.overridePendingTransition(0, 0);
            } else {
                intent.setAction("android.intent.action.VIEW");
                r02.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.photoeditor.R$anim.picture3d_open_slide_exit);
            }
            try {
                r02.startActivity(intent);
            } catch (Exception e) {
                kg8.K("EditablePhotoPage", "startPhotoPage: startActivity error", e);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        hs6 hs6 = this.F;
        if (hs6 != null) {
            pd6 pd6 = hs6.s;
            q8h q8h = hs6.c;
            if (pd6 != null) {
                AppUiResponder.b k = q8h.k();
                Intrinsics.checkNotNullParameter(k, "appUiConfig");
                pd6.f8441a = k;
                pd6.b = true;
            } else {
                hs6.s = new pd6(q8h.k(), true);
            }
            pd6 pd62 = hs6.s;
            lw6 lw6 = hs6.j;
            lw6.getClass();
            Intrinsics.checkNotNullParameter(pd62, "config");
            lw6.a(pd62);
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void b() {
        super.b();
    }

    @Override // com.oplus.aiunit.vision.hs6.b
    public final void c() {
        synchronized (r0) {
            rtb rtb = this.R;
            if (rtb != null && !this.Y) {
                rtb.e(0);
                kg8.d("EditablePhotoPage", "onLoadingClick, show dialog.");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void d(boolean z) {
        zd6 i;
        hs6 hs6 = this.F;
        if (hs6 != null && (i = hs6.i()) != null) {
            i.v(z);
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void e(AppUiResponder.b bVar) {
        hs6 hs6 = this.F;
        boolean z = false;
        if (hs6 != null) {
            pd6 pd6 = hs6.s;
            if (pd6 != null) {
                Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
                pd6.f8441a = bVar;
                pd6.b = false;
            } else {
                hs6.s = new pd6(bVar, false);
            }
            pd6 pd62 = hs6.s;
            lw6 lw6 = hs6.j;
            lw6.getClass();
            Intrinsics.checkNotNullParameter(pd62, "config");
            lw6.a(pd62);
        }
        WindowSizeForm.Companion.getClass();
        WindowSizeForm a2 = WindowSizeForm.a.a(bVar);
        if (a2 == WindowSizeForm.MULTI_WINDOW || a2 == WindowSizeForm.MICRO_SIZE) {
            z = true;
        }
        if (z) {
            this.c.J();
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void f() {
        hs6 hs6 = this.F;
        if (hs6 != null) {
            kg8.e("EditorStateManager", "onBackPressed", null);
            Stack<zd6> stack = hs6.f;
            boolean z = false;
            if (!stack.isEmpty()) {
                zd6 i = hs6.i();
                if (i != null && !i.B()) {
                    i.t();
                    stack.pop();
                    if (!stack.isEmpty()) {
                        hs6.k(stack.peek(), false);
                        hs6.a aVar = hs6.o;
                        if (aVar != null) {
                            ((r86) ((yle) aVar).f12603a).getClass();
                        }
                    }
                }
                z = true;
            }
            if (z) {
                return;
            }
        }
        super.f();
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0527  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x052c  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0539  */
    @Override // com.oplus.aiunit.vision.au
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(android.os.Bundle r25) {
        /*
        // Method dump skipped, instructions count: 2652
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r86.g(android.os.Bundle):void");
    }

    @Override // com.oplus.aiunit.vision.au
    public final void h() {
        ArrayList arrayList;
        ArrayList arrayList2;
        rtb rtb = this.R;
        if (rtb != null) {
            rtb.a(0);
        }
        this.c.K(this);
        bu a2 = bu.a();
        if (a2 != null) {
            synchronized (a2) {
                kg8.A("ActivityStateKeeper", "[unregisterActivityState] Unregister state (" + r86.class.getSimpleName() + "#" + hashCode() + ") from state keeper");
                a2.f2519a.remove(this);
                a2.c.remove(this);
                a2.b.remove(this);
                kg8.A("ActivityStateKeeper", "[unregisterActivityState] Registered state size: " + a2.f2519a.size());
            }
        }
        GifSynthesisDataManager gifSynthesisDataManager = this.H;
        if (gifSynthesisDataManager != null) {
            GifSynthesisDataManager.a aVar = gifSynthesisDataManager.f;
            aVar.c.clear();
            List<fue> list = aVar.d;
            if (list instanceof ArrayList) {
                arrayList = (ArrayList) list;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                arrayList.clear();
            }
            List<GifSynthesisDataManager.b> list2 = aVar.e;
            if (list2 instanceof ArrayList) {
                arrayList2 = (ArrayList) list2;
            } else {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            gifSynthesisDataManager.f15272a.r0().getLifecycle().removeObserver(gifSynthesisDataManager.b());
        }
        this.F.d.findViewById(com.oplus.gallery.photoeditor.R$id.default_preview_area).removeOnLayoutChangeListener(this.q0);
        hs6 hs6 = this.F;
        while (true) {
            Stack<zd6> stack = hs6.f;
            if (stack.isEmpty()) {
                break;
            }
            stack.pop().t();
        }
        hs6.d.setVisibility(8);
        hs6.f5195a.removeCallbacksAndMessages(null);
        this.b.e1().h(this.F.h);
        PhotoEditorView photoEditorView = this.s;
        k86 k86 = this.U;
        if (k86 != null) {
            photoEditorView.o.remove(k86);
        } else {
            photoEditorView.getClass();
        }
        b bVar = this.E;
        PhotoEditorView photoEditorView2 = this.s;
        ArrayList<hg8> arrayList3 = bVar.h;
        if (arrayList3 != null && arrayList3.remove(photoEditorView2)) {
            bVar.F(photoEditorView2);
        }
        yyl yyl = this.s.q;
        if (yyl != null) {
            yyl.i();
        }
        PreviewScreenNail previewScreenNail = this.C;
        if (previewScreenNail != null) {
            previewScreenNail.recycle();
        }
        rtl rtl = this.G.h;
        jci jci = rtl.b;
        na1 na1 = jci.f5840a;
        synchronized (na1) {
            na1.f7504a.shutdownNow();
        }
        synchronized (jci) {
            jci.b.clear();
        }
        na1 na12 = rtl.c.f7693a;
        synchronized (na12) {
            na12.f7504a.shutdownNow();
        }
        this.b.F0().a(0);
        this.b.F0().b().u = false;
        kg8.e("GLSplitMenu", "setOnlyDrawBackground, only = false", null);
        this.b.F0().b().v = false;
        this.b.V0().setVisibility(0);
        this.b.V0().e().t = false;
        kg8.e("GLActionBar", "setOnlyDrawBackground, only = false", null);
        this.b.V0().e().R = false;
        this.b.e1().d();
        kge<Integer> kge = c9h.f2690a;
        synchronized (c9h.class) {
            kge<Integer> kge2 = c9h.f2690a;
            synchronized (kge2) {
                kge2.f6302a.clear();
                kge2.b = -1;
            }
        }
        C(0);
        this.a0 = null;
        LinkedHashMap linkedHashMap = this.n0.d;
        for (fia fia : linkedHashMap.values()) {
            fia.destroy();
        }
        linkedHashMap.clear();
        this.s.b0.clear();
        this.s.x = null;
    }

    @Override // com.oplus.aiunit.vision.au
    public final void i() {
        bu a2 = bu.a();
        if (a2 != null) {
            synchronized (a2) {
                kg8.A("ActivityStateKeeper", "[tagActivityStateBackground] Tag state (" + r86.class.getSimpleName() + "#" + hashCode() + ") to background");
                a2.b(this);
                a2.c.remove(this);
                a2.b.remove(this);
                a2.b.offer(this);
                kg8.A("ActivityStateKeeper", "[tagActivityStateBackground] Background state size: " + a2.b.size());
            }
        }
        hs6 hs6 = this.F;
        if (hs6.l) {
            hs6.l = false;
            zd6 i = hs6.i();
            if (i != null) {
                i.K(true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void j() {
        bu a2 = bu.a();
        if (a2 != null) {
            synchronized (a2) {
                kg8.A("ActivityStateKeeper", "[tagActivityStateForeground] Tag state (" + r86.class.getSimpleName() + "#" + hashCode() + ") to foreground");
                a2.b(this);
                a2.b.remove(this);
                a2.c.remove(this);
                a2.c.offer(this);
                kg8.A("ActivityStateKeeper", "[tagActivityStateForeground] Foreground state size: " + a2.c.size());
            }
        }
        this.b.e1().f();
        this.b.e1().setContentPane(this.E);
        q8h q8h = this.b;
        if (q8h != null) {
            r7l a1 = q8h.a1();
            if (a1 == null || !equals(a1.d())) {
                kg8.K("ActivityState", "setNavigationBarColor, is not top state: " + this, null);
            } else {
                this.c.y(0);
            }
        }
        if (!y()) {
            this.c.t();
        }
        this.c.I(false);
        this.c.f13991a.f14016a.b.d(2);
        if (!t()) {
            this.b.V0().setVisibility(1);
            if (!this.b0) {
                this.b.F0().a(1);
            }
        }
        this.G.getClass();
        hs6 hs6 = this.F;
        if (!hs6.l) {
            hs6.l = true;
            zd6 i = hs6.i();
            if (i != null) {
                hs6.k(i, true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void k() {
        zd6 i = this.F.i();
        if (i != null) {
            q8h q8h = i.d;
            q8h.e1().g();
            try {
                pe6 pe6 = i.h;
                if (pe6 != null) {
                    pe6.t0();
                }
                ljk ljk = i.g;
                if (ljk != null && ljk.n) {
                    kg8.d("Sheet", "onStart: " + ljk);
                }
            } finally {
                q8h.e1().e();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void l(int i, int i2, Intent intent) {
        pe6 pe6;
        ArrayList<String> stringArrayListExtra;
        r86 r86;
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisAddPhotoViewModel a2;
        zd6 i3 = this.F.i();
        if ((i3 instanceof b29) && (pe6 = ((b29) i3).h) != null && (pe6 instanceof GifPhotoAddEditorUIController)) {
            Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController");
            GifPhotoAddEditorUIController gifPhotoAddEditorUIController = (GifPhotoAddEditorUIController) pe6;
            if (i == 8 && i2 == -1 && intent != null && (stringArrayListExtra = intent.getStringArrayListExtra("media-set-path")) != null && (r86 = gifPhotoAddEditorUIController.D) != null && (gifSynthesisDataManager = r86.H) != null && (a2 = gifSynthesisDataManager.a()) != null) {
                Intrinsics.checkNotNullParameter(stringArrayListExtra, "selectionCShotPhotoList");
                cm7.b(a2, new dw4("decodeSelectionCShotPhoto", tfj.b(Dispatchers.INSTANCE)), new d(a2, stringArrayListExtra, null), new v29(a2), w29.INSTANCE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.au
    public final void m() {
        zd6 i = this.F.i();
        if (i != null) {
            i.R();
        }
        vn6.g gVar = this.G.b;
        yyl yyl = gVar.e;
        if (yyl != null) {
            yyl.i();
        }
        gVar.e = null;
        yyl yyl2 = gVar.f;
        if (yyl2 != null) {
            yyl2.i();
        }
        gVar.f = null;
        this.s.getClass();
        for (fia fia : this.n0.d.values()) {
            fia.stop();
        }
    }

    public final Rect r(int i, int i2) {
        AppUiResponder.b k = this.b.k();
        return hk6.d.a(i, i2, new Rect(0, 0, k.f14055a.f14056a.intValue(), k.b.f14056a.intValue()));
    }

    public final boolean s() {
        EnterEditType enterEditType = this.m0;
        if (enterEditType == EnterEditType.EXTERNAL_AI_ELIMINATION || enterEditType == EnterEditType.EXTERNAL_AI_GROUP_PHOTO) {
            if (this.C == null || w()) {
                return false;
            }
            return true;
        } else if (v() || this.C == null || w()) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean t() {
        if (TextUtils.isEmpty(this.z) || !PhotoEditorType.isAiIDPhotoEditor(this.z)) {
            return false;
        }
        return true;
    }

    public final boolean u() {
        boolean z;
        boolean c = fy6.c();
        if (!t1l.v0.toString().equals(this.v) || c) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder("isFromExtLockCameraAndUnlockNow  mMediaSetPath = ");
        sb.append(this.v);
        sb.append(", isKeyguardLocked = ");
        sb.append(c);
        sb.append(", result = ");
        mz4.c(sb, z, "EditablePhotoPage");
        return z;
    }

    public final boolean v() {
        mz4.c(new StringBuilder("isFromExternal mIsFromExternal = "), this.W, "EditablePhotoPage");
        return this.W;
    }

    public final boolean w() {
        if (TextUtils.isEmpty(this.z) || !PhotoEditorType.isGifSynthesisEditor(this.z)) {
            return false;
        }
        return true;
    }

    public final boolean x() {
        if (TextUtils.isEmpty(this.z) || !PhotoEditorType.isPortraitBlurEditor(this.z)) {
            return false;
        }
        return true;
    }

    public final boolean y() {
        if (TextUtils.isEmpty(this.z) || !PhotoEditorType.isSuperTextEditor(this.z)) {
            return false;
        }
        return true;
    }

    public final Rect z() {
        PreviewScreenNail previewScreenNail;
        if (this.y == null || (previewScreenNail = this.C) == null || this.W) {
            return null;
        }
        return r(previewScreenNail.getWidth(), this.C.getHeight());
    }
}
