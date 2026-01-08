package com.oplus.aiunit.studyalbum.request;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.oplus.aiunit.aikit.base.request.BaseRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
/* loaded from: classes7.dex */
public final class StudyAlbumRequest extends BaseRequest {
    private Bitmap bitmap;

    public StudyAlbumRequest() {
        this(null, 1, null);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public StudyAlbumRequest(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public /* synthetic */ StudyAlbumRequest(Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bitmap);
    }
}
