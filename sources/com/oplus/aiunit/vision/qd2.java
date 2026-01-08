package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: BrightenCompareComponent.kt */
@SourceDebugExtension({"SMAP\nBrightenCompareComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightenCompareComponent.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/BrightenCompareComponent$subscribeLiveDataFromViewModel$6\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,575:1\n1#2:576\n*E\n"})
/* loaded from: classes9.dex */
public final class qd2<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BrightenCompareComponent f8929a;

    public qd2(BrightenCompareComponent brightenCompareComponent) {
        this.f8929a = brightenCompareComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).booleanValue();
        BrightenCompareComponent brightenCompareComponent = this.f8929a;
        if (brf.j(brightenCompareComponent.f14319a.B0().I())) {
            return Unit.INSTANCE;
        }
        View view = brightenCompareComponent.c;
        if (view != null) {
            brightenCompareComponent.b(view);
        }
        return Unit.INSTANCE;
    }
}
