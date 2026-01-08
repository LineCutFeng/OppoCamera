package com.oplus.aiunit.vision;

import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class nqj implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7724a;

    public /* synthetic */ nqj(int i) {
        this.f7724a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7724a) {
            case 0:
                if ((((Integer) obj).intValue() & PsExtractor.VIDEO_STREAM_MASK) != 0) {
                    return true;
                }
                return false;
            default:
                MediaInfo mediaInfo = (MediaInfo) obj;
                CpuFrequencyManager.Action action = muc.k;
                if (mediaInfo == null || !mediaInfo.mInVideo) {
                    return false;
                }
                return true;
        }
    }
}
