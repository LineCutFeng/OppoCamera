package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class f13 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptionInputDialogFragment f3920a;
    public final /* synthetic */ Ref.IntRef b;

    public /* synthetic */ f13(CaptionInputDialogFragment captionInputDialogFragment, Ref.IntRef intRef) {
        this.f3920a = captionInputDialogFragment;
        this.b = intRef;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        int i2;
        int i3 = CaptionInputDialogFragment.B;
        CaptionInputDialogFragment captionInputDialogFragment = this.f3920a;
        Intrinsics.checkNotNullParameter(captionInputDialogFragment, "this$0");
        Ref.IntRef intRef = this.b;
        Intrinsics.checkNotNullParameter(intRef, "$softInputHeight");
        TabLayout tabLayout = captionInputDialogFragment.l;
        int i4 = 0;
        if (tabLayout != null) {
            i = tabLayout.getHeight();
        } else {
            i = 0;
        }
        LinearLayout linearLayout = captionInputDialogFragment.p;
        if (linearLayout != null) {
            i4 = linearLayout.getHeight();
        }
        int i5 = i + i4;
        if (i5 != 0 && captionInputDialogFragment.r == 0) {
            captionInputDialogFragment.r = i5;
        } else if (i5 != captionInputDialogFragment.r) {
            captionInputDialogFragment.r = i5;
            int i6 = intRef.element;
            if (i6 > 0) {
                i2 = i5 + i6;
            } else {
                i2 = captionInputDialogFragment.getResources().getDimensionPixelOffset(R$dimen.videoeditor_caption_layout_height);
            }
            captionInputDialogFragment.P1(i2, true);
        }
    }
}
