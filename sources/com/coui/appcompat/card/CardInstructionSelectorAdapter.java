package com.coui.appcompat.card;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.card.BaseCardInstructionAdapter;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.a73;
import com.oplus.aiunit.vision.z63;
import com.oplus.anim.EffectiveAnimationView;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.card.R$id;
import com.support.card.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CardInstructionSelectorAdapter.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001a\u001bB\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\tH\u0007R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionSelectorAdapter;", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "Lcom/coui/appcompat/card/CardInstructionSelectorAdapter$SelectorHolder;", "()V", "displayInfos", "", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "(Ljava/util/List;)V", "lastSelectedIndex", "", "onSelectedCardChangedListener", "Lcom/coui/appcompat/card/COUICardInstructionPreference$OnItemSelectedListener;", "getOnSelectedCardChangedListener", "()Lcom/coui/appcompat/card/COUICardInstructionPreference$OnItemSelectedListener;", "setOnSelectedCardChangedListener", "(Lcom/coui/appcompat/card/COUICardInstructionPreference$OnItemSelectedListener;)V", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setSelectedIndex", "index", "Selector", "SelectorHolder", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CardInstructionSelectorAdapter extends BaseCardInstructionAdapter<SelectorHolder> {
    private int lastSelectedIndex;
    private COUICardInstructionPreference.OnItemSelectedListener onSelectedCardChangedListener;

    /* compiled from: CardInstructionSelectorAdapter.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionSelectorAdapter$Selector;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "animView", "Lcom/oplus/anim/EffectiveAnimationView;", "getAnimView", "()Lcom/oplus/anim/EffectiveAnimationView;", "radio", "Landroid/widget/RadioButton;", "getRadio", "()Landroid/widget/RadioButton;", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setAnimViewSize", "", "width", "", "height", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Selector {
        private final EffectiveAnimationView animView;
        private final RadioButton radio;
        private final View rootView;
        private final TextView title;

        public Selector(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            View inflate = View.inflate(context, R$layout.coui_component_card_instruction_selector, null);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(\n            con…_selector, null\n        )");
            this.rootView = inflate;
            View findViewById = inflate.findViewById(R$id.anim_view);
            Intrinsics.checkNotNullExpressionValue(findViewById, "rootView.findViewById(R.id.anim_view)");
            this.animView = (EffectiveAnimationView) findViewById;
            View findViewById2 = inflate.findViewById(R$id.title);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "rootView.findViewById(R.id.title)");
            this.title = (TextView) findViewById2;
            View findViewById3 = inflate.findViewById(R$id.radio);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "rootView.findViewById(R.id.radio)");
            this.radio = (RadioButton) findViewById3;
        }

        public final EffectiveAnimationView getAnimView() {
            return this.animView;
        }

        public final RadioButton getRadio() {
            return this.radio;
        }

        public final View getRootView() {
            return this.rootView;
        }

        public final TextView getTitle() {
            return this.title;
        }

        public final void setAnimViewSize(int i, int i2) {
            if (i > 0 && i2 > 0) {
                EffectiveAnimationView effectiveAnimationView = this.animView;
                ViewGroup.LayoutParams layoutParams = effectiveAnimationView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = i2;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = i;
                effectiveAnimationView.setLayoutParams(layoutParams2);
            }
        }
    }

    /* compiled from: CardInstructionSelectorAdapter.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\rH\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/coui/appcompat/card/CardInstructionSelectorAdapter$SelectorHolder;", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter$BaseHolder;", "itemView", "Landroid/view/View;", "adapter", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "(Lcom/coui/appcompat/card/CardInstructionSelectorAdapter;Landroid/view/View;Lcom/coui/appcompat/card/BaseCardInstructionAdapter;)V", "selectorContainer", "Landroid/widget/LinearLayout;", "selectorGroup", "", "Lcom/coui/appcompat/card/CardInstructionSelectorAdapter$Selector;", "bind", "", "displayInfo", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "bindAnimDisplayInfo", "Lcom/coui/appcompat/card/AnimDisplayInfo;", "bindImageDisplayInfo", "Lcom/coui/appcompat/card/ImageDisplayInfo;", "dealRadioGroupClickEvents", "setSelectedChoiceIndex", "index", "", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardInstructionSelectorAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardInstructionSelectorAdapter.kt\ncom/coui/appcompat/card/CardInstructionSelectorAdapter$SelectorHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1855#2,2:242\n766#2:244\n857#2,2:245\n1855#2,2:247\n*S KotlinDebug\n*F\n+ 1 CardInstructionSelectorAdapter.kt\ncom/coui/appcompat/card/CardInstructionSelectorAdapter$SelectorHolder\n*L\n105#1:242,2\n139#1:244\n139#1:245,2\n140#1:247,2\n*E\n"})
    /* loaded from: classes5.dex */
    public final class SelectorHolder extends BaseCardInstructionAdapter.BaseHolder {
        private final LinearLayout selectorContainer;
        private final List<Selector> selectorGroup = new ArrayList();
        final /* synthetic */ CardInstructionSelectorAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public SelectorHolder(CardInstructionSelectorAdapter cardInstructionSelectorAdapter, View view, BaseCardInstructionAdapter<?> baseCardInstructionAdapter) {
            super(view, baseCardInstructionAdapter);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(baseCardInstructionAdapter, "adapter");
            this.this$0 = cardInstructionSelectorAdapter;
            View findViewById = view.findViewById(R$id.container);
            Intrinsics.checkNotNullExpressionValue(findViewById, "itemView.findViewById(R.id.container)");
            this.selectorContainer = (LinearLayout) findViewById;
        }

        private final void bindAnimDisplayInfo(AnimDisplayInfo animDisplayInfo) {
            if (!(!animDisplayInfo.getAnimAssets().isEmpty()) || !(!animDisplayInfo.getAnimResources().isEmpty())) {
                if (animDisplayInfo.getAnimResources().size() + animDisplayInfo.getAnimAssets().size() == animDisplayInfo.getChoices().size()) {
                    int i = 0;
                    int i2 = 0;
                    for (Integer num : animDisplayInfo.getAnimResources()) {
                        int intValue = num.intValue();
                        Context context = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                        Selector selector = new Selector(context);
                        BaseCardInstructionAdapter.Companion.updateContentAndVisibility(selector.getTitle(), animDisplayInfo.getChoices().get(i2));
                        selector.getAnimView().setAnimation(intValue);
                        selector.setAnimViewSize(animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight());
                        this.selectorContainer.addView(selector.getRootView());
                        this.selectorGroup.add(selector);
                        i2++;
                    }
                    for (String str : animDisplayInfo.getAnimAssets()) {
                        Context context2 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
                        Selector selector2 = new Selector(context2);
                        BaseCardInstructionAdapter.Companion.updateContentAndVisibility(selector2.getTitle(), animDisplayInfo.getChoices().get(i));
                        selector2.getAnimView().setAnimation(str);
                        selector2.setAnimViewSize(animDisplayInfo.getAnimWidth(), animDisplayInfo.getAnimHeight());
                        this.selectorContainer.addView(selector2.getRootView());
                        this.selectorGroup.add(selector2);
                        i++;
                    }
                    return;
                }
                throw new IllegalArgumentException("the anim count must equal to the choice count");
            }
            throw new IllegalArgumentException("imageAssets and imageResources cannot be used at the same time. Please use only one at once.");
        }

        private final void bindImageDisplayInfo(ImageDisplayInfo imageDisplayInfo) {
            if (imageDisplayInfo.getImageResources().length == imageDisplayInfo.getChoices().size()) {
                Integer[] imageResources = imageDisplayInfo.getImageResources();
                int length = imageResources.length;
                for (int i = 0; i < length; i++) {
                    int intValue = imageResources[i].intValue();
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                    Selector selector = new Selector(context);
                    BaseCardInstructionAdapter.Companion.updateContentAndVisibility(selector.getTitle(), imageDisplayInfo.getChoices().get(i));
                    selector.getAnimView().setImageResource(intValue);
                    selector.setAnimViewSize(imageDisplayInfo.getAnimWidth(), imageDisplayInfo.getAnimHeight());
                    this.selectorContainer.addView(selector.getRootView());
                    this.selectorGroup.add(selector);
                }
                return;
            }
            throw new IllegalArgumentException("the image count must equal to the choice count");
        }

        private final void dealRadioGroupClickEvents() {
            CardInstructionSelectorAdapter cardInstructionSelectorAdapter = this.this$0;
            for (Selector selector : this.selectorGroup) {
                selector.getRootView().setOnClickListener(new a73(this, selector, cardInstructionSelectorAdapter));
            }
        }

        /* access modifiers changed from: private */
        public static final void dealRadioGroupClickEvents$lambda$1$lambda$0(SelectorHolder selectorHolder, Selector selector, CardInstructionSelectorAdapter cardInstructionSelectorAdapter, View view) {
            Intrinsics.checkNotNullParameter(selectorHolder, "this$0");
            Intrinsics.checkNotNullParameter(selector, "$selector");
            Intrinsics.checkNotNullParameter(cardInstructionSelectorAdapter, "this$1");
            int indexOf = selectorHolder.selectorGroup.indexOf(selector);
            if (indexOf != cardInstructionSelectorAdapter.lastSelectedIndex) {
                cardInstructionSelectorAdapter.lastSelectedIndex = indexOf;
                COUICardInstructionPreference.OnItemSelectedListener onSelectedCardChangedListener = cardInstructionSelectorAdapter.getOnSelectedCardChangedListener();
                if (onSelectedCardChangedListener != null) {
                    onSelectedCardChangedListener.onItemSelected(indexOf);
                }
            }
            selectorHolder.setSelectedChoiceIndex(indexOf);
        }

        @Override // com.coui.appcompat.card.BaseCardInstructionAdapter.BaseHolder
        public void bind(BaseDisplayInfo baseDisplayInfo) {
            Intrinsics.checkNotNullParameter(baseDisplayInfo, "displayInfo");
            this.selectorGroup.clear();
            this.selectorContainer.removeAllViews();
            if (baseDisplayInfo instanceof AnimDisplayInfo) {
                bindAnimDisplayInfo((AnimDisplayInfo) baseDisplayInfo);
            } else if (baseDisplayInfo instanceof ImageDisplayInfo) {
                bindImageDisplayInfo((ImageDisplayInfo) baseDisplayInfo);
            }
            dealRadioGroupClickEvents();
            setSelectedChoiceIndex(baseDisplayInfo.getSelectedIndex());
        }

        @SuppressLint({"PrivateResource"})
        public final void setSelectedChoiceIndex(int i) {
            if (i >= 0 && i < this.selectorGroup.size()) {
                Selector selector = this.selectorGroup.get(i);
                selector.getRadio().setChecked(true);
                selector.getTitle().setTextAppearance(R$style.couiTextAppearanceButton);
                selector.getTitle().setTextColor(COUIContextUtil.getAttrColor(this.itemView.getContext(), R$attr.couiColorPrimary));
                ArrayList<Selector> arrayList = new ArrayList();
                for (Object obj : this.selectorGroup) {
                    if (!Intrinsics.areEqual((Selector) obj, selector)) {
                        arrayList.add(obj);
                    }
                }
                for (Selector selector2 : arrayList) {
                    selector2.getRadio().setChecked(false);
                    selector2.getTitle().setTextAppearance(R$style.couiTextAppearanceBody);
                    selector2.getTitle().setTextColor(COUIContextUtil.getAttrColor(this.itemView.getContext(), R$attr.couiColorSecondNeutral));
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CardInstructionSelectorAdapter(List<BaseDisplayInfo> list) {
        super(list);
        Intrinsics.checkNotNullParameter(list, "displayInfos");
        this.lastSelectedIndex = -1;
    }

    public final COUICardInstructionPreference.OnItemSelectedListener getOnSelectedCardChangedListener() {
        return this.onSelectedCardChangedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SelectorHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.coui_component_card_instruction_selector_page, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "from(parent.context)\n   …      false\n            )");
        return new SelectorHolder(this, inflate, this);
    }

    public final void setOnSelectedCardChangedListener(COUICardInstructionPreference.OnItemSelectedListener onItemSelectedListener) {
        this.onSelectedCardChangedListener = onItemSelectedListener;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setSelectedIndex(int i) {
        this.lastSelectedIndex = i;
        notifyDataSetChanged();
    }

    public CardInstructionSelectorAdapter() {
        this(new ArrayList());
    }

    public void onBindViewHolder(SelectorHolder selectorHolder, int i) {
        Intrinsics.checkNotNullParameter(selectorHolder, "holder");
        super.onBindViewHolder((CardInstructionSelectorAdapter) selectorHolder, i);
        selectorHolder.setSelectedChoiceIndex(this.lastSelectedIndex);
    }
}
