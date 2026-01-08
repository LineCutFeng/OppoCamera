package com.oplus.aiunit.vision.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.lg2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageCloudResult.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/data/ImageCloudResult;", "", "result", "", "bitmap", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getResult", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImageCloudResult {

    /* renamed from: a  reason: collision with root package name */
    public final String f3177a;
    public final Bitmap b;

    public ImageCloudResult(String str, Bitmap bitmap) {
        this.f3177a = str;
        this.b = bitmap;
    }

    public static /* synthetic */ ImageCloudResult copy$default(ImageCloudResult imageCloudResult, String str, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageCloudResult.f3177a;
        }
        if ((i & 2) != 0) {
            bitmap = imageCloudResult.b;
        }
        return imageCloudResult.copy(str, bitmap);
    }

    public final String component1() {
        return this.f3177a;
    }

    public final Bitmap component2() {
        return this.b;
    }

    public final ImageCloudResult copy(String str, Bitmap bitmap) {
        return new ImageCloudResult(str, bitmap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageCloudResult)) {
            return false;
        }
        ImageCloudResult imageCloudResult = (ImageCloudResult) obj;
        if (Intrinsics.areEqual(this.f3177a, imageCloudResult.f3177a) && Intrinsics.areEqual(this.b, imageCloudResult.b)) {
            return true;
        }
        return false;
    }

    public final Bitmap getBitmap() {
        return this.b;
    }

    public final String getResult() {
        return this.f3177a;
    }

    public int hashCode() {
        int i;
        String str = this.f3177a;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = i * 31;
        Bitmap bitmap = this.b;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImageCloudResult(result=");
        sb.append(this.f3177a);
        sb.append(", bitmap=");
        return lg2.b(sb, this.b, ')');
    }
}
