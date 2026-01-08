package com.oplus.aiunit.vision;

/* compiled from: OLiveCacheEntry.kt */
/* loaded from: classes10.dex */
public final class god implements h16 {

    /* renamed from: a  reason: collision with root package name */
    public npd f4680a;
    public wod b;
    public Long c;

    public final String toString() {
        Long l;
        Long l2;
        StringBuilder sb = new StringBuilder("olivePhoto.coverTimeInUs=");
        npd npd = this.f4680a;
        Boolean bool = null;
        if (npd != null) {
            l = Long.valueOf(npd.i);
        } else {
            l = null;
        }
        sb.append(l);
        sb.append(", olivePhoto.primaryPhotoTimeInUs=");
        npd npd2 = this.f4680a;
        if (npd2 != null) {
            l2 = Long.valueOf(npd2.j);
        } else {
            l2 = null;
        }
        sb.append(l2);
        sb.append(", coverTimeMs=");
        sb.append(this.c);
        sb.append(", isCoverChanged = ");
        wod wod = this.b;
        if (wod != null) {
            bool = Boolean.valueOf(wod.a());
        }
        sb.append(bool);
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.h16
    public final void clear() {
    }
}
