package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.leo;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class b5d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2220a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b5d(Object obj, int i) {
        this.f2220a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f2220a;
        Object obj = this.b;
        switch (i) {
            case 0:
                MosaicSection mosaicSection = (MosaicSection) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                Intrinsics.checkNotNullParameter(mosaicSection, "this$0");
                mosaicSection.M0(a.c.c, false);
                return;
            default:
                leo leo = (leo) obj;
                leo.b bVar = leo.c;
                if (bVar != null) {
                    bVar.feedbacka();
                }
                leo.dismiss();
                return;
        }
    }
}
