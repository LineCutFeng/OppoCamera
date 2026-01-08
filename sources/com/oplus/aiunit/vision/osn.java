package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkInfoEditorUtil.kt */
@SourceDebugExtension({"SMAP\nWatermarkInfoEditorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil$addWatermarkMasterAsync$session$2$effectUsageScope$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,472:1\n1855#2:473\n1856#2:476\n215#3,2:474\n*S KotlinDebug\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil$addWatermarkMasterAsync$session$2$effectUsageScope$1\n*L\n385#1:473\n385#1:476\n389#1:474,2\n*E\n"})
/* loaded from: classes10.dex */
public final class osn extends Lambda implements Function1<e4a, Unit> {
    final /* synthetic */ c9a $this_apply;
    final /* synthetic */ yde $watermarkRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public osn(yde yde, c9a c9a) {
        super(1);
        this.$watermarkRecord = yde;
        this.$this_apply = c9a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
        invoke(e4a);
        return Unit.INSTANCE;
    }

    public final void invoke(e4a e4a) {
        ArrayList arrayList;
        Object obj;
        Intrinsics.checkNotNullParameter(e4a, "$this$null");
        c9a c9a = this.$this_apply;
        for (yde yde : this.$watermarkRecord.m()) {
            Iterator<T> it = c9a.n0().a(false, false).iterator();
            while (true) {
                arrayList = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((a) obj).c().b(), yde.e())) {
                    break;
                }
            }
            a aVar = (a) obj;
            if (aVar != null) {
                arrayList = aVar.d();
            }
            for (Map.Entry<String, Object> entry : yde.a(arrayList).entrySet()) {
                e4a.a(entry.getValue(), entry.getKey());
            }
        }
    }
}
