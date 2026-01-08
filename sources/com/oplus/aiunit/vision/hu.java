package com.oplus.aiunit.vision;

import androidx.media.MediaBrowserServiceCompat;
import java.util.HashMap;

/* compiled from: AddFavoritesActionBuilder.kt */
/* loaded from: classes8.dex */
public final class hu extends os {
    public qlc d;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(MediaBrowserServiceCompat.KEY_MEDIA_ITEM, this.d);
        return hashMap;
    }
}
