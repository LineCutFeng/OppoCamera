package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;

/* compiled from: GifDrawableEncoder.java */
/* loaded from: classes5.dex */
public final class i19 implements oxi<GifDrawable> {
    @Override // com.oplus.aiunit.vision.oxi
    @NonNull
    public final EncodeStrategy a(@NonNull uie uie) {
        return EncodeStrategy.SOURCE;
    }

    @Override // com.oplus.aiunit.vision.l77
    public final boolean b(@NonNull Object obj, @NonNull File file, @NonNull uie uie) {
        try {
            zh2.d(((GifDrawable) ((zwi) obj).get()).f1270a.f1271a.f1272a.getData().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
