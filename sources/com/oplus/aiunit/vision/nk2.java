package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.gallery.sharepage.R$dimen;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import com.oplus.gallery.sharepage.widget.ShareScrollView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class nk2 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7625a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nk2(Object obj, int i) {
        this.f7625a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10 = this.f7625a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((COUIInputView) obj).lambda$initListener$0(view, i, i2, i3, i4, i5, i6, i7, i8);
                return;
            default:
                SendMediaFragment sendMediaFragment = (SendMediaFragment) obj;
                int i11 = SendMediaFragment.j0;
                Intrinsics.checkNotNullParameter(sendMediaFragment, "this$0");
                int i12 = i4 - i2;
                if (i12 != i8 - i6) {
                    int dimensionPixelSize = sendMediaFragment.getResources().getDimensionPixelSize(R$dimen.main_resolver_gallery_panel_min_content_height);
                    int intValue = sendMediaFragment.k().b.f14056a.intValue();
                    d3c.a(bl2.a("refreshLayout. contentHeight=", i12, ", windowHeight=", intValue, ", breakpoint="), dimensionPixelSize, "SendMediaFragment", null);
                    if (intValue < dimensionPixelSize) {
                        int dimensionPixelSize2 = sendMediaFragment.getResources().getDimensionPixelSize(R$dimen.main_resolver_gallery_bottom_height_in_smallLandscape);
                        ShareGalleryRecyclerView shareGalleryRecyclerView = sendMediaFragment.Q;
                        if (shareGalleryRecyclerView != null) {
                            i9 = shareGalleryRecyclerView.getTop();
                        } else {
                            i9 = 0;
                        }
                        int i13 = (i12 - i9) - dimensionPixelSize2;
                        ShareGalleryRecyclerView shareGalleryRecyclerView2 = sendMediaFragment.Q;
                        if (shareGalleryRecyclerView2 != null) {
                            ViewGroup.LayoutParams layoutParams = shareGalleryRecyclerView2.getLayoutParams();
                            if (layoutParams != null) {
                                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                                layoutParams2.height = i13;
                                shareGalleryRecyclerView2.setLayoutParams(layoutParams2);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            }
                        }
                        ShareScrollView shareScrollView = sendMediaFragment.P;
                        if (shareScrollView != null) {
                            shareScrollView.setMeasureSpec(0);
                        }
                        ShareScrollView shareScrollView2 = sendMediaFragment.P;
                        if (shareScrollView2 != null) {
                            shareScrollView2.setFillViewport(false);
                            return;
                        }
                        return;
                    }
                    ShareGalleryRecyclerView shareGalleryRecyclerView3 = sendMediaFragment.Q;
                    if (shareGalleryRecyclerView3 != null) {
                        ViewGroup.LayoutParams layoutParams3 = shareGalleryRecyclerView3.getLayoutParams();
                        if (layoutParams3 != null) {
                            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                            layoutParams4.height = 0;
                            layoutParams4.weight = 1.0f;
                            shareGalleryRecyclerView3.setLayoutParams(layoutParams4);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        }
                    }
                    ShareScrollView shareScrollView3 = sendMediaFragment.P;
                    if (shareScrollView3 != null) {
                        shareScrollView3.setMeasureSpec(Integer.MIN_VALUE);
                    }
                    ShareScrollView shareScrollView4 = sendMediaFragment.P;
                    if (shareScrollView4 != null) {
                        shareScrollView4.setFillViewport(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
