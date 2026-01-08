package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final class goh extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ynh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public goh(ynh ynh) {
        super(1);
        this.this$0 = ynh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        PhotoPager photoPager;
        d k;
        ly8 e;
        ky8 ky8;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue() && (photoPager = this.this$0.f) != null && (k = photoPager.k(photoPager.getCurrentSelection())) != null && (e = k.e()) != null && (ky8 = e.m) != null) {
            ky8.d();
        }
    }
}
