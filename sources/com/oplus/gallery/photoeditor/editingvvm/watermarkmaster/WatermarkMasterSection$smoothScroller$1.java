package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import kotlin.Metadata;

/* compiled from: WatermarkMasterSection.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterSection$smoothScroller$1", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WatermarkMasterSection$smoothScroller$1 extends LinearSmoothScroller {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkMasterSection f15089a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkMasterSection$smoothScroller$1(WatermarkMasterSection watermarkMasterSection, Context context) {
        super(context);
        this.f15089a = watermarkMasterSection;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int getHorizontalSnapPreference() {
        int i = WatermarkMasterSection.F0;
        Context context = this.f15089a.h;
        if (context == null || context.getResources().getConfiguration().getLayoutDirection() != 1) {
            return -1;
        }
        return 1;
    }
}
