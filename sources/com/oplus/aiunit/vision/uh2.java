package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferEncoder.java */
/* loaded from: classes5.dex */
public final class uh2 implements l77<ByteBuffer> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.io.File, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.l77
    public final boolean b(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull uie uie) {
        try {
            zh2.d(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
