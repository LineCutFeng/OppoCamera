package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.R$string;

/* compiled from: EditorEnhanceTextCorrectState.java */
/* loaded from: classes10.dex */
public final class fh6 implements zd6.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ eh6 f4134a;

    /* compiled from: EditorEnhanceTextCorrectState.java */
    /* loaded from: classes10.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            kg8.e("EnhanceTextCorrect", "clickDone, run() this = " + this, null);
            fh6 fh6 = fh6.this;
            eh6 eh6 = fh6.f4134a;
            if (eh6.p == null) {
                kg8.o("EnhanceTextCorrect", "correct save failed, mEnhanceTextImagePack is null!", null);
                kim.g(R$string.picture3d_enhance_text_correct_fail);
                return;
            }
            eh6.T();
            eh6 eh62 = fh6.f4134a;
            mtb mtb = eh62.s;
            if (mtb != null) {
                mtb.b();
            }
            eh62.b.F.h(eh62);
        }
    }

    public fh6(eh6 eh6) {
        this.f4134a = eh6;
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void a(int i) {
        mtb mtb = this.f4134a.s;
        if (mtb != null) {
            mtb.b();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
        mtb mtb = this.f4134a.s;
        if (mtb != null) {
            mtb.b();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void c(boolean z) {
        this.f4134a.f.post(new a());
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void onPrepared() {
        kg8.d("EnhanceTextCorrect", "clickDone, onPrepared() this = " + this);
    }
}
