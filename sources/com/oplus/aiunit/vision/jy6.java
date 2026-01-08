package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.Effect;

/* compiled from: EffectWrapper.kt */
/* loaded from: classes10.dex */
public final class jy6 extends ju4<String, Effect> {
    public boolean f;

    @Override // com.oplus.aiunit.vision.ju4, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.contains((String) obj);
    }

    @Override // com.oplus.aiunit.vision.ju4, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.indexOf((String) obj);
    }

    @Override // com.oplus.aiunit.vision.ju4, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof String)) {
            return -1;
        }
        return super.lastIndexOf((String) obj);
    }

    @Override // com.oplus.aiunit.vision.ju4, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.remove((jy6) ((String) obj));
    }
}
