package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tog;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class p extends FunctionReferenceImpl implements Function2<Integer, Boolean, Boolean> {
    public p(Object obj) {
        super(2, obj, PhotoPagerSection.class, "onSwipingPagerInterrupting", "onSwipingPagerInterrupting(IZ)Z", 0);
    }

    public final Boolean invoke(int i, boolean z) {
        boolean z2;
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) this.receiver;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        if (photoPagerSection.W() != i) {
            z2 = false;
        } else {
            kg8.z("PhotoPagerSection", null, new tog(i, z));
            photoPagerSection.D = !z;
            photoPagerSection.K0();
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Boolean bool) {
        return invoke(num.intValue(), bool.booleanValue());
    }
}
