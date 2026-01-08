package com.oplus.gallery.photopager;

import com.oplus.aiunit.vision.q15;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPager.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemHolder $holder;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, PhotoItemHolder photoItemHolder) {
        super(0);
        this.$position = i;
        this.$holder = photoItemHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str;
        StringBuilder sb = new StringBuilder("[onBindViewHolder] position: ");
        sb.append(this.$position);
        sb.append(", PhotoSlot(");
        d dVar = this.$holder.e;
        if (dVar == null || (str = dVar.h()) == null) {
            str = "null";
        }
        return q15.a(sb, str, ')');
    }
}
