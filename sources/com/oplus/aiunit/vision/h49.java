package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.e49;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.Map;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class h49 implements MediaStoreScannerHelper.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineScope f4912a;
    public final /* synthetic */ GifSynthesisViewModel b;
    public final /* synthetic */ e49 c;

    public /* synthetic */ h49(CoroutineScope coroutineScope, GifSynthesisViewModel gifSynthesisViewModel, e49 e49) {
        this.f4912a = coroutineScope;
        this.b = gifSynthesisViewModel;
        this.c = e49;
    }

    @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.b
    public final void a(Map map) {
        e49.h.a.invokeSuspend$lambda$2(this.f4912a, this.b, this.c, map);
    }
}
