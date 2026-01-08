package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiIDPhotoImagePack.kt */
/* loaded from: classes10.dex */
public final class q6f {

    /* renamed from: a  reason: collision with root package name */
    public final BeautyEntry f8831a;
    public final Map<BeautyEntry, Integer> b;
    public final int c;

    public q6f(BeautyEntry beautyEntry, LinkedHashMap linkedHashMap, int i) {
        this.f8831a = beautyEntry;
        this.b = linkedHashMap;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q6f)) {
            return false;
        }
        q6f q6f = (q6f) obj;
        if (Intrinsics.areEqual(this.f8831a, q6f.f8831a) && Intrinsics.areEqual(this.b, q6f.b) && this.c == q6f.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        BeautyEntry beautyEntry = this.f8831a;
        if (beautyEntry == null) {
            i = 0;
        } else {
            i = beautyEntry.hashCode();
        }
        int i3 = i * 31;
        Map<BeautyEntry, Integer> map = this.b;
        if (map != null) {
            i2 = map.hashCode();
        }
        return Integer.hashCode(this.c) + ((i3 + i2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoBeautyEntry(beautyEntry=");
        sb.append(this.f8831a);
        sb.append(", beautyEntryMap=");
        sb.append(this.b);
        sb.append(", centerPosition=");
        return kj1.a(sb, this.c, ')');
    }
}
