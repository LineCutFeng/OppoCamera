package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.aiunit.vision.ydn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class zn6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13065a;
    public final /* synthetic */ View.OnClickListener b;
    public final /* synthetic */ c c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zn6(View.OnClickListener onClickListener, c cVar, Object obj, int i) {
        this.f13065a = i;
        this.b = onClickListener;
        this.c = cVar;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ydn.a aVar;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = this.f13065a;
        int i12 = 1;
        Object obj = this.d;
        c cVar = this.c;
        View.OnClickListener onClickListener = this.b;
        switch (i11) {
            case 0:
                ao6 ao6 = (ao6) onClickListener;
                BaseActivity baseActivity = (BaseActivity) cVar;
                AppUiResponder.b bVar = (AppUiResponder.b) obj;
                ao6.getClass();
                if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                    kg8.e("EditorPhotoUIController", "adaptMenuView, UI controller has been destroyed, cancel perform post runnable", null);
                    return;
                }
                boolean t = kw6.t(bVar);
                if (ao6.Z != null) {
                    int intValue = bVar.f14055a.f14056a.intValue();
                    int dimensionPixelOffset = baseActivity.getResources().getDimensionPixelOffset(R$dimen.video_editor_titlebar_height);
                    if (t) {
                        intValue = (bVar.b.f14056a.intValue() - dimensionPixelOffset) - baseActivity.i1(false);
                    }
                    int q = ogj.q(intValue);
                    if (q < 540) {
                        aVar = ydn.a.T0;
                    } else if (q < 840) {
                        aVar = ydn.a.T1;
                    } else {
                        aVar = ydn.a.T2;
                    }
                    if (aVar != ydn.a.T0) {
                        i7 = 48;
                    } else {
                        i7 = 0;
                    }
                    int a2 = ogj.a(ydn.h(aVar, q, i7));
                    if (t) {
                        i12 = 16;
                        i8 = a2;
                        i10 = 0;
                        i9 = -2;
                    } else {
                        i9 = a2;
                        i8 = -2;
                        i10 = 1;
                    }
                    ao6.Z.setGravity(i12);
                    ao6.Z.setOrientation(i10);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ao6.Z.getLayoutParams();
                    layoutParams.width = i9;
                    layoutParams.height = i8;
                    ao6.Z.setLayoutParams(layoutParams);
                }
                if (ao6.a0 == null) {
                    ao6.a0 = (LinearLayout) ao6.e.findViewById(R$id.action_button_view_group);
                }
                if (ao6.a0 != null) {
                    int dimensionPixelOffset2 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.memories_editor_photo_sub_bar_start_end_padding_border);
                    int dimensionPixelOffset3 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.memories_editor_photo_sub_bar_bottom_padding_photo_list);
                    if (t) {
                        i3 = -2;
                        i2 = -1;
                        i4 = dimensionPixelOffset2;
                        i5 = dimensionPixelOffset3;
                        i6 = i4;
                        dimensionPixelOffset2 = 0;
                    } else {
                        i2 = -2;
                        i3 = -1;
                        i5 = dimensionPixelOffset2;
                        i4 = dimensionPixelOffset3;
                        i6 = 0;
                    }
                    ao6.a0.setPadding(dimensionPixelOffset2, i6, i5, i4);
                    ao6.a0.setOrientation(t ? 1 : 0);
                    ao6.a0.getLayoutParams().width = i3;
                    ao6.a0.getLayoutParams().height = i2;
                    ao6.a0.requestLayout();
                }
                if (ao6.U != null) {
                    int dimensionPixelOffset4 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.memories_editor_photo_list_padding);
                    if (t) {
                        i = dimensionPixelOffset4;
                        dimensionPixelOffset4 = 0;
                    } else {
                        i = 0;
                    }
                    ao6.U.setPadding(dimensionPixelOffset4, i, dimensionPixelOffset4, i);
                    ao6.U.setClipToPadding(false);
                    Intrinsics.checkNotNullParameter(bVar, "config");
                    boolean t2 = kw6.t(bVar);
                    ao6.U.setOrientation(kw6.t(bVar) ? 1 : 0);
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ao6.U.getLayoutManager();
                    if (linearLayoutManager != null && linearLayoutManager.getOrientation() != t2) {
                        linearLayoutManager.setOrientation(t2 ? 1 : 0);
                        return;
                    }
                    return;
                }
                return;
            default:
                EditorActivity editorActivity = (EditorActivity) onClickListener;
                pq6 pq6 = (pq6) cVar;
                int i13 = EditorActivity.p0;
                editorActivity.getClass();
                pq6.n = (Bitmap) obj;
                editorActivity.F.getEditorStateManager().a(pq6);
                editorActivity.x0(1);
                return;
        }
    }
}
