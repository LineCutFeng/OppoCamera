package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.hkh;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.tfg;
import com.oplus.aiunit.vision.tx0;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function2<Float, Float, Unit> {
    final /* synthetic */ tx0 $animControl;
    final /* synthetic */ tfg.a $axisDistance;
    final /* synthetic */ Ref.FloatRef $dy;
    final /* synthetic */ MotionEvent $eventEnd;
    final /* synthetic */ PhotoPagerSection.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(tx0 tx0, PhotoPagerSection.b bVar, tfg.a aVar, Ref.FloatRef floatRef, MotionEvent motionEvent) {
        super(2);
        this.$animControl = tx0;
        this.this$0 = bVar;
        this.$axisDistance = aVar;
        this.$dy = floatRef;
        this.$eventEnd = motionEvent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
        invoke(f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2) {
        hkh e = this.$animControl.e();
        PhotoPagerSection.b bVar = this.this$0;
        float f3 = e.f5123a;
        float a2 = kw5.a(e.b, f3, 0.5f, f3);
        bVar.s = a2;
        float f4 = a2 * f;
        this.$animControl.a(this.$axisDistance.f10331a, this.$dy.element);
        this.$animControl.f(f4, f4, this.$eventEnd.getX(), this.$eventEnd.getY());
        this.this$0.r(f2, 0);
        PhotoPagerSection.b bVar2 = this.this$0;
        bVar2.A = this.$axisDistance.d > (-bVar2.c.e);
    }
}
