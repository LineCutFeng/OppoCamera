package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.ui.details.CollageDetailsMenuPagerAdapter;
import com.oplus.gallery.foundation.ui.BaseUiFragment;
import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageDetailsMenuPagerAdapter.kt */
/* loaded from: classes8.dex */
public final class d84 extends Lambda implements Function0<BaseUiFragment> {
    final /* synthetic */ int $position;
    final /* synthetic */ CollageDetailsMenuPagerAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d84(CollageDetailsMenuPagerAdapter collageDetailsMenuPagerAdapter, int i) {
        super(0);
        this.this$0 = collageDetailsMenuPagerAdapter;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final BaseUiFragment invoke() {
        Class<?> a2;
        Constructor<?> declaredConstructor;
        v6j b = u6j.f10683a.b(new pkh(this.this$0.b.get(this.$position)));
        Object newInstance = (b == null || (a2 = b.a()) == null || (declaredConstructor = a2.getDeclaredConstructor(new Class[0])) == null) ? null : declaredConstructor.newInstance(new Object[0]);
        if (newInstance instanceof BaseUiFragment) {
            return (BaseUiFragment) newInstance;
        }
        return null;
    }
}
