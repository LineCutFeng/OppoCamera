package com.oplus.aiunit.vision;

import android.view.View;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.heytap.cloudkit.libpay.widget.CloudPayCategoryGroupLayout;
import com.oplus.gallery.mappage.MapViewFragment;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ts7 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10490a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ts7(Object obj, int i) {
        this.f10490a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f10490a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((FeedbackActivity) obj).lambda$onCreate$1(view);
                return;
            case 1:
                CloudPayCategoryGroupLayout.a((CloudPayCategoryGroupLayout) obj, view);
                return;
            case 2:
                urd.invoke$lambda$1((zrd) obj, view);
                return;
            case 3:
                Function0 function0 = (Function0) obj;
                int i2 = MapViewFragment.I0;
                Intrinsics.checkNotNullParameter(function0, "$onClick");
                if (!e8k.g()) {
                    function0.invoke();
                    return;
                }
                return;
            case 4:
                AIRepairSection aIRepairSection = (AIRepairSection) obj;
                doj doj = AIRepairSection.y;
                Intrinsics.checkNotNullParameter(aIRepairSection, "this$0");
                if (!e8k.g()) {
                    han.e(aIRepairSection.j, "AIRepairVM/clickIntroduction", Unit.INSTANCE);
                    return;
                }
                return;
            case 5:
                CapsuleView capsuleView = (CapsuleView) obj;
                int i3 = CapsuleView.g;
                Intrinsics.checkNotNullParameter(capsuleView, "this$0");
                if (e8k.g()) {
                    kg8.i("CapsuleView", yz2.INSTANCE, 2);
                    return;
                }
                kg8.c("CapsuleView", 3, zz2.INSTANCE);
                g03 g03 = capsuleView.f;
                if (g03 != null) {
                    g03.a();
                    return;
                }
                return;
            default:
                StickerViewPagerAdapter stickerViewPagerAdapter = (StickerViewPagerAdapter) obj;
                int i4 = StickerViewPagerAdapter.ViewPagerHolder.c;
                Intrinsics.checkNotNullParameter(stickerViewPagerAdapter, "this$0");
                stickerViewPagerAdapter.b.W(null, "enter_add_sticker", null);
                return;
        }
    }
}
