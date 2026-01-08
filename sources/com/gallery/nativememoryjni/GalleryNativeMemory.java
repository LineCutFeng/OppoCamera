package com.gallery.nativememoryjni;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes5.dex */
public final class GalleryNativeMemory {

    /* renamed from: a  reason: collision with root package name */
    public static final GalleryNativeMemory f1369a = new GalleryNativeMemory();

    static {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            System.loadLibrary("gallerymemoryjni");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            Log.e("GalleryNativeMemory", "loadLibrary gallerymemoryjni failed: " + r0);
        }
    }

    public final native long alloc(int i);

    public final native void copyBuff2ByteArray(long j, byte[] bArr);

    public final native void free(long j);

    public final native long getDirectBufferAddress(ByteBuffer byteBuffer);

    public final native long rgba2Yuv(Bitmap bitmap);

    public final native boolean yuv2Rgba(long j, Bitmap bitmap);
}
