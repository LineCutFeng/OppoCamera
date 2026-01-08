package com.coui.appcompat.card;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.card.BaseCardInstructionAdapter;
import com.oplus.aiunit.vision.z63;
import com.oplus.anim.EffectiveAnimationView;
import com.support.card.R$dimen;
import com.support.card.R$id;
import com.support.card.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CardInstructionDescriptionAdapter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u000e2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\r\u000e\u000fB\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter;", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder;", "()V", "displayInfos", "", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "AnimViewGroup", "Companion", "DescriptionHolder", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CardInstructionDescriptionAdapter extends BaseCardInstructionAdapter<DescriptionHolder> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: CardInstructionDescriptionAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¨\u0006\n"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$Companion;", "", "()V", "getAnimViewLayoutParam", "Landroid/widget/LinearLayout$LayoutParams;", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "width", "", "height", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final LinearLayout.LayoutParams getAnimViewLayoutParam(ViewGroup.LayoutParams layoutParams, int i, int i2) {
            LinearLayout.LayoutParams layoutParams2;
            if (layoutParams == null || !(layoutParams instanceof LinearLayout.LayoutParams)) {
                layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            } else {
                layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            }
            layoutParams2.gravity = 1;
            if (i > 0 && i2 > 0) {
                layoutParams2.height = i2;
                layoutParams2.width = i;
            }
            return layoutParams2;
        }

        public static /* synthetic */ LinearLayout.LayoutParams getAnimViewLayoutParam$default(Companion companion, ViewGroup.LayoutParams layoutParams, int i, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = 0;
            }
            return companion.getAnimViewLayoutParam(layoutParams, i, i2);
        }

        private Companion() {
        }
    }

    /* compiled from: CardInstructionDescriptionAdapter.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0016H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder;", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter$BaseHolder;", "itemView", "Landroid/view/View;", "adapter", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "(Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter;Landroid/view/View;Lcom/coui/appcompat/card/BaseCardInstructionAdapter;)V", "animContainer", "Landroid/widget/LinearLayout;", "scrollViewContainer", "Lcom/coui/appcompat/card/COUIMutableSizeScrollView;", "summary", "Landroid/widget/TextView;", "summaryContainer", "title", "bind", "", "displayInfo", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "bindAnimDisplayInfo", "Lcom/coui/appcompat/card/AnimDisplayInfo;", "bindImageDisplayInfo", "Lcom/coui/appcompat/card/ImageDisplayInfo;", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardInstructionDescriptionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,254:1\n252#2:255\n*S KotlinDebug\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$DescriptionHolder\n*L\n87#1:255\n*E\n"})
    /* loaded from: classes5.dex */
    public final class DescriptionHolder extends BaseCardInstructionAdapter.BaseHolder {
        private final LinearLayout animContainer;
        private final COUIMutableSizeScrollView scrollViewContainer;
        private final TextView summary;
        private final LinearLayout summaryContainer;
        final /* synthetic */ CardInstructionDescriptionAdapter this$0;
        private final TextView title;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public DescriptionHolder(CardInstructionDescriptionAdapter cardInstructionDescriptionAdapter, View view, BaseCardInstructionAdapter<?> baseCardInstructionAdapter) {
            super(view, baseCardInstructionAdapter);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(baseCardInstructionAdapter, "adapter");
            this.this$0 = cardInstructionDescriptionAdapter;
            View findViewById = view.findViewById(R$id.anim_container);
            Intrinsics.checkNotNullExpressionValue(findViewById, "itemView.findViewById(R.id.anim_container)");
            this.animContainer = (LinearLayout) findViewById;
            View findViewById2 = view.findViewById(R$id.title);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "itemView.findViewById(R.id.title)");
            this.title = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R$id.summary);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "itemView.findViewById(R.id.summary)");
            this.summary = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R$id.summary_container);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "itemView.findViewById(R.id.summary_container)");
            this.summaryContainer = (LinearLayout) findViewById4;
            View findViewById5 = view.findViewById(R$id.content_container);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "itemView.findViewById(R.id.content_container)");
            this.scrollViewContainer = (COUIMutableSizeScrollView) findViewById5;
        }

        private final void bindAnimDisplayInfo(AnimDisplayInfo animDisplayInfo) {
            int dimensionPixelSize = this.animContainer.getContext().getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_divider_width);
            if (!(!animDisplayInfo.getAnimAssets().isEmpty()) || !(!animDisplayInfo.getAnimResources().isEmpty())) {
                if (animDisplayInfo.getAnimTitles().size() > 0) {
                    if (animDisplayInfo.getAnimResources().size() + animDisplayInfo.getAnimAssets().size() != animDisplayInfo.getAnimTitles().size()) {
                        throw new IllegalArgumentException("the image count must equals to the animTitle count");
                    }
                }
                int size = animDisplayInfo.getAnimResources().size();
                for (int i = 0; i < size; i++) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                    AnimViewGroup animViewGroup = new AnimViewGroup(context);
                    animViewGroup.bind(animDisplayInfo, i);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                    layoutParams.weight = 1.0f;
                    if (this.animContainer.getChildCount() != 0) {
                        layoutParams.setMarginStart(dimensionPixelSize);
                    }
                    animViewGroup.getRootView().setLayoutParams(layoutParams);
                    this.animContainer.addView(animViewGroup.getRootView());
                }
                int size2 = animDisplayInfo.getAnimAssets().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
                    AnimViewGroup animViewGroup2 = new AnimViewGroup(context2);
                    animViewGroup2.bind(animDisplayInfo, i2);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
                    layoutParams2.weight = 1.0f;
                    if (this.animContainer.getChildCount() != 0) {
                        layoutParams2.setMarginStart(dimensionPixelSize);
                    }
                    animViewGroup2.getRootView().setLayoutParams(layoutParams2);
                    this.animContainer.addView(animViewGroup2.getRootView());
                }
                return;
            }
            throw new IllegalArgumentException("imageAssets and imageResources cannot be used at the same time. Please use only one at once.");
        }

        private final void bindImageDisplayInfo(ImageDisplayInfo imageDisplayInfo) {
            if (imageDisplayInfo.getAnimTitles().size() <= 0 || imageDisplayInfo.getImageResources().length == imageDisplayInfo.getAnimTitles().size()) {
                int dimensionPixelSize = this.animContainer.getContext().getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_divider_width);
                int length = imageDisplayInfo.getImageResources().length;
                for (int i = 0; i < length; i++) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                    AnimViewGroup animViewGroup = new AnimViewGroup(context);
                    animViewGroup.bind(imageDisplayInfo, i);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                    layoutParams.weight = 1.0f;
                    if (this.animContainer.getChildCount() != 0) {
                        layoutParams.setMarginStart(dimensionPixelSize);
                    }
                    animViewGroup.getRootView().setLayoutParams(layoutParams);
                    this.animContainer.addView(animViewGroup.getRootView());
                }
                return;
            }
            throw new IllegalArgumentException("the anim count must equals to the animTitle count");
        }

        @Override // com.coui.appcompat.card.BaseCardInstructionAdapter.BaseHolder
        public void bind(BaseDisplayInfo baseDisplayInfo) {
            boolean z;
            int i;
            Intrinsics.checkNotNullParameter(baseDisplayInfo, "displayInfo");
            BaseCardInstructionAdapter.Companion companion = BaseCardInstructionAdapter.Companion;
            companion.updateContentAndVisibility(this.title, baseDisplayInfo.getTitle());
            companion.updateContentAndVisibility(this.summary, baseDisplayInfo.getSummary(), this.summaryContainer);
            if (this.title.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                COUIMutableSizeScrollView cOUIMutableSizeScrollView = this.scrollViewContainer;
                cOUIMutableSizeScrollView.setMaxHeight(cOUIMutableSizeScrollView.getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_content_height_complete));
                i = R$dimen.coui_component_card_instruction_summary_margin_top_small;
            } else {
                COUIMutableSizeScrollView cOUIMutableSizeScrollView2 = this.scrollViewContainer;
                cOUIMutableSizeScrollView2.setMaxHeight(cOUIMutableSizeScrollView2.getResources().getDimensionPixelSize(R$dimen.coui_component_card_instruction_content_height_part));
                i = R$dimen.coui_component_card_instruction_summary_margin_top_large;
            }
            LinearLayout linearLayout = this.summaryContainer;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = CardInstructionDescriptionAdapterKt.access$getDimenPx(this.summaryContainer, i);
            linearLayout.setLayoutParams(layoutParams2);
            if (baseDisplayInfo instanceof AnimDisplayInfo) {
                bindAnimDisplayInfo((AnimDisplayInfo) baseDisplayInfo);
            } else if (baseDisplayInfo instanceof ImageDisplayInfo) {
                bindImageDisplayInfo((ImageDisplayInfo) baseDisplayInfo);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CardInstructionDescriptionAdapter(List<BaseDisplayInfo> list) {
        super(list);
        Intrinsics.checkNotNullParameter(list, "displayInfos");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DescriptionHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.coui_component_card_instruction_description_page, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "from(parent.context)\n   …      false\n            )");
        return new DescriptionHolder(this, inflate, this);
    }

    public CardInstructionDescriptionAdapter() {
        this(new ArrayList());
    }

    /* compiled from: CardInstructionDescriptionAdapter.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0017R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionDescriptionAdapter$AnimViewGroup;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "animTitle", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getAnimTitle", "()Landroid/widget/TextView;", "animView", "Lcom/oplus/anim/EffectiveAnimationView;", "getAnimView", "()Lcom/oplus/anim/EffectiveAnimationView;", "rootView", "Landroid/widget/LinearLayout;", "getRootView", "()Landroid/widget/LinearLayout;", "bind", "", "displayInfo", "Lcom/coui/appcompat/card/AnimDisplayInfo;", "index", "", "Lcom/coui/appcompat/card/ImageDisplayInfo;", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardInstructionDescriptionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$AnimViewGroup\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,254:1\n254#2,2:255\n254#2,2:257\n*S KotlinDebug\n*F\n+ 1 CardInstructionDescriptionAdapter.kt\ncom/coui/appcompat/card/CardInstructionDescriptionAdapter$AnimViewGroup\n*L\n195#1:255,2\n212#1:257,2\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class AnimViewGroup {
        private final TextView animTitle;
        private final EffectiveAnimationView animView;
        private final LinearLayout rootView;

        public AnimViewGroup(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            View inflate = View.inflate(context, R$layout.coui_component_card_instruction_anim, null);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) inflate;
            this.rootView = linearLayout;
            this.animView = (EffectiveAnimationView) linearLayout.findViewById(R$id.anim_view);
            this.animTitle = (TextView) linearLayout.findViewById(R$id.anim_title);
        }

        public final void bind(ImageDisplayInfo imageDisplayInfo, int i) {
            Intrinsics.checkNotNullParameter(imageDisplayInfo, "displayInfo");
            if (imageDisplayInfo.getAnimTitles().size() > 0) {
                TextView textView = this.animTitle;
                Intrinsics.checkNotNullExpressionValue(textView, "animTitle");
                textView.setVisibility(0);
                this.animTitle.setText(imageDisplayInfo.getAnimTitles().get(i));
            }
            this.animView.setImageResource(imageDisplayInfo.getImageResources()[i].intValue());
            EffectiveAnimationView effectiveAnimationView = this.animView;
            effectiveAnimationView.setLayoutParams(CardInstructionDescriptionAdapter.Companion.getAnimViewLayoutParam(effectiveAnimationView.getLayoutParams(), imageDisplayInfo.getAnimWidth(), imageDisplayInfo.getAnimHeight()));
        }

        public final TextView getAnimTitle() {
            return this.animTitle;
        }

        public final EffectiveAnimationView getAnimView() {
            return this.animView;
        }

        public final LinearLayout getRootView() {
            return this.rootView;
        }

        public final void bind(AnimDisplayInfo animDisplayInfo, int i) {
            Intrinsics.checkNotNullParameter(animDisplayInfo, "displayInfo");
            if (animDisplayInfo.getAnimTitles().size() > 0) {
                this.animTitle.setText(animDisplayInfo.getAnimTitles().get(i));
            } else {
                TextView textView = this.animTitle;
                Intrinsics.checkNotNullExpressionValue(textView, "animTitle");
                textView.setVisibility(8);
            }
            if (animDisplayInfo.getAnimResources().size() > 0) {
                this.animView.setAnimation(animDisplayInfo.getAnimResources().get(i).intValue());
                EffectiveAnimationView effectiveAnimationView = this.animView;
                effectiveAnimationView.setLayoutParams(CardInstructionDescriptionAdapter.Companion.getAnimViewLayoutParam(effectiveAnimationView.getLayoutParams(), animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight()));
                return;
            }
            this.animView.setAnimation(animDisplayInfo.getAnimAssets().get(i));
            EffectiveAnimationView effectiveAnimationView2 = this.animView;
            effectiveAnimationView2.setLayoutParams(CardInstructionDescriptionAdapter.Companion.getAnimViewLayoutParam(effectiveAnimationView2.getLayoutParams(), animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight()));
        }
    }
}
