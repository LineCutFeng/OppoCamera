package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class n5e extends Lambda implements Function1<Boolean, Boolean> {
    final /* synthetic */ w3e $bean;
    final /* synthetic */ h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n5e(h hVar, w3e w3e) {
        super(1);
        this.this$0 = hVar;
        this.$bean = w3e;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }

    public final Boolean invoke(boolean z) {
        if (z) {
            h hVar = this.this$0;
            w3e w3e = this.$bean;
            List<String> list = h.Q;
            hVar.D(w3e);
        }
        return Boolean.valueOf(z);
    }
}
