package com.oplus.aiunit.vision;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.cc6;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.beauty.EditorAiIDPhotoBeautyUIController$initAdapter$1;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAiIDPhotoBeautyUIController.kt */
/* loaded from: classes10.dex */
public final class dc6 implements BaseRecyclerAdapter.a<sl6> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cc6 f3193a;

    public dc6(cc6 cc6) {
        this.f3193a = cc6;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, sl6 sl6) {
        sl6 sl62 = sl6;
        cc6 cc6 = this.f3193a;
        if (cc6.n != null) {
            sl62.setCenterText("");
            EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$1 = cc6.E;
            if (editorAiIDPhotoBeautyUIController$initAdapter$1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
                editorAiIDPhotoBeautyUIController$initAdapter$1 = null;
            }
            editorAiIDPhotoBeautyUIController$initAdapter$1.Q(i);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final /* bridge */ /* synthetic */ void J(View view, int i, sl6 sl6) {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        boolean z;
        sl6 sl62 = sl6;
        if (view != null) {
            cc6 cc6 = this.f3193a;
            cc6.E0(i, sl62, (BeautyEntry) cc6.B.get(Integer.valueOf(view.getId())));
            if (cc6.U == 2) {
                if (sl62 == null || !(!sl62.isDisableStyle())) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    int viewId = sl62.getViewId();
                    LinkedHashMap linkedHashMap = cc6.B;
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            int intValue = ((Number) entry.getKey()).intValue();
                            BeautyEntry beautyEntry = (BeautyEntry) entry.getValue();
                            if (!(intValue != viewId || beautyEntry == null || (r1 = beautyEntry.g) == null)) {
                                break;
                            }
                        }
                    }
                    String str = "";
                    if (!Intrinsics.areEqual(str, "")) {
                        SuitableSizeTextView suitableSizeTextView = cc6.W;
                        if (suitableSizeTextView != null) {
                            cc6.i.removeView(suitableSizeTextView);
                        }
                        View inflate = cc6.e.inflate(R$layout.picture3d_editor_beauty_ecffect_top_tip_layout, (ViewGroup) cc6.i, false);
                        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.ui.SuitableSizeTextView");
                        SuitableSizeTextView suitableSizeTextView2 = (SuitableSizeTextView) inflate;
                        cc6.W = suitableSizeTextView2;
                        if (suitableSizeTextView2 != null) {
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams.topMargin = cc6.c.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_aiidphoto_top_tip_layout_margin_Top);
                            layoutParams.addRule(10);
                            layoutParams.addRule(14);
                            suitableSizeTextView2.setLayoutParams(layoutParams);
                            suitableSizeTextView2.setText(str);
                        } else {
                            suitableSizeTextView2 = null;
                        }
                        cc6.i.addView(suitableSizeTextView2);
                        ld6.d(suitableSizeTextView2, true, 300, null);
                        Handler handler = cc6.X;
                        cc6.c cVar = cc6.Y;
                        handler.removeCallbacks(cVar);
                        handler.postDelayed(cVar, 3000);
                    }
                }
            }
        }
    }
}
