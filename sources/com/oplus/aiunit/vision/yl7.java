package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.vn6;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExtendDataSaveFileTask.kt */
/* loaded from: classes10.dex */
public final class yl7 extends gbj {
    public final bm7 A;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yl7(Context context, obj obj, jbj jbj, bm7 bm7, vn6.b bVar) {
        super(context, obj, jbj, bVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(obj, "saveFileTaskInfo");
        Intrinsics.checkNotNullParameter(jbj, "bitmapSupplier");
        Intrinsics.checkNotNullParameter(bm7, "extendDataWriters");
        Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
        this.A = bm7;
    }

    @Override // com.oplus.aiunit.vision.gbj, com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        super.a();
        while (true) {
            boolean z = true;
            for (aaa aaa : this.A.f2429a) {
                if (!z || !aaa.prepare()) {
                    z = false;
                }
            }
            return z;
        }
    }

    @Override // com.oplus.aiunit.vision.gbj
    public final long f(long j) {
        long j2 = 0;
        for (aaa aaa : this.A.f2429a) {
            j2 |= aaa.c();
        }
        return j | j2;
    }

    @Override // com.oplus.aiunit.vision.gbj
    public final boolean g(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int allocationByteCount = bitmap.getAllocationByteCount();
        int i = 0;
        for (aaa aaa : this.A.f2429a) {
            i += aaa.a();
        }
        return StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (long) (allocationByteCount + i));
    }

    @Override // com.oplus.aiunit.vision.gbj
    public final void m(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "fileUri");
        bm7 bm7 = this.A;
        bm7.getClass();
        Intrinsics.checkNotNullParameter(uri, "fileUri");
        for (aaa aaa : bm7.f2429a) {
            aaa.b(uri);
        }
    }
}
