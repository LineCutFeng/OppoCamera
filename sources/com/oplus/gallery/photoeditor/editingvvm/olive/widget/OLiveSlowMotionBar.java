package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.RangeBarView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveSlowMotionBar.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSlowMotionBar;", "Landroid/widget/FrameLayout;", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/RangeBarView$a;", "listener", "", "setSlowMotionPositionListener", "", "isVisible", "setMaskViewVisible", "", "alpha", "setSlowMotionViewAlpha", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOLiveSlowMotionBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveSlowMotionBar.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSlowMotionBar\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,150:1\n262#2,2:151\n*S KotlinDebug\n*F\n+ 1 OLiveSlowMotionBar.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSlowMotionBar\n*L\n140#1:151,2\n*E\n"})
/* loaded from: classes10.dex */
public final class OLiveSlowMotionBar extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final RangeBarView f14904a;
    public final OLiveMaskView b;

    /* compiled from: OLiveSlowMotionBar.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14905a;

        static {
            int[] iArr = new int[OLiveSlowMotionState.values().length];
            try {
                iArr[OLiveSlowMotionState.OPENING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OLiveSlowMotionState.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OLiveSlowMotionState.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14905a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveSlowMotionBar(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setMaskViewVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.b.setVisibility(i);
    }

    public final void setSlowMotionPositionListener(RangeBarView.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.f14904a.setSelectedAreaListener(aVar);
    }

    public final void setSlowMotionViewAlpha(float f) {
        this.f14904a.setAlpha(f);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveSlowMotionBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveSlowMotionBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OLiveSlowMotionBar(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r3 = com.oplus.gallery.photoeditor.R$layout.olive_edit_slow_motion_bar_layout
            r4 = 1
            android.view.View r2 = r2.inflate(r3, r1, r4)
            int r3 = com.oplus.gallery.photoeditor.R$id.olive_edit_id_range_bar
            android.view.View r3 = r2.findViewById(r3)
            java.lang.String r4 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.RangeBarView r3 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.RangeBarView) r3
            r1.f14904a = r3
            int r3 = com.oplus.gallery.photoeditor.R$id.olive_edit_slow_motion_mask
            android.view.View r2 = r2.findViewById(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveMaskView r2 = (com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveMaskView) r2
            r1.b = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSlowMotionBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
