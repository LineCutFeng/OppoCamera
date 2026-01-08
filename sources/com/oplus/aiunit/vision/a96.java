package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditingLayoutUtil.kt */
/* loaded from: classes10.dex */
public final class a96 {
    @JvmStatic
    public static final void a(ViewGroup viewGroup, EditorLinearListView editorLinearListView, AppUiResponder.b bVar) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (viewGroup != null) {
            Lazy lazy = kw6.f6492a;
            Intrinsics.checkNotNullParameter(bVar, "config");
            boolean t = kw6.t(bVar);
            boolean t2 = kw6.t(bVar);
            if (editorLinearListView != null) {
                if (t2 || viewGroup.getPaddingLeft() > 0) {
                    i2 = 0;
                } else {
                    i2 = editorLinearListView.getResources().getDimensionPixelOffset(R$dimen.picture3d_list_common_padding_horizontal);
                }
                RecyclerView.LayoutManager layoutManager = editorLinearListView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if (((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() == 0) {
                    editorLinearListView.scrollToPosition(0);
                }
                editorLinearListView.setPadding(i2, 0, i2, 0);
                editorLinearListView.setOrientation(t ? 1 : 0);
                if (editorLinearListView.g) {
                    editorLinearListView.n = 0;
                    if (editorLinearListView.r != -1) {
                        editorLinearListView.post(new ef8(editorLinearListView, 2));
                    }
                }
            }
            Intrinsics.checkNotNullParameter(bVar, "config");
            boolean t3 = kw6.t(bVar);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R$id.toolbar_layout);
            if (viewGroup2 instanceof RelativeLayout) {
                RelativeLayout relativeLayout = (RelativeLayout) viewGroup2;
                if (t3) {
                    i = 5;
                } else {
                    i = 80;
                }
                relativeLayout.setGravity(i);
            }
        }
    }

    @JvmStatic
    public static final void b(ViewGroup viewGroup, EditorLinearListView editorLinearListView, RuleScrollerView ruleScrollerView, AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        a(viewGroup, editorLinearListView, bVar);
        Lazy lazy = kw6.f6492a;
        Intrinsics.checkNotNullParameter(bVar, "config");
        boolean t = kw6.t(bVar);
        if (ruleScrollerView != null) {
            ruleScrollerView.setOrientation(t ? 1 : 0);
        }
    }
}
