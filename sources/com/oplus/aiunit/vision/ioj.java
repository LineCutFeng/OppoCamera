package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionViewComponentFactory.kt */
/* loaded from: classes10.dex */
public final class ioj {

    /* compiled from: SectionViewComponentFactory.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<fla> {
        final /* synthetic */ Function1<View, Unit> $attachView;
        final /* synthetic */ Function1<View, Unit> $detachView;
        final /* synthetic */ LayoutInflater $layoutInflater;
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ala<EditingFragment, EditingVM> ala, LayoutInflater layoutInflater, Function1<? super View, Unit> function1, Function1<? super View, Unit> function12) {
            super(0);
            this.$sectionBus = ala;
            this.$layoutInflater = layoutInflater;
            this.$attachView = function1;
            this.$detachView = function12;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fla invoke() {
            return new ja7(this.$sectionBus, this.$layoutInflater, this.$attachView, this.$detachView);
        }
    }

    /* compiled from: SectionViewComponentFactory.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<fla> {
        final /* synthetic */ Function1<View, Unit> $attachView;
        final /* synthetic */ Function1<View, Unit> $detachView;
        final /* synthetic */ LayoutInflater $layoutInflater;
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ala<EditingFragment, EditingVM> ala, LayoutInflater layoutInflater, Function1<? super View, Unit> function1, Function1<? super View, Unit> function12) {
            super(0);
            this.$sectionBus = ala;
            this.$layoutInflater = layoutInflater;
            this.$attachView = function1;
            this.$detachView = function12;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fla invoke() {
            return new lum(this.$sectionBus, this.$layoutInflater, this.$attachView, this.$detachView);
        }
    }

    public static fla a(Integer num, ala ala, LayoutInflater layoutInflater, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(function1, "attachView");
        Intrinsics.checkNotNullParameter(function12, "detachView");
        a aVar = new a(ala, layoutInflater, function1, function12);
        b bVar = new b(ala, layoutInflater, function1, function12);
        int i = R$id.strategy_image_quality_enhance;
        if (num != null && num.intValue() == i) {
            return aVar.invoke();
        }
        int i2 = R$id.strategy_transform;
        if (num != null && num.intValue() == i2) {
            return bVar.invoke();
        }
        kg8.u("SectionComponentFactory", null, eoj.INSTANCE, 2);
        return aVar.invoke();
    }
}
