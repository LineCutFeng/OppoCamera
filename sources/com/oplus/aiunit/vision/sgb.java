package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.search.data.CompositeData;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class sgb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9918a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sgb(Object obj, int i) {
        this.f9918a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f9918a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return sn4.a("getSubMediaSet, Exception = ", (Exception) obj);
            case 1:
                return GalleryOpenProvider.N((CompositeData) obj);
            default:
                CpuFrequencyManager.Action action = muc.k;
                return "[dealTakeCoverResult] oldCover=" + ((MediaInfo) obj);
        }
    }
}
