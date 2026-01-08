package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class wvn extends Lambda implements Function0<String> {
    final /* synthetic */ String $photoStyleId;
    final /* synthetic */ String $videoStyleId;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wvn(g gVar, String str, String str2) {
        super(0);
        this.this$0 = gVar;
        this.$photoStyleId = str;
        this.$videoStyleId = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("MasterStyleDebug:[sendStyleDataToCamera] styleTypeName:");
        g gVar = this.this$0;
        String str = this.$photoStyleId;
        String str2 = this.$videoStyleId;
        int i = g.v0;
        sb.append(gVar.W(str, str2));
        return sb.toString();
    }
}
