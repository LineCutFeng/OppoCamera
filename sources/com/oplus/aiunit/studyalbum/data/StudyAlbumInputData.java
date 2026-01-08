package com.oplus.aiunit.studyalbum.data;

import android.graphics.Bitmap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StudyAlbumInputData {
    private final Bitmap bitmap;
    private final int orientation;

    public StudyAlbumInputData() {
        this(null, 0, 3, null);
    }

    public static /* synthetic */ StudyAlbumInputData copy$default(StudyAlbumInputData studyAlbumInputData, Bitmap bitmap, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bitmap = studyAlbumInputData.bitmap;
        }
        if ((i2 & 2) != 0) {
            i = studyAlbumInputData.orientation;
        }
        return studyAlbumInputData.copy(bitmap, i);
    }

    public final Bitmap component1() {
        return this.bitmap;
    }

    public final int component2() {
        return this.orientation;
    }

    public final StudyAlbumInputData copy(Bitmap bitmap, int i) {
        return new StudyAlbumInputData(bitmap, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StudyAlbumInputData)) {
            return false;
        }
        StudyAlbumInputData studyAlbumInputData = (StudyAlbumInputData) obj;
        if (Intrinsics.areEqual(this.bitmap, studyAlbumInputData.bitmap) && this.orientation == studyAlbumInputData.orientation) {
            return true;
        }
        return false;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public int hashCode() {
        int i;
        Bitmap bitmap = this.bitmap;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        return Integer.hashCode(this.orientation) + (i * 31);
    }

    public String toString() {
        Bitmap bitmap = this.bitmap;
        int i = this.orientation;
        return "StudyAlbumInputData(bitmap=" + bitmap + ", orientation=" + i + ")";
    }

    public StudyAlbumInputData(Bitmap bitmap, int i) {
        this.bitmap = bitmap;
        this.orientation = i;
    }

    public /* synthetic */ StudyAlbumInputData(Bitmap bitmap, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bitmap, (i2 & 2) != 0 ? 0 : i);
    }
}
