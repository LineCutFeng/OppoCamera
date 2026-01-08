package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4551a;

    public /* synthetic */ gec(int i) {
        this.f4551a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4551a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            default:
                MediaInfo mediaInfo = (MediaInfo) obj;
                CpuFrequencyManager.Action action = muc.k;
                if (mediaInfo == null || !mediaInfo.mInVideo) {
                    return null;
                }
                fue c = t1l.M1.c(mediaInfo.mGalleryId);
                if (mediaInfo.mType == 3) {
                    return t1l.N1.c(mediaInfo.mGalleryId);
                }
                return c;
        }
    }
}
