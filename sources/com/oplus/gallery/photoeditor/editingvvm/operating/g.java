package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class g extends Lambda implements Function0<String> {
    final /* synthetic */ Object $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(Object obj) {
        super(0);
        this.$data = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getUHdrInfo] Invalid UHDR data format: " + Reflection.getOrCreateKotlinClass(this.$data.getClass());
    }
}
