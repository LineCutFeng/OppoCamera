package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.travel.TravelAlbumSetTabAdapter;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.reflect.Constructor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelAlbumSetTabAdapter.kt */
/* loaded from: classes8.dex */
public final class ewm extends Lambda implements Function0<BaseFragment> {
    final /* synthetic */ int $position;
    final /* synthetic */ TravelAlbumSetTabAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ewm(TravelAlbumSetTabAdapter travelAlbumSetTabAdapter, int i) {
        super(0);
        this.this$0 = travelAlbumSetTabAdapter;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final BaseFragment invoke() {
        Class<?> a2;
        Constructor<?> declaredConstructor;
        v6j b = u6j.f10683a.b(new pkh((String) CollectionsKt.elementAt(this.this$0.b.values(), this.$position)));
        Object newInstance = (b == null || (a2 = b.a()) == null || (declaredConstructor = a2.getDeclaredConstructor(new Class[0])) == null) ? null : declaredConstructor.newInstance(new Object[0]);
        if (newInstance instanceof BaseFragment) {
            return (BaseFragment) newInstance;
        }
        return null;
    }
}
