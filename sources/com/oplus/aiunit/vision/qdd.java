package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiTypeListAdapter.kt */
/* loaded from: classes10.dex */
public final class qdd extends Lambda implements Function0<String> {
    final /* synthetic */ BaseViewHolder<Object> $holder;
    final /* synthetic */ List<Object> $payloads;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qdd(int i, List<Object> list, BaseViewHolder<Object> baseViewHolder) {
        super(0);
        this.$position = i;
        this.$payloads = list;
        this.$holder = baseViewHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onBindViewHolder] position=" + this.$position + ", payloads=" + this.$payloads + " holder:" + this.$holder;
    }
}
