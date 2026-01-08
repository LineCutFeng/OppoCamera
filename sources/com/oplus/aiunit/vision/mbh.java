package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackBaseUIController.kt */
/* loaded from: classes9.dex */
public final class mbh extends Lambda implements Function0<String> {
    final /* synthetic */ a<a.b> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mbh(a<a.b> aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[asyncInflate] skip, isAttached=");
        sb.append(!Intrinsics.areEqual(this.this$0.j(), PhotoPlaybackSection.a.C0851a.f14455a));
        return sb.toString();
    }
}
