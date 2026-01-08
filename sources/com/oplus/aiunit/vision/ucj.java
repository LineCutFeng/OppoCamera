package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.HashMap;

/* compiled from: SaveToStickerActionBuilder.kt */
/* loaded from: classes8.dex */
public final class ucj extends os {
    public String d;
    public Bitmap e;
    public Integer f;
    public Long g;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("action_save_to_sticker_file_path", this.d);
        hashMap.put("action_save_to_sticker_bitmap", this.e);
        hashMap.put("action_save_to_sticker_bitmap_rotate", this.f);
        hashMap.put("action_save_drag_to_sticker_request_time", this.g);
        return hashMap;
    }
}
