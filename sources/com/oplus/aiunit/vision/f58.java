package com.oplus.aiunit.vision;

import android.util.Pair;
import com.oplus.aiunit.vision.ju4;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.HomoMatrixTransformationEffect;
import com.oplus.tblplayer.processor.MultiTextureMatrixProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EffectFactory.kt */
@UnstableApi
@SourceDebugExtension({"SMAP\nEffectFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectFactory.kt\ncom/oplus/gallery/business/contentloading/loader/effect/FovEffectFactory\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,375:1\n215#2,2:376\n*S KotlinDebug\n*F\n+ 1 EffectFactory.kt\ncom/oplus/gallery/business/contentloading/loader/effect/FovEffectFactory\n*L\n245#1:376,2\n*E\n"})
/* loaded from: classes8.dex */
public final class f58 implements ju4.a {

    /* renamed from: a  reason: collision with root package name */
    public final l07 f3996a;

    public f58(l07 l07) {
        this.f3996a = l07;
    }

    @Override // com.oplus.aiunit.vision.ju4.a
    public final Object a() {
        Map<String, List<Float>> c;
        l07 l07 = this.f3996a;
        if (l07 == null || (c = l07.c()) == null) {
            kg8.s("FovEffectFactory", 3, null, d58.INSTANCE, 4);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<Float>> entry : c.entrySet()) {
            arrayList.add(new Pair(Long.valueOf(Long.parseLong(entry.getKey())), CollectionsKt.toFloatArray(entry.getValue())));
        }
        Integer e = l07.e();
        if (e != null) {
            HomoMatrixTransformationEffect createHomoMatrixEffect = HomoMatrixTransformationEffect.createHomoMatrixEffect(new MultiTextureMatrixProvider(arrayList), false, e.intValue());
            kg8.c("FovEffectFactory", 3, new c58(createHomoMatrixEffect, this));
            return createHomoMatrixEffect;
        }
        kg8.c("FovEffectFactory", 3, e58.INSTANCE);
        return null;
    }
}
