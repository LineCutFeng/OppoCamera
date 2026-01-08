package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FuncLayoutManager.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "<init>", "()V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFuncLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FuncLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncLayoutManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,202:1\n1855#2,2:203\n*S KotlinDebug\n*F\n+ 1 FuncLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncLayoutManager\n*L\n128#1:203,2\n*E\n"})
/* loaded from: classes9.dex */
public final class FuncLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14387a = LazyKt.lazy(new c(this));
    public boolean b = true;

    /* compiled from: FuncLayoutManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ FuncLayoutManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FuncLayoutManager funcLayoutManager) {
            super(0);
            this.this$0 = funcLayoutManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayoutChildren parentHeight:" + this.this$0.getHeight() + " invalid";
        }
    }

    /* compiled from: FuncLayoutManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ FuncLayoutManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FuncLayoutManager funcLayoutManager) {
            super(0);
            this.this$0 = funcLayoutManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayoutChildren parentHeight:" + this.this$0.getHeight();
        }
    }

    /* compiled from: FuncLayoutManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<OrientationHelper> {
        final /* synthetic */ FuncLayoutManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(FuncLayoutManager funcLayoutManager) {
            super(0);
            this.this$0 = funcLayoutManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OrientationHelper invoke() {
            return OrientationHelper.createOrientationHelper(this.this$0, 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        List list;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getHeight() <= 0) {
            kg8.c("FuncLayoutManager", 3, new a(this));
            return;
        }
        kg8.c("FuncLayoutManager", 3, new b(this));
        detachAndScrapAttachedViews(recycler);
        int itemCount = state.getItemCount();
        if (itemCount == 0) {
            list = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < itemCount; i++) {
                View viewForPosition = recycler.getViewForPosition(i);
                Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
                measureChildWithMargins(viewForPosition, 0, 0);
                arrayList.add(viewForPosition);
            }
            list = arrayList;
        }
        if (!list.isEmpty()) {
            int height = getHeight();
            int height2 = getHeight();
            for (int size = list.size() - 1; -1 < size; size--) {
                View view = (View) list.get(size);
                addView(view);
                Lazy lazy = this.f14387a;
                int decoratedMeasurement = ((OrientationHelper) lazy.getValue()).getDecoratedMeasurement(view);
                if (decoratedMeasurement > height) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight() - (decoratedMeasurement - height), Integer.MIN_VALUE));
                    decoratedMeasurement = ((OrientationHelper) lazy.getValue()).getDecoratedMeasurement(view);
                }
                int decoratedMeasurementInOther = ((OrientationHelper) lazy.getValue()).getDecoratedMeasurementInOther(view);
                height2 -= decoratedMeasurement;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (ResourceUtils.e(context) ^ this.b) {
                    int width = getWidth() - getPaddingRight();
                    layoutDecoratedWithMargins(view, width - decoratedMeasurementInOther, height2, width, height2 + decoratedMeasurement);
                } else {
                    int paddingLeft = getPaddingLeft();
                    layoutDecoratedWithMargins(view, paddingLeft, height2, paddingLeft + decoratedMeasurementInOther, height2 + decoratedMeasurement);
                }
            }
        }
    }
}
