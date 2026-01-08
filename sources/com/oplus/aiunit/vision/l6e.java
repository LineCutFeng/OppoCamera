package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVideoEditWatermarkConverter.kt */
@SourceDebugExtension({"SMAP\nOliveVideoEditWatermarkConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVideoEditWatermarkConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/OliveVideoEditWatermarkConverter$addWatermarkToBitmap$effectUsageScope$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,366:1\n215#2,2:367\n*S KotlinDebug\n*F\n+ 1 OliveVideoEditWatermarkConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/OliveVideoEditWatermarkConverter$addWatermarkToBitmap$effectUsageScope$1\n*L\n213#1:367,2\n*E\n"})
/* loaded from: classes10.dex */
public final class l6e extends Lambda implements Function1<e4a, Unit> {
    final /* synthetic */ syn $watermarkRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l6e(syn syn) {
        super(1);
        this.$watermarkRecord = syn;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
        invoke(e4a);
        return Unit.INSTANCE;
    }

    public final void invoke(e4a e4a) {
        Intrinsics.checkNotNullParameter(e4a, "$this$null");
        for (Map.Entry<String, Object> entry : this.$watermarkRecord.a(null).entrySet()) {
            e4a.a(entry.getValue(), entry.getKey());
            e4a.a(Boolean.FALSE, "should_cached_for_user");
        }
    }
}
