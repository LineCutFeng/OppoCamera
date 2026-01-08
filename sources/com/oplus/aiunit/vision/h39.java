package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder.GifSynthesisPlayOrderUIController$initTabView$1;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GifSynthesisPlayOrderUIController.kt */
/* loaded from: classes10.dex */
public final class h39 extends pe6 {
    public GifSynthesisPlayOrderUIController$initTabView$1 A;
    public int B;
    public GifSynthesisViewModel C;

    /* compiled from: GifSynthesisPlayOrderUIController.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4900a;

        static {
            int[] iArr = new int[PlayOrder.values().length];
            try {
                iArr[PlayOrder.ORDER_POSITIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayOrder.ORDER_REVERSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayOrder.ORDER_FETCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4900a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h39(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.b = CollectionsKt.listOf(Integer.valueOf(R$id.ratio_horizontal_list));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_gif_synthesis_preview_play_order;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_gif_synthesis_ratio_toolbar_landscape;
        }
        return R$layout.picture3d_gif_synthesis_ratio_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.pe6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.zd6 r0 = r7.p
            com.oplus.gallery.photoeditor.base.PhotoEditorView r1 = r0.c
            r2 = 1
            r1.Y = r2
            r1.t()
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.g39
            r3 = 0
            if (r1 == 0) goto L_0x0012
            com.oplus.aiunit.vision.g39 r0 = (com.oplus.aiunit.vision.g39) r0
            goto L_0x0013
        L_0x0012:
            r0 = r3
        L_0x0013:
            if (r0 == 0) goto L_0x0018
            com.oplus.aiunit.vision.r86 r0 = r0.b
            goto L_0x0019
        L_0x0018:
            r0 = r3
        L_0x0019:
            if (r0 == 0) goto L_0x0024
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager r0 = r0.H
            if (r0 == 0) goto L_0x0024
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r0 = r0.b()
            goto L_0x0025
        L_0x0024:
            r0 = r3
        L_0x0025:
            r7.C = r0
            com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout r0 = r7.g
            int r1 = com.oplus.gallery.photoeditor.R$id.ratio_horizontal_list
            android.view.View r0 = r0.findViewById(r1)
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r0 = (com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView) r0
            r7.o = r0
            r1 = 0
            if (r0 == 0) goto L_0x0039
            r0.setOverScrollEnable(r1)
        L_0x0039:
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r0 = r7.o
            if (r0 == 0) goto L_0x0042
            r4 = 1082130432(0x40800000, float:4.0)
            r0.setHorizontalFlingFriction(r4)
        L_0x0042:
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r0 = r7.o
            if (r0 == 0) goto L_0x0048
            r0.s = r2
        L_0x0048:
            int r0 = com.oplus.gallery.photoeditor.R$array.picture_gif_synthesis_play_order_id_array
            int r4 = com.oplus.gallery.photoeditor.R$array.picture_gif_synthesis_play_order_icon_array
            int r5 = com.oplus.gallery.photoeditor.R$array.picture_gif_synthesis_play_order_text_array
            android.content.Context r6 = r7.c
            java.util.ArrayList r0 = com.oplus.aiunit.vision.kw6.o(r6, r0, r4, r5)
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder.GifSynthesisPlayOrderUIController$initTabView$1 r4 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder.GifSynthesisPlayOrderUIController$initTabView$1
            r4.<init>(r6, r0)
            r7.A = r4
            com.oplus.aiunit.vision.k39 r0 = new com.oplus.aiunit.vision.k39
            r0.<init>(r7)
            r4.f = r0
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r0 = r7.C
            if (r0 == 0) goto L_0x0069
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder r0 = r0.d
            goto L_0x006a
        L_0x0069:
            r0 = r3
        L_0x006a:
            if (r0 != 0) goto L_0x006e
            r0 = -1
            goto L_0x0076
        L_0x006e:
            int[] r4 = com.oplus.aiunit.vision.h39.a.f4900a
            int r0 = r0.ordinal()
            r0 = r4[r0]
        L_0x0076:
            if (r0 == r2) goto L_0x0081
            r4 = 2
            if (r0 == r4) goto L_0x0082
            r2 = 3
            if (r0 == r2) goto L_0x007f
            goto L_0x0081
        L_0x007f:
            r2 = r4
            goto L_0x0082
        L_0x0081:
            r2 = r1
        L_0x0082:
            r7.B = r2
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r1)
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r2 = r7.o
            if (r2 == 0) goto L_0x0092
            r2.smoothScrollToPosition(r0)
            r2.setKeepFocusItemPosition(r0)
        L_0x0092:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder.GifSynthesisPlayOrderUIController$initTabView$1 r0 = r7.A
            java.lang.String r2 = "menuAdapter"
            if (r0 != 0) goto L_0x009c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L_0x009c:
            int r4 = r7.B
            r0.L(r4)
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder.GifSynthesisPlayOrderUIController$initTabView$1 r0 = r7.A
            if (r0 != 0) goto L_0x00a9
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L_0x00a9:
            r0.l = r1
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r0 = r7.o
            if (r0 != 0) goto L_0x00b0
            goto L_0x00bc
        L_0x00b0:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder.GifSynthesisPlayOrderUIController$initTabView$1 r7 = r7.A
            if (r7 != 0) goto L_0x00b8
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L_0x00b9
        L_0x00b8:
            r3 = r7
        L_0x00b9:
            r0.setAdapter(r3)
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h39.e0():void");
    }
}
