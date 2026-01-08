package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.standard_lib.codec.videoframe.OptionFlag;
import java.io.Closeable;
import java.io.FileDescriptor;

/* compiled from: VideoThumbnailDecoder.kt */
/* loaded from: classes10.dex */
public abstract class uin implements Closeable {
    public dsa a(int i) {
        return c(i, 0);
    }

    public abstract dsa c(int i, long j);

    public abstract dsa k(long j, int i, OptionFlag optionFlag);

    public abstract boolean m();

    public abstract void n(int i);

    public abstract void setDataSource(Context context, Uri uri);

    public abstract void setDataSource(FileDescriptor fileDescriptor);

    public abstract void setDataSource(FileDescriptor fileDescriptor, long j, long j2);

    public abstract void setDataSource(String str);
}
