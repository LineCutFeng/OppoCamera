package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.widget.WatermarkPersonalizedEditTextItemView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dx1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3453a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dx1(int i, Object obj, Object obj2) {
        this.f3453a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.f3453a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                BaseTimeNodeFragment.B3((FastScrollerButtonView) obj2, (BaseTimeNodeFragment) obj, motionEvent);
                return true;
            default:
                WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = (WatermarkPersonalizedEditSection) obj2;
                WatermarkPersonalizedEditTextItemView watermarkPersonalizedEditTextItemView = (WatermarkPersonalizedEditTextItemView) obj;
                Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
                Intrinsics.checkNotNullParameter(watermarkPersonalizedEditTextItemView, "$parent");
                int action = motionEvent.getAction();
                if (action == 0) {
                    watermarkPersonalizedEditSection.O0 = (int) motionEvent.getX();
                    watermarkPersonalizedEditSection.P0 = (int) motionEvent.getY();
                    watermarkPersonalizedEditTextItemView.setBackgroundResource(R$drawable.picture3d_editor_personalise_text_list_item_bg_pressed);
                    return false;
                } else if (action != 1 && action != 3) {
                    return false;
                } else {
                    watermarkPersonalizedEditTextItemView.setBackgroundResource(R$drawable.picture3d_editor_personalise_text_list_item_bg);
                    return false;
                }
        }
    }
}
