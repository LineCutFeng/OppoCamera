package com.coui.appcompat.card;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.card.BaseCardInstructionAdapter.BaseHolder;
import com.oplus.aiunit.vision.j31;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: BaseCardInstructionAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\b&\u0018\u0000 \u0014*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002\u0013\u0014B\u0017\b\u0016\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007B\u0005¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\nH\u0016J\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0007R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "HOLDER", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter$BaseHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "displayInfos", "", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "(Ljava/util/List;)V", "()V", "pagerLastHeight", "", "getItemCount", "onBindViewHolder", "", "holder", "position", "(Lcom/coui/appcompat/card/BaseCardInstructionAdapter$BaseHolder;I)V", "updateDisplayInfos", "", "BaseHolder", "Companion", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class BaseCardInstructionAdapter<HOLDER extends BaseHolder> extends RecyclerView.Adapter<HOLDER> {
    public static final Companion Companion = new Companion(null);
    public static final String EMPTY_STRING;
    private final List<BaseDisplayInfo> displayInfos;
    private int pagerLastHeight;

    /* compiled from: BaseCardInstructionAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0006\u0010\r\u001a\u00020\nR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/coui/appcompat/card/BaseCardInstructionAdapter$BaseHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "adapter", "Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "(Landroid/view/View;Lcom/coui/appcompat/card/BaseCardInstructionAdapter;)V", "getAdapter", "()Lcom/coui/appcompat/card/BaseCardInstructionAdapter;", "bind", "", "displayInfo", "Lcom/coui/appcompat/card/BaseDisplayInfo;", "setMatchChildrenMaxHeight", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static abstract class BaseHolder extends RecyclerView.ViewHolder {
        private final BaseCardInstructionAdapter<?> adapter;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public BaseHolder(View view, BaseCardInstructionAdapter<?> baseCardInstructionAdapter) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(baseCardInstructionAdapter, "adapter");
            this.adapter = baseCardInstructionAdapter;
        }

        public static final void setMatchChildrenMaxHeight$lambda$1(BaseHolder baseHolder) {
            ViewParent viewParent;
            Intrinsics.checkNotNullParameter(baseHolder, "this$0");
            baseHolder.itemView.measure(View.MeasureSpec.makeMeasureSpec(baseHolder.itemView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, Integer.MIN_VALUE));
            ViewParent parent = baseHolder.itemView.getParent();
            if (parent != null) {
                viewParent = parent.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof ViewPager2) {
                ViewPager2 viewPager2 = (ViewPager2) viewParent;
                if (viewPager2.getLayoutParams().height != RangesKt.coerceAtLeast(((BaseCardInstructionAdapter) baseHolder.adapter).pagerLastHeight, baseHolder.itemView.getMeasuredHeight())) {
                    ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
                    int coerceAtLeast = RangesKt.coerceAtLeast(((BaseCardInstructionAdapter) baseHolder.adapter).pagerLastHeight, baseHolder.itemView.getMeasuredHeight());
                    layoutParams.height = coerceAtLeast;
                    ((BaseCardInstructionAdapter) baseHolder.adapter).pagerLastHeight = coerceAtLeast;
                    viewPager2.setLayoutParams(layoutParams);
                }
            }
        }

        public abstract void bind(BaseDisplayInfo baseDisplayInfo);

        public final BaseCardInstructionAdapter<?> getAdapter() {
            return this.adapter;
        }

        public final void setMatchChildrenMaxHeight() {
            if (((BaseCardInstructionAdapter) this.adapter).displayInfos.size() > 1) {
                this.itemView.post(new j31(this, 1));
            }
        }
    }

    /* compiled from: BaseCardInstructionAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/coui/appcompat/card/BaseCardInstructionAdapter$Companion;", "", "()V", "EMPTY_STRING", "", "updateContentAndVisibility", "", "Landroid/widget/TextView;", "content", "", "view", "Landroid/view/View;", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseCardInstructionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCardInstructionAdapter.kt\ncom/coui/appcompat/card/BaseCardInstructionAdapter$Companion\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,277:1\n254#2,2:278\n254#2,2:280\n*S KotlinDebug\n*F\n+ 1 BaseCardInstructionAdapter.kt\ncom/coui/appcompat/card/BaseCardInstructionAdapter$Companion\n*L\n118#1:278,2\n121#1:280,2\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void updateContentAndVisibility(TextView textView, CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(textView, "<this>");
            Intrinsics.checkNotNullParameter(charSequence, "content");
            updateContentAndVisibility(textView, charSequence, textView);
        }

        private Companion() {
        }

        public final void updateContentAndVisibility(TextView textView, CharSequence charSequence, View view) {
            Intrinsics.checkNotNullParameter(textView, "<this>");
            Intrinsics.checkNotNullParameter(charSequence, "content");
            Intrinsics.checkNotNullParameter(view, "view");
            if (charSequence.length() > 0) {
                view.setVisibility(0);
                textView.setText(charSequence);
                return;
            }
            view.setVisibility(8);
        }
    }

    public BaseCardInstructionAdapter() {
        this.displayInfos = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.displayInfos.size();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.coui.appcompat.card.BaseCardInstructionAdapter<HOLDER extends com.coui.appcompat.card.BaseCardInstructionAdapter$BaseHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((BaseCardInstructionAdapter<HOLDER>) ((BaseHolder) viewHolder), i);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void updateDisplayInfos(List<? extends BaseDisplayInfo> list) {
        Intrinsics.checkNotNullParameter(list, "displayInfos");
        this.displayInfos.clear();
        this.displayInfos.addAll(list);
        this.pagerLastHeight = 0;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(HOLDER holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.displayInfos.get(i));
        holder.setMatchChildrenMaxHeight();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public BaseCardInstructionAdapter(List<BaseDisplayInfo> list) {
        this();
        Intrinsics.checkNotNullParameter(list, "displayInfos");
        this.displayInfos.clear();
        this.displayInfos.addAll(list);
    }

    public /* synthetic */ BaseCardInstructionAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }
}
