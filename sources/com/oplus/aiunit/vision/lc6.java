package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.ImageView;
import com.oplus.aiunit.vision.vx0;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;

/* compiled from: EditorAiIDPhotoState.kt */
/* loaded from: classes10.dex */
public final class lc6 extends vx0.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vx0.b f6704a;
    public final /* synthetic */ rc6 b;

    public lc6(bs6 bs6, rc6 rc6) {
        this.f6704a = bs6;
        this.b = rc6;
    }

    @Override // com.oplus.aiunit.vision.vx0.a
    public final void a() {
        BaseActivity r0;
        Integer num;
        vx0.b bVar = this.f6704a;
        if (bVar != null) {
            bs6 bs6 = (bs6) bVar;
            ((hs6) bs6.f2494a).e((zd6) bs6.b);
        }
        uc6 Y = this.b.Y();
        if (Y != null) {
            Y.C = true;
            Y.G();
            q8h q8h = Y.d;
            if (q8h != null && (r0 = q8h.r0()) != null && (num = Y.Z) != null) {
                r0.y(num.intValue());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vx0.a
    public final void b(float f) {
        uc6 Y = this.b.Y();
        if (Y != null) {
            float f2 = ((float) 1) - f;
            View view = Y.j;
            if (view != null) {
                view.setAlpha(f2);
            }
            EditorBottomActionBar editorBottomActionBar = Y.k;
            if (editorBottomActionBar != null) {
                editorBottomActionBar.setAlpha(f2);
            }
            ImageView imageView = Y.U;
            if (imageView != null) {
                imageView.setAlpha(f2);
            }
        }
    }
}
