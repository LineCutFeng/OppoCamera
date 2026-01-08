package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiIDPhotoFloatWindowManager.kt */
/* loaded from: classes10.dex */
public final class x40 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11961a;
    public final PhotoEditorView b;
    public final g50 c;
    public boolean d = true;
    public boolean e;
    public final a f;
    public final w40 g;

    /* compiled from: AiIDPhotoFloatWindowManager.kt */
    /* loaded from: classes10.dex */
    public static final class a implements PhotoEditorView.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ x40 f11962a;

        public a(x40 x40) {
            this.f11962a = x40;
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void n() {
            x40 x40 = this.f11962a;
            if (x40.d) {
                return;
            }
            if (s6o.j()) {
                g50.c(x40.c, x40.b);
                return;
            }
            t3c.a().post(new ef8(x40, 5));
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationEnd(int i) {
            StringBuilder sb = new StringBuilder("[onAnimationEnd] renderAnimFinish->");
            x40 x40 = this.f11962a;
            k3c.a(sb, x40.d, "AiIDPhotoFloatWindowManager", null);
            x40.d = true;
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationStart(int i) {
            boolean z;
            boolean z2;
            kg8.e("AiIDPhotoFloatWindowManager", "[onAnimationStart]", null);
            x40 x40 = this.f11962a;
            gao a2 = x40.a();
            if (a2 != null) {
                z = a2.d();
            } else {
                z = false;
            }
            if (x40.e != z) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                kg8.e("AiIDPhotoFloatWindowManager", "[isSwitchWindowMode]:mIsFloatingWindowMode->" + x40.e + ",floatingWindowMode->" + z, null);
            }
            x40.e = z;
            if (z2) {
                x40.d = false;
            }
        }
    }

    public x40(Context context, PhotoEditorView photoEditorView, g50 g50) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        Intrinsics.checkNotNullParameter(g50, "previewManager");
        this.f11961a = context;
        this.b = photoEditorView;
        this.c = g50;
        a aVar = new a(this);
        this.f = aVar;
        w40 w40 = new w40(this);
        this.g = w40;
        gao a2 = a();
        if (a2 != null) {
            z = a2.d();
        } else {
            z = false;
        }
        this.e = z;
        photoEditorView.M(aVar);
        gao a3 = a();
        if (a3 != null) {
            a3.e(w40);
        }
    }

    public final gao a() {
        BaseActivity baseActivity;
        Context context = this.f11961a;
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            return baseActivity.T();
        }
        return null;
    }
}
