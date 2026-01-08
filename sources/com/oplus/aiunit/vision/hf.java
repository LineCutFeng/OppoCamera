package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.nd6;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionPagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class hf implements nd6.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5041a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ hf(COUITextView cOUITextView, boolean z) {
        this.f5041a = cOUITextView;
        this.b = z;
    }

    @Override // com.oplus.aiunit.vision.nd6.a
    public final void onAnimationEnd() {
        int i;
        int i2 = AIRepairIntroductionPagerAdapter.ViewHolder.d;
        View view = this.f5041a;
        Intrinsics.checkNotNullParameter(view, "$this_startAnim");
        if (this.b) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }
}
