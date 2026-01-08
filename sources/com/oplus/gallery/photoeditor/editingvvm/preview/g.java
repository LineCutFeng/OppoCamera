package com.oplus.gallery.photoeditor.editingvvm.preview;

import android.util.ArrayMap;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.pkd;
import com.oplus.aiunit.vision.seb;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewSection.kt */
/* loaded from: classes10.dex */
public final class g extends Lambda implements Function1<Map<seb, Object>, Unit> {
    final /* synthetic */ ioa $currentTexture;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(ioa ioa) {
        super(1);
        this.$currentTexture = ioa;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<seb, Object> map) {
        invoke(map);
        return Unit.INSTANCE;
    }

    public final void invoke(Map<seb, Object> map) {
        Intrinsics.checkNotNullParameter(map, "$this$setDatasAndRender");
        seb.a aVar = seb.d;
        ArrayMap<String, pkd> arrayMap = pkd.c;
        pkd pkd = pkd.d;
        map.put(aVar.a(pkd, "overlapTexture"), null);
        map.put(aVar.a(pkd, "imageTexture"), this.$currentTexture);
    }
}
