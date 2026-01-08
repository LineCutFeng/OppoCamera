package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ssc;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemoriesAlbumModel.kt */
/* loaded from: classes9.dex */
public final class usc extends dh0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public usc(fue fue, String str, int i, String str2, int i2, boolean z) {
        super(fue, "/Memories/MemoriesAlbum", z);
        Intrinsics.checkNotNullParameter(fue, "path");
        shc mediaSet = getMediaSet();
        Intrinsics.checkNotNull(mediaSet, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.memories.set.MemoriesAlbum");
        ssc ssc = (ssc) mediaSet;
        if (ssc.y == null) {
            String str3 = fue.b;
            Intrinsics.checkNotNullExpressionValue(str3, "getSuffix(...)");
            int parseInt = Integer.parseInt(str3);
            Pattern pattern = m65.f7057a;
            ssc.d0(new ssc.a(parseInt, i, i2, str, str2, "local_media.datetaken DESC, local_media.media_id DESC", z));
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final String getDescription() {
        String str;
        shc mediaSet = getMediaSet();
        if (mediaSet != null) {
            str = mediaSet.G();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
