package com.oplus.aiunit.vision;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SlidingShowSegmentViewModel.kt */
@SourceDebugExtension({"SMAP\nSlidingShowSegmentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingShowSegmentViewModel.kt\ncom/oplus/gallery/slidingshow_page/viewmodel/SlidingShowSegmentViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,276:1\n1855#2,2:277\n1855#2,2:279\n1855#2,2:281\n215#3,2:283\n*S KotlinDebug\n*F\n+ 1 SlidingShowSegmentViewModel.kt\ncom/oplus/gallery/slidingshow_page/viewmodel/SlidingShowSegmentViewModel\n*L\n56#1:277,2\n230#1:279,2\n233#1:281,2\n261#1:283,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class ruk<ViewData> {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f9640a;
    public IntRange c;
    public IntRange d;
    public Function1<? super Integer, Unit> b = b.INSTANCE;
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();

    /* compiled from: SlidingShowSegmentViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowSegmentViewModel$launchWithIO$1", f = "SlidingShowSegmentViewModel.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $content;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$content = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$content, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$content;
                this.label = 1;
                if (function2.invoke((CoroutineScope) this.L$0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SlidingShowSegmentViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final void invoke(int i) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SlidingShowSegmentViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ruk<ViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ruk<ViewData> ruk) {
            super(1);
            this.this$0 = ruk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            ruk<ViewData> ruk = this.this$0;
            ruk.getClass();
            ruk.f(new uuk(ruk, i, null));
        }
    }

    /* compiled from: SlidingShowSegmentViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ruk<ViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ruk<ViewData> ruk) {
            super(1);
            this.this$0 = ruk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            ruk<ViewData> ruk = this.this$0;
            ruk.getClass();
            ruk.f(new tuk(ruk, i, null));
        }
    }

    public ruk(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        this.f9640a = coroutineScope;
        IntRange.Companion companion = IntRange.Companion;
        this.c = companion.getEMPTY();
        this.d = companion.getEMPTY();
    }

    public final void a() {
        LinkedHashMap linkedHashMap = this.e;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((BitmapDrawable) entry.getValue()).getBitmap().recycle();
        }
        linkedHashMap.clear();
        this.f.clear();
        kg8.e(d(), "[clear]", null);
    }

    public final Drawable b(int i, ViewData viewdata) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e.get(viewdata);
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        LinkedHashMap linkedHashMap = this.f;
        if (((Job) linkedHashMap.get(viewdata)) == null) {
            linkedHashMap.put(viewdata, f(new quk(this, viewdata, i, null)));
            Unit unit = Unit.INSTANCE;
        }
        return c();
    }

    public abstract GradientDrawable c();

    public abstract String d();

    public abstract qlc e(int i);

    public final Job f(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return BuildersKt__Builders_commonKt.launch$default(this.f9640a, Dispatchers.getIO(), null, new a(function2, null), 2, null);
    }

    public abstract BitmapDrawable g(ViewData viewdata);

    public final Drawable h(int i) {
        Drawable drawable;
        qlc e = e(i);
        if (e == null || (drawable = b(i, e)) == null) {
            drawable = c();
        }
        k3c.a(be8.a("[requestDrawable] position: ", i, " isSuccess： "), !Intrinsics.areEqual(drawable, c()), d(), null);
        return drawable;
    }

    public final void i(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "value");
        if (!Intrinsics.areEqual(this.d, intRange)) {
            IntRange intRange2 = this.d;
            c cVar = new c(this);
            d dVar = new d(this);
            Intrinsics.checkNotNullParameter(intRange, "newRange");
            Intrinsics.checkNotNullParameter(intRange2, "oldRange");
            Intrinsics.checkNotNullParameter(cVar, "shouldRemove");
            Intrinsics.checkNotNullParameter(dVar, "shouldPrepare");
            List<Number> minus = CollectionsKt.minus((Iterable) intRange2, (Iterable) intRange);
            List<Number> minus2 = CollectionsKt.minus((Iterable) intRange, (Iterable) intRange2);
            for (Number number : minus) {
                cVar.invoke((c) Integer.valueOf(number.intValue()));
            }
            for (Number number2 : minus2) {
                dVar.invoke((d) Integer.valueOf(number2.intValue()));
            }
            String d2 = d();
            kg8.e(d2, "[diffRange] oldRange: " + intRange2 + ", newRange: " + intRange, null);
            this.d = intRange;
            String d3 = d();
            kg8.e(d3, "shouldCachedRange: " + intRange, null);
        }
    }

    public final void j(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "value");
        if (!Intrinsics.areEqual(this.c, intRange)) {
            this.c = intRange;
            Iterator<Integer> it = this.d.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                if (intRange.contains(nextInt)) {
                    h(nextInt);
                }
            }
            String d2 = d();
            kg8.e(d2, "viewDataRange: " + intRange, null);
        }
    }
}
