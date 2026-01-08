package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.oplus.gallery.photopagerindicator.a;
import com.oplus.gallery.slidingshow_page.R$id;
import com.oplus.gallery.slidingshow_page.R$layout;
import com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingShowIndicatorAdapter.kt */
/* loaded from: classes10.dex */
public final class ptk extends com.oplus.gallery.photopagerindicator.a<b> {
    public final SlidingShowViewModel b;
    public Function1<? super Integer, Unit> c = c.INSTANCE;

    /* compiled from: SlidingShowIndicatorAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ptk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ptk ptk) {
            super(1);
            this.this$0 = ptk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.f15237a.invoke(Integer.valueOf(i));
        }
    }

    /* compiled from: SlidingShowIndicatorAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends a.AbstractC0978a {
        public final ImageView c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, Function1<? super Integer, Unit> function1) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(function1, "onClickListener");
            View findViewById = view.findViewById(R$id.indicator_image);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            ImageView imageView = (ImageView) findViewById;
            this.c = imageView;
            imageView.setOnClickListener(new yke(2, function1, this));
        }
    }

    /* compiled from: SlidingShowIndicatorAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        public static final c INSTANCE = new c();

        public c() {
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

    public ptk(SlidingShowViewModel slidingShowViewModel) {
        Intrinsics.checkNotNullParameter(slidingShowViewModel, "viewModel");
        this.b = slidingShowViewModel;
        ttk ttk = slidingShowViewModel.c;
        a aVar = new a(this);
        ttk.getClass();
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        ttk.b = aVar;
    }

    @Override // com.oplus.gallery.photopagerindicator.a
    public final int a() {
        Integer value = this.b.f15514a.getValue();
        if (value == null) {
            return 0;
        }
        return value.intValue();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.photopagerindicator.a$a, int] */
    @Override // com.oplus.gallery.photopagerindicator.a
    public final void b(b bVar, int i) {
        b bVar2 = bVar;
        Intrinsics.checkNotNullParameter(bVar2, "holder");
        bVar2.c.setImageDrawable(null);
        bVar2.c.setImageDrawable(this.b.c.h(i));
    }

    @Override // com.oplus.gallery.photopagerindicator.a
    public final a.AbstractC0978a c(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.indicator_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new b(inflate, this.c);
    }
}
