package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionViewComponentFactory.kt */
/* loaded from: classes10.dex */
public final class goj extends Lambda implements Function0<fla> {
    final /* synthetic */ Function1<View, Unit> $attachView;
    final /* synthetic */ Function1<View, Unit> $detachView;
    final /* synthetic */ LayoutInflater $layoutInflater;
    final /* synthetic */ Function1<View, Unit> $onTipsClick;
    final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public goj(ala<EditingFragment, EditingVM> ala, LayoutInflater layoutInflater, Function1<? super View, Unit> function1, Function1<? super View, Unit> function12, Function1<? super View, Unit> function13) {
        super(0);
        this.$sectionBus = ala;
        this.$layoutInflater = layoutInflater;
        this.$attachView = function1;
        this.$detachView = function12;
        this.$onTipsClick = function13;
    }

    @Override // kotlin.jvm.functions.Function0
    public final fla invoke() {
        return new ba7(this.$sectionBus, this.$layoutInflater, this.$attachView, this.$detachView, this.$onTipsClick);
    }
}
