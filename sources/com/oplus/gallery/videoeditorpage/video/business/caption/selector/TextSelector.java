package com.oplus.gallery.videoeditorpage.video.business.caption.selector;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.m03;
import com.oplus.aiunit.vision.tvl;
import com.oplus.aiunit.vision.vxl;
import com.oplus.aiunit.vision.yfj;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.TextDecorationAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecoration;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.LinearSpacingItemDecoration;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextSelector.kt */
/* loaded from: classes11.dex */
public final class TextSelector extends tvl {
    public TextDecorationAdapter f;

    /* compiled from: TextSelector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/selector/TextSelector$EqualWidthLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public static final class EqualWidthLinearLayoutManager extends LinearLayoutManager {

        /* renamed from: a  reason: collision with root package name */
        public final int f15724a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public EqualWidthLinearLayoutManager(Context context, int i) {
            super(context, 0, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.f15724a = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
            ViewGroup.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            super.onMeasure(recycler, state, i, i2);
            int size = (((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()) - ((getItemCount() - 1) * this.f15724a)) / getItemCount();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != null) {
                    layoutParams = childAt.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    layoutParams.width = size;
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TextSelector(PageType pageType) {
        super(pageType);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    @Override // com.oplus.aiunit.vision.tvl, com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar.a
    public final void b(ProgressSeekbar progressSeekbar, float f, boolean z) {
        m03 m03;
        Intrinsics.checkNotNullParameter(progressSeekbar, "seekBar");
        int progressId = progressSeekbar.getProgressId();
        TextEffectsType textEffectsType = TextEffectsType.TRANSPARENT;
        if (progressId == textEffectsType.getProgressId() && (m03 = this.c) != null) {
            m03.p(this.f7342a, textEffectsType, f);
        }
    }

    @Override // com.oplus.aiunit.vision.tvl, com.oplus.aiunit.vision.mv1
    public final void e() {
        TextDecorationAdapter textDecorationAdapter = this.f;
        if (textDecorationAdapter != null) {
            textDecorationAdapter.d = null;
            textDecorationAdapter.e = null;
            textDecorationAdapter.c.clear();
        }
        this.f = null;
        super.e();
    }

    @Override // com.oplus.aiunit.vision.tvl, com.oplus.aiunit.vision.mv1
    public final void g() {
        LinearLayout linearLayout;
        super.g();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            RecyclerView recyclerView = new RecyclerView(viewGroup.getContext());
            int dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_item_caption_decoration_spacing);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.setLayoutManager(new EqualWidthLinearLayoutManager(context, dimensionPixelSize));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            Context context2 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (!yfj.v(context2)) {
                int dimensionPixelSize2 = recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_caption_decoration_padding_start);
                recyclerView.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            }
            layoutParams.setMargins(0, recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_caption_decoration_margin_top), 0, 0);
            recyclerView.setLayoutParams(layoutParams);
            recyclerView.setClipChildren(false);
            recyclerView.setClipToPadding(false);
            recyclerView.addItemDecoration(new LinearSpacingItemDecoration(dimensionPixelSize));
            TextDecorationAdapter textDecorationAdapter = new TextDecorationAdapter(recyclerView);
            textDecorationAdapter.A(CollectionsKt.listOf((Object[]) new TextDecorationItem[]{new TextDecorationItem(TextDecoration.BOLD, R$drawable.videoeditor_caption_item_decoration_bold_selector, false, 4, null), new TextDecorationItem(TextDecoration.ITALIC, R$drawable.videoeditor_caption_item_decoration_italic_selector, false, 4, null), new TextDecorationItem(TextDecoration.UNDERLINE, R$drawable.videoeditor_caption_item_decoration_underline_selector, false, 4, null), new TextDecorationItem(TextDecoration.LINE_THROUGH, R$drawable.videoeditor_caption_item_decoration_line_through_selector, false, 4, null)}));
            textDecorationAdapter.e = new vxl(this);
            this.f = textDecorationAdapter;
            recyclerView.setAdapter(textDecorationAdapter);
            Intrinsics.checkNotNullParameter(recyclerView, "subview");
            ViewGroup viewGroup2 = this.b;
            if (viewGroup2 != null && (linearLayout = (LinearLayout) viewGroup2.findViewById(R$id.text_effects_linearlayout_container)) != null) {
                linearLayout.addView(recyclerView);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tvl
    public final List<TextEffectsType> i() {
        return CollectionsKt.listOf(TextEffectsType.TRANSPARENT);
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void f() {
    }
}
