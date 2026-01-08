package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.g03;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.CapsuleStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CapsuleView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/capsuleview/view/CapsuleView;", "Landroid/widget/RelativeLayout;", "Lcom/oplus/aiunit/vision/g03;", "listener", "", "setOnCapsuleClickListener", "", "containCapsuleBtn", "setIsContainCapsuleBtn", "Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/capsuleview/CapsuleStatus;", "getViewStatus", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CapsuleView extends RelativeLayout {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public boolean f14821a;
    public CapsuleStatus b;
    public View c;
    public ViewGroup d;
    public CapsuleProgressView e;
    public g03 f;

    /* compiled from: CapsuleView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14822a;

        static {
            int[] iArr = new int[CapsuleStatus.values().length];
            try {
                iArr[CapsuleStatus.STATUS_GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapsuleStatus.STATUS_INIT_BTN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CapsuleStatus.STATUS_ENHANCING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CapsuleStatus.STATUS_ENHANCING_WITH_CANCEL_BTN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CapsuleStatus.STATUS_GENERATING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CapsuleStatus.STATUS_GENERATING_WITH_CANCEL_BTN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f14822a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(CapsuleStatus capsuleStatus) {
        Intrinsics.checkNotNullParameter(capsuleStatus, "status");
        if (this.f14821a || capsuleStatus != CapsuleStatus.STATUS_INIT_BTN) {
            this.b = capsuleStatus;
            switch (a.f14822a[capsuleStatus.ordinal()]) {
                case 1:
                    View view = this.c;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    ViewGroup viewGroup = this.d;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                        return;
                    }
                    return;
                case 2:
                    View view2 = this.c;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    ViewGroup viewGroup2 = this.d;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                        return;
                    }
                    return;
                case 3:
                    View view3 = this.c;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    ViewGroup viewGroup3 = this.d;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(0);
                    }
                    CapsuleProgressView capsuleProgressView = this.e;
                    if (capsuleProgressView != null) {
                        capsuleProgressView.p();
                    }
                    CapsuleProgressView capsuleProgressView2 = this.e;
                    if (capsuleProgressView2 != null) {
                        capsuleProgressView2.setCancelBntShowOrHide(true);
                        return;
                    }
                    return;
                case 4:
                    View view4 = this.c;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    ViewGroup viewGroup4 = this.d;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(0);
                    }
                    CapsuleProgressView capsuleProgressView3 = this.e;
                    if (capsuleProgressView3 != null) {
                        capsuleProgressView3.p();
                    }
                    CapsuleProgressView capsuleProgressView4 = this.e;
                    if (capsuleProgressView4 != null) {
                        capsuleProgressView4.setCancelBntShowOrHide(true);
                        return;
                    }
                    return;
                case 5:
                    View view5 = this.c;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    ViewGroup viewGroup5 = this.d;
                    if (viewGroup5 != null) {
                        viewGroup5.setVisibility(0);
                    }
                    CapsuleProgressView capsuleProgressView5 = this.e;
                    if (capsuleProgressView5 != null) {
                        capsuleProgressView5.o();
                    }
                    CapsuleProgressView capsuleProgressView6 = this.e;
                    if (capsuleProgressView6 != null) {
                        capsuleProgressView6.setCancelBntShowOrHide(true);
                        return;
                    }
                    return;
                case 6:
                    View view6 = this.c;
                    if (view6 != null) {
                        view6.setVisibility(8);
                    }
                    ViewGroup viewGroup6 = this.d;
                    if (viewGroup6 != null) {
                        viewGroup6.setVisibility(0);
                    }
                    CapsuleProgressView capsuleProgressView7 = this.e;
                    if (capsuleProgressView7 != null) {
                        capsuleProgressView7.o();
                    }
                    CapsuleProgressView capsuleProgressView8 = this.e;
                    if (capsuleProgressView8 != null) {
                        capsuleProgressView8.setCancelBntShowOrHide(true);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public final CapsuleStatus getViewStatus() {
        return this.b;
    }

    public final void setIsContainCapsuleBtn(boolean z) {
        this.f14821a = z;
    }

    public final void setOnCapsuleClickListener(g03 g03) {
        this.f = g03;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CapsuleView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.CapsuleStatus r2 = com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.CapsuleStatus.STATUS_GONE
            r1.b = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
