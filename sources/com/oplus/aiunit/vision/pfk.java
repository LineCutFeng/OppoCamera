package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import com.oplus.gallery.sharedalbumpage.ui.adapter.SharedAlbumTabFragmentAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTabFragmentAdapter.kt */
/* loaded from: classes10.dex */
public final class pfk extends Lambda implements Function0<Fragment> {
    final /* synthetic */ int $position;
    final /* synthetic */ SharedAlbumTabFragmentAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pfk(SharedAlbumTabFragmentAdapter sharedAlbumTabFragmentAdapter, int i) {
        super(0);
        this.this$0 = sharedAlbumTabFragmentAdapter;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Fragment invoke() {
        Class<?> a2;
        t6j t6j = u6j.f10683a;
        String str = this.this$0.c.get(this.$position);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        v6j b = t6j.b(new pkh(str));
        Object newInstance = (b == null || (a2 = b.a()) == null) ? null : a2.newInstance();
        if (newInstance instanceof Fragment) {
            return (Fragment) newInstance;
        }
        return null;
    }
}
