package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPagePreTransitionController.kt */
/* loaded from: classes8.dex */
public final class flg implements mia {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pj1 f4193a;
    public final /* synthetic */ Fragment b;
    public final /* synthetic */ BaseActivity.c c;
    public final /* synthetic */ evh d;

    public flg(pj1 pj1, TemplateFragment templateFragment, elg elg, evh evh) {
        this.f4193a = pj1;
        this.b = templateFragment;
        this.c = elg;
        this.d = evh;
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void a() {
        BaseActivity baseActivity;
        this.f4193a.f8522a.setVisibility(0);
        FragmentActivity activity = this.b.getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            BaseActivity.c cVar = this.c;
            Intrinsics.checkNotNullParameter(cVar, "listener");
            ArrayList<BaseActivity.c> arrayList = baseActivity.r;
            if (!arrayList.contains(cVar)) {
                arrayList.add(cVar);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void b() {
        PhotoClipBoundTransitionView photoClipBoundTransitionView = this.d.f3862a;
        BaseActivity baseActivity = null;
        photoClipBoundTransitionView.setImageBitmap(null);
        photoClipBoundTransitionView.setBackgroundColor(0);
        this.f4193a.f8522a.setVisibility(8);
        FragmentActivity activity = this.b.getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        }
        if (baseActivity != null) {
            BaseActivity.c cVar = this.c;
            Intrinsics.checkNotNullParameter(cVar, "listener");
            baseActivity.r.remove(cVar);
        }
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void d() {
        PhotoClipBoundTransitionView photoClipBoundTransitionView = this.d.f3862a;
        photoClipBoundTransitionView.setImageBitmap(null);
        photoClipBoundTransitionView.setBackgroundColor(0);
        this.f4193a.f8522a.setVisibility(8);
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void c() {
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void e() {
    }
}
