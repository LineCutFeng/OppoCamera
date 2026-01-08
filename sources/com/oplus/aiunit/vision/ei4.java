package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.aiunit.vision.wj4;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import com.oplus.gallery.collagepage.R$color;
import com.oplus.gallery.collagepage.R$dimen;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class ei4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ CoBoxView $presentation;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.f, Unit> {
        final /* synthetic */ CoBoxView $presentation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoBoxView coBoxView) {
            super(1);
            this.$presentation = coBoxView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.f fVar) {
            Resources resources;
            Intrinsics.checkNotNullParameter(fVar, "$this$preview");
            fVar.b(this.$presentation);
            Lazy<wj4> lazy = wj4.d;
            CoBoxView coBoxView = this.$presentation;
            fVar.d(wj4.g.d((coBoxView == null || (resources = coBoxView.getResources()) == null) ? 0 : resources.getColor(R$color.collagepage_bg_color)));
        }
    }

    /* compiled from: CollageViewModel.kt */
    @SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$notifyPreview$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1369:1\n1#2:1370\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<u1.h, Unit> {
        final /* synthetic */ CoBoxView $presentation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoBoxView coBoxView) {
            super(1);
            this.$presentation = coBoxView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.h hVar) {
            invoke(hVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.h hVar) {
            Resources resources;
            Resources resources2;
            Resources resources3;
            Intrinsics.checkNotNullParameter(hVar, "$this$styles");
            CoBoxView coBoxView = this.$presentation;
            int i = 0;
            hVar.f((coBoxView == null || (resources3 = coBoxView.getResources()) == null) ? 0 : resources3.getDimensionPixelSize(R$dimen.collage_selected_asset_area_outline_width));
            CoBoxView coBoxView2 = this.$presentation;
            hVar.b((coBoxView2 == null || (resources2 = coBoxView2.getResources()) == null) ? 0 : resources2.getDimensionPixelSize(R$dimen.collage_hovered_asset_area_outline_width));
            CoBoxView coBoxView3 = this.$presentation;
            hVar.e((coBoxView3 == null || (resources = coBoxView3.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R$dimen.collage_focused_asset_area_outline_width));
            CoBoxView coBoxView4 = this.$presentation;
            if (coBoxView4 != null) {
                Context context = coBoxView4.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                i = d0m.a(context);
            }
            hVar.d(i);
            hVar.a(i);
            hVar.c(i);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ei4(CoBoxView coBoxView) {
        super(1);
        this.$presentation = coBoxView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(u1 u1Var) {
        invoke(u1Var);
        return Unit.INSTANCE;
    }

    public final void invoke(u1 u1Var) {
        Intrinsics.checkNotNullParameter(u1Var, "$this$config");
        u1Var.h(new a(this.$presentation));
        u1Var.g(new b(this.$presentation));
    }
}
