package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.zd6;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class kp implements ljk.d, ld6.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f6413a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kp(Object obj, Object obj2) {
        this.f6413a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.ljk.d
    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
        mp mpVar = (mp) this.f6413a;
        zd6.b bVar = (zd6.b) this.b;
        if (z) {
            mpVar.c.p(bitmap);
        }
        mpVar.q(bVar, z);
    }

    @Override // com.oplus.aiunit.vision.ld6.b
    public final void onAnimationEnd() {
        View view = (View) this.b;
        ViewGroup viewGroup = ((pe6) this.f6413a).f;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }
}
