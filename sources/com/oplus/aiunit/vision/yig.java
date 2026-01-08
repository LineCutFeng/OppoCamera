package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: PhotoPageDebugger.kt */
/* loaded from: classes8.dex */
public final class yig extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoItemViewData $it;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yig(int i, PhotoItemViewData photoItemViewData) {
        super(0);
        this.$slot = i;
        this.$it = photoItemViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadedFullImage-" + this.$slot + Soundex.SILENT_MARKER + this.$it.d;
    }
}
