package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ IllegalArgumentException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(IllegalArgumentException illegalArgumentException) {
        super(0);
        this.$e = illegalArgumentException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "e = " + this.$e.getMessage();
    }
}
