package com.oplus.aiunit.vision;

import android.util.Pair;
import com.oplus.aiunit.vision.ju4;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.ScaleTransformation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EffectFactory.kt */
@UnstableApi
/* loaded from: classes8.dex */
public final class gdj implements ju4.a {

    /* renamed from: a  reason: collision with root package name */
    public final l07 f4540a;
    public final Long b;

    public gdj(l07 l07, Long l) {
        this.f4540a = l07;
        this.b = l;
    }

    @Override // com.oplus.aiunit.vision.ju4.a
    public final Object a() {
        Pair pair;
        List<Float> b;
        Float valueOf = Float.valueOf(1.05f);
        boolean z = true;
        l07 l07 = this.f4540a;
        if (l07 == null || (b = l07.b()) == null) {
            kg8.c("ScaleEffectFactory", 3, fdj.INSTANCE);
            Long l = this.b;
            if (l == null || (l.longValue() & 1) == 0) {
                z = false;
            }
            if (z) {
                pair = new Pair(Float.valueOf(1.0f), Float.valueOf(1.0f));
            } else {
                pair = new Pair(valueOf, valueOf);
            }
        } else if (b.size() != 2) {
            pair = new Pair(valueOf, valueOf);
        } else {
            pair = new Pair(b.get(0), b.get(1));
        }
        ScaleTransformation.Builder builder = new ScaleTransformation.Builder();
        Object obj = pair.first;
        Intrinsics.checkNotNullExpressionValue(obj, "first");
        float floatValue = ((Number) obj).floatValue();
        Object obj2 = pair.second;
        Intrinsics.checkNotNullExpressionValue(obj2, "second");
        ScaleTransformation build = builder.setScale(floatValue, ((Number) obj2).floatValue()).build();
        kg8.c("ScaleEffectFactory", 3, new edj(build, pair, this));
        return build;
    }
}
