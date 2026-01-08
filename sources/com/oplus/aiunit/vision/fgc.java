package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.auto.common.BasicAnnotationProcessor;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fgc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4122a;

    public /* synthetic */ fgc(int i) {
        this.f4122a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4122a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return BasicAnnotationProcessor.d((BasicAnnotationProcessor.Step) obj);
            case 2:
                return Integer.valueOf(((qlc) obj).z());
            default:
                CpuFrequencyManager.Action action = muc.k;
                return String.valueOf(((MediaInfo) obj).mGalleryId);
        }
    }
}
