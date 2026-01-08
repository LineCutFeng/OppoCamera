package com.oplus.aiunit.vision;

import java.util.Comparator;

/* compiled from: PipSelector.java */
/* loaded from: classes11.dex */
public final class qah implements Comparator<ipa> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(ipa ipa, ipa ipa2) {
        ipa ipa3 = ipa;
        ipa ipa4 = ipa2;
        if (ipa3.getTrackIndex() > ipa4.getTrackIndex()) {
            return 1;
        }
        if (ipa3.getTrackIndex() < ipa4.getTrackIndex()) {
            return -1;
        }
        return 0;
    }
}
