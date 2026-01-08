package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class qbf extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Ref.ObjectRef<Observer<Boolean>> $observer;
    final /* synthetic */ PhotoCastingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qbf(Ref.ObjectRef<Observer<Boolean>> objectRef, PhotoCastingSection photoCastingSection) {
        super(1);
        this.$observer = objectRef;
        this.this$0 = photoCastingSection;
    }

    public final void invoke(int i) {
        Unit unit;
        Observer<Boolean> observer = this.$observer.element;
        if (observer != null) {
            this.this$0.D().P().h().e.removeObserver(observer);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("PhotoCastingSection", 3, "[createOverlay], onItemDestroy: [observer] is null and cannot be removed.", null);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
