package com.oplus.gallery.framework.editingability.cache;

import android.graphics.Bitmap;
import java.io.Serializable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

/* compiled from: Content.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b`\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/editingability/cache/IContent;", "Ljava/io/Serializable;", "", "", "getContentSize", "Landroid/graphics/Bitmap;", "getBitmap", "", "getByteArray", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public interface IContent extends Serializable {
    Bitmap getBitmap();

    byte[] getByteArray();

    /* synthetic */ ReentrantLock getContentLock();

    int getContentSize();
}
