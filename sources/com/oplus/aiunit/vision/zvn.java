package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class zvn extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Ref.ObjectRef<List<f3j>> $entityList;
    final /* synthetic */ boolean $needSilence;
    final /* synthetic */ String $styleId;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zvn(g gVar, Ref.ObjectRef<List<f3j>> objectRef, boolean z, String str) {
        super(1);
        this.this$0 = gVar;
        this.$entityList = objectRef;
        this.$needSilence = z;
        this.$styleId = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        kg8.w("WatermarkMasterVM", 3, "[singleDownloadMaterial] isSupport: " + z);
        this.this$0.u.destroy();
        if (z) {
            g gVar = this.this$0;
            fcc fcc = gVar.t;
            List<f3j> list = this.$entityList.element;
            fcc.c(list, new gvn(gVar, this.$styleId, list, null, this.$needSilence));
        }
    }
}
