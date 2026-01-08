package com.oplus.gallery.collagepage.ui.menu;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.ba4;
import com.oplus.aiunit.vision.ea4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.oa4;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.collagepage.R$dimen;
import com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageFloatActionBarViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder$bind$2$1$1$1", f = "CollageFloatActionBarViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollageFloatActionBarViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$bind$2$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,373:1\n1#2:374\n*E\n"})
/* loaded from: classes8.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $actionBarContainer;
    final /* synthetic */ CollageFloatActionBarViewBinder.FloatActionBarAdapter $adapter;
    final /* synthetic */ ea4.b $floatActionBarState;
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ View $presentationView;
    final /* synthetic */ CollageFloatActionBarViewBinder.b $toolBarAnimation;
    final /* synthetic */ Function0<Rect> $windowBounds;
    int label;
    final /* synthetic */ CollageFloatActionBarViewBinder this$0;

    /* compiled from: CollageFloatActionBarViewBinder.kt */
    /* renamed from: com.oplus.gallery.collagepage.ui.menu.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0736a extends Lambda implements Function0<String> {
        final /* synthetic */ ea4.b $floatActionBarState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0736a(ea4.b bVar) {
            super(0);
            this.$floatActionBarState = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[floatActionBarState]: " + this.$floatActionBarState;
        }
    }

    /* compiled from: CollageFloatActionBarViewBinder.kt */
    @SourceDebugExtension({"SMAP\nCollageFloatActionBarViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$bind$2$1$1$1$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,373:1\n260#2:374\n*S KotlinDebug\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$bind$2$1$1$1$2\n*L\n98#1:374\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ View $actionBarContainer;
        final /* synthetic */ CollageFloatActionBarViewBinder.FloatActionBarAdapter $adapter;
        final /* synthetic */ ea4.b $floatActionBarState;
        final /* synthetic */ Fragment $fragment;
        final /* synthetic */ View $presentationView;
        final /* synthetic */ Function0<Rect> $windowBounds;
        final /* synthetic */ CollageFloatActionBarViewBinder this$0;

        /* compiled from: CollageFloatActionBarViewBinder.kt */
        /* renamed from: com.oplus.gallery.collagepage.ui.menu.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0737a extends Lambda implements Function0<String> {
            public static final C0737a INSTANCE = new C0737a();

            public C0737a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[floatActionBarState]: fragment is not added, not play animation";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment, View view, CollageFloatActionBarViewBinder collageFloatActionBarViewBinder, View view2, ea4.b bVar, CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter, Function0<Rect> function0) {
            super(0);
            this.$fragment = fragment;
            this.$presentationView = view;
            this.this$0 = collageFloatActionBarViewBinder;
            this.$actionBarContainer = view2;
            this.$floatActionBarState = bVar;
            this.$adapter = floatActionBarAdapter;
            this.$windowBounds = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Rect rect;
            float f;
            float f2;
            if (!this.$fragment.isAdded()) {
                kg8.u("CollageFloatActionBarViewBinder", null, C0737a.INSTANCE, 2);
                return;
            }
            View view = this.$presentationView;
            Intrinsics.checkNotNullExpressionValue(view, "$presentationView");
            if (view.getVisibility() == 0) {
                View view2 = this.$presentationView;
                Intrinsics.checkNotNullExpressionValue(view2, "$presentationView");
                rect = zln.c(view2, true);
            } else {
                rect = new Rect();
            }
            CollageFloatActionBarViewBinder collageFloatActionBarViewBinder = this.this$0;
            View view3 = this.$actionBarContainer;
            Intrinsics.checkNotNullExpressionValue(view3, "$actionBarContainer");
            ea4.b bVar = this.$floatActionBarState;
            CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter = this.$adapter;
            Function0<Rect> function0 = this.$windowBounds;
            collageFloatActionBarViewBinder.getClass();
            if (bVar.f3597a) {
                floatActionBarAdapter.getClass();
                List<oa4> list = bVar.b;
                Intrinsics.checkNotNullParameter(list, "data");
                floatActionBarAdapter.f13845a = list;
                floatActionBarAdapter.notifyDataSetChanged();
                Rect invoke = function0.invoke();
                view3.measure(View.MeasureSpec.makeMeasureSpec(invoke.width(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(invoke.height(), Integer.MIN_VALUE));
                Resources resources = view3.getContext().getResources();
                int i = R$dimen.collage_menu_float_action_bar_container_padding;
                float dimension = resources.getDimension(i);
                float dimension2 = view3.getContext().getResources().getDimension(R$dimen.collage_menu_float_action_bar_container_safe_margin);
                boolean e = ResourceUtils.e(view3.getContext());
                RectF rectF = bVar.d;
                RectF rectF2 = bVar.c;
                if (e) {
                    f = RangesKt.coerceIn(((((float) view3.getMeasuredWidth()) / 2.0f) + rectF.centerX()) - ((float) invoke.width()), RangesKt.coerceAtMost((rectF2.left - ((float) invoke.width())) + ((float) view3.getMeasuredWidth()) + dimension2, (rectF2.right - ((float) invoke.width())) - dimension2), (rectF2.right - ((float) invoke.width())) - dimension2);
                } else {
                    f = RangesKt.coerceIn(rectF.centerX() - (((float) view3.getMeasuredWidth()) / 2.0f), rectF2.left + dimension2, RangesKt.coerceAtLeast((rectF2.right - ((float) view3.getMeasuredWidth())) - dimension2, rectF2.left + dimension2));
                }
                float f3 = rectF.bottom;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                if (((float) view3.getMeasuredHeight()) + f3 + dimension <= rectF2.bottom) {
                    f2 = f3 + dimension;
                } else if ((rectF.top - ((float) view3.getMeasuredHeight())) - dimension >= rectF2.top) {
                    f2 = (rectF.top - ((float) view3.getMeasuredHeight())) - dimension;
                } else {
                    float measuredHeight = rectF2.bottom - ((float) view3.getMeasuredHeight());
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    f2 = (measuredHeight - ((float) (marginLayoutParams != null ? marginLayoutParams.topMargin : 0))) - dimension2;
                }
                floatRef.element = f2;
                if (!rect.isEmpty()) {
                    float f4 = ((float) rect.top) - dimension2;
                    if (floatRef.element + ((float) view3.getMeasuredHeight()) >= f4) {
                        floatRef.element = f4 - ((float) view3.getMeasuredHeight());
                    }
                }
                kg8.i("CollageFloatActionBarViewBinder", new ba4(f, floatRef, bVar), 2);
                Pair pair = new Pair(Float.valueOf(f), Float.valueOf(floatRef.element));
                view3.setTranslationX(((Number) pair.getFirst()).floatValue());
                view3.setTranslationY(((Number) pair.getSecond()).floatValue());
                float dimension3 = view3.getContext().getResources().getDimension(i);
                view3.setPivotY(view3.getTranslationY() >= rectF.centerY() ? -dimension3 : dimension3 + ((float) view3.getMeasuredHeight()));
                view3.setPivotX(((float) view3.getMeasuredWidth()) / 2.0f);
                kg8.i("CollageFloatActionBarViewBinder", new c(pair, bVar), 2);
                return;
            }
            kg8.i("CollageFloatActionBarViewBinder", new d(bVar), 2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(ea4.b bVar, CollageFloatActionBarViewBinder.b bVar2, Fragment fragment, View view, CollageFloatActionBarViewBinder collageFloatActionBarViewBinder, View view2, CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter, Function0<Rect> function0, Continuation<? super a> continuation) {
        super(2, continuation);
        this.$floatActionBarState = bVar;
        this.$toolBarAnimation = bVar2;
        this.$fragment = fragment;
        this.$presentationView = view;
        this.this$0 = collageFloatActionBarViewBinder;
        this.$actionBarContainer = view2;
        this.$adapter = floatActionBarAdapter;
        this.$windowBounds = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.$floatActionBarState, this.$toolBarAnimation, this.$fragment, this.$presentationView, this.this$0, this.$actionBarContainer, this.$adapter, this.$windowBounds, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.i("CollageFloatActionBarViewBinder", new C0736a(this.$floatActionBarState), 2);
            ea4.b bVar = this.$floatActionBarState;
            CollageFloatActionBarViewBinder.b.a aVar = new CollageFloatActionBarViewBinder.b.a(new b(this.$fragment, this.$presentationView, this.this$0, this.$actionBarContainer, bVar, this.$adapter, this.$windowBounds), bVar.f3597a);
            CollageFloatActionBarViewBinder.b bVar2 = this.$toolBarAnimation;
            bVar2.getClass();
            Intrinsics.checkNotNullParameter(aVar, "state");
            ArrayList arrayList = bVar2.c;
            Iterator it = arrayList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((CollageFloatActionBarViewBinder.b.a) it.next()).f13850a == aVar.f13850a) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
                i++;
            }
            if (i != -1) {
                Iterator<Integer> it2 = RangesKt___RangesKt.reversed(RangesKt.until(i, arrayList.size())).iterator();
                while (it2.hasNext()) {
                    arrayList.remove(((IntIterator) it2).nextInt());
                }
            }
            arrayList.add(aVar);
            if (!bVar2.b.isRunning()) {
                bVar2.a();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
