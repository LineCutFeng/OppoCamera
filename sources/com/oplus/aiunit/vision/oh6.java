package com.oplus.aiunit.vision;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.enhance.OcrResultActivity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorEnhanceTextState.java */
/* loaded from: classes10.dex */
public final class oh6 extends he6 {
    public bja A;
    public mtb x;
    public zwl y;
    public boolean z = false;
    public final a B = new a(this.e);
    public boolean C = false;
    public lh6 w = new lh6(this, Looper.getMainLooper());

    public oh6(q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super("EnhanceText", q8h, relativeLayout, photoEditorView);
        this.A = null;
        this.A = (bja) ((GalleryApplication) zt4.f13129a).a(bja.class);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void C() {
        super.C();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void N(boolean z) {
        mtb mtb;
        super.N(z);
        this.c.g0 = false;
        S(this.C);
        this.C = false;
        if (this.z && (mtb = this.x) != null) {
            mtb.k();
        }
        zwl zwl = this.y;
        if (zwl != null) {
            Y(zwl);
            this.y = null;
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void R() {
        super.R();
        mtb mtb = this.x;
        if (mtb != null) {
            mtb.b();
        }
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final zm6 T() {
        return new rh6(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void V(int i) {
        Boolean A1;
        BaseActivity baseActivity;
        Bitmap bitmap;
        int i2 = R$id.picture3d_editor_id_text_correct;
        ViewGroup viewGroup = this.f;
        q8h q8h = this.d;
        PhotoEditorView photoEditorView = this.c;
        if (i == i2) {
            eh6 eh6 = new eh6(q8h, viewGroup, photoEditorView);
            pil pil = eh6.p;
            if (!(pil == null || (bitmap = pil.d.f2823a) == null || bitmap.isRecycled())) {
                ((nw1) this.g).c0();
                photoEditorView.g0 = true;
                photoEditorView.X();
                photoEditorView.b0(new wed(bitmap), false);
            }
            l(eh6);
            this.C = true;
        } else if (i == R$id.picture3d_editor_id_text_effect) {
            l(new gh6(q8h, viewGroup, photoEditorView));
        } else if (i == R$id.picture3d_editor_id_text_ocr) {
            bja bja = this.A;
            if (bja == null || (A1 = bja.A1("authorize_enhance_text")) == null || A1.booleanValue()) {
                X();
                return;
            }
            if (q8h != null) {
                baseActivity = q8h.r0();
            } else {
                baseActivity = null;
            }
            if (baseActivity != null) {
                int i3 = mwe.f7357a;
                kh6 kh6 = new mwe.c() { // from class: com.oplus.aiunit.vision.kh6
                    @Override // com.oplus.aiunit.vision.mwe.c
                    public final void b() {
                        oh6 oh6 = oh6.this;
                        bja bja2 = oh6.A;
                        if (bja2 != null) {
                            bja2.r8("authorize_enhance_text");
                        }
                        vid.h(true);
                        oh6.X();
                    }
                };
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                Intrinsics.checkNotNullParameter(kh6, "positiveClick");
                String string = baseActivity.getString(R$string.authorizing_enhance_text_statement);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CharSequence a2 = mwe.a(baseActivity);
                NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(baseActivity, R$style.COUIAlertDialog_BottomWarning);
                normalStatementBuilder.a(string);
                normalStatementBuilder.b(a2);
                Intrinsics.checkNotNullExpressionValue(normalStatementBuilder.mo84setTitle(mwe.f7357a).setPositiveButton(mwe.b, (DialogInterface.OnClickListener) new bwe(kh6, 0)).setNegativeButton(mwe.c, (DialogInterface.OnClickListener) new cwe(null, 0)).show(), "show(...)");
            }
        } else if (i == R$id.picture3d_editor_id_text_convert_doc) {
            ((ie6) this.p).B0();
        } else {
            sum.a("can not response this! view id = ", i, "EditorEnhanceTextState", null);
        }
    }

    public final void X() {
        Message obtain = Message.obtain();
        obtain.what = 1;
        this.w.sendMessageDelayed(obtain, SDKConfig.CWR_TIME);
        pil a0 = ((r97) this.g).a0();
        if (a0 == null) {
            kg8.K("EditorEnhanceTextState", "clickOcr, imagePack is null", null);
            return;
        }
        Bitmap bitmap = a0.d.f2823a;
        if (bitmap == null) {
            kg8.K("EditorEnhanceTextState", "clickOcr, bitmap is null", null);
            return;
        }
        mtb mtb = this.x;
        if (mtb == null) {
            int i = com.oplus.gallery.photoeditor.R$string.picture3d_enhance_text_detecting;
            mtb.a aVar = new mtb.a(this.e, false);
            aVar.k(i);
            aVar.e(false);
            mtb mtb2 = (mtb) aVar.a();
            mtb2.k();
            this.x = mtb2;
        } else if (!mtb.f()) {
            this.x.k();
        }
        r97 r97 = (r97) this.g;
        nh6 nh6 = new nh6(this);
        r97.getClass();
        r97.b0(new of8(1, r97, bitmap, nh6));
        this.z = true;
    }

    public final void Y(zwl zwl) {
        if (zwl == null) {
            kg8.I("EditorEnhanceTextState", "startOcrResultActivity, onResult entry is null");
            kim.g(com.oplus.gallery.photoeditor.R$string.picture3d_enhance_text_detect_fail);
        } else if (TextUtils.isEmpty(zwl.f13173a)) {
            kim.g(com.oplus.gallery.photoeditor.R$string.picture3d_enhance_text_ocr_no_text);
        } else {
            Intent intent = new Intent();
            intent.setClass(this.e.getApplicationContext(), OcrResultActivity.class);
            intent.putExtra("ocr_result_text", zwl.f13173a);
            try {
                this.d.r0().startActivity(intent);
            } catch (ActivityNotFoundException e) {
                kg8.o("EditorEnhanceTextState", "startOcrResultActivity", e);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.w9e
    public final void d(int i, View view) {
        super.d(i, view);
        this.c.U(false);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new r97();
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void t() {
        this.B.j();
        pv7.j(new tt7(this.e.getExternalCacheDir(), "enhance_text_temp_file"));
        yfa.b(this.A);
        super.t();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        super.w(q8h, photoEditorView, r86);
        ((r97) this.g).b0(new rim(this, 6));
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
