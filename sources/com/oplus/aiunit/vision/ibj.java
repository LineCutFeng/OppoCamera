package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.videoeditorpage.video.business.output.task.SaveType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutputData.kt */
/* loaded from: classes11.dex */
public final class ibj {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f5420a;
    public final SaveType b;
    public final tt7 c;
    public final int d;
    public final Integer e;
    public final IHdrMetadataPack f;
    public final boolean g;
    public final long h;
    public final Long i;

    public ibj(Uri uri, SaveType saveType, tt7 tt7, int i, Integer num, IHdrMetadataPack iHdrMetadataPack, boolean z, long j, Long l) {
        Intrinsics.checkNotNullParameter(uri, "sourceFileUri");
        this.f5420a = uri;
        this.b = saveType;
        this.c = tt7;
        this.d = i;
        this.e = num;
        this.f = iHdrMetadataPack;
        this.g = z;
        this.h = j;
        this.i = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ibj)) {
            return false;
        }
        ibj ibj = (ibj) obj;
        if (Intrinsics.areEqual(this.f5420a, ibj.f5420a) && this.b == ibj.b && Intrinsics.areEqual(this.c, ibj.c) && this.d == ibj.d && Intrinsics.areEqual(this.e, ibj.e) && Intrinsics.areEqual(this.f, ibj.f) && this.g == ibj.g && this.h == ibj.h && Intrinsics.areEqual(this.i, ibj.i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int hashCode = this.f5420a.hashCode() * 31;
        int i5 = 0;
        SaveType saveType = this.b;
        if (saveType == null) {
            i = 0;
        } else {
            i = saveType.hashCode();
        }
        int i6 = (hashCode + i) * 31;
        tt7 tt7 = this.c;
        if (tt7 == null) {
            i2 = 0;
        } else {
            i2 = tt7.hashCode();
        }
        int a2 = l65.a(this.d, (i6 + i2) * 31, 31);
        Integer num = this.e;
        if (num == null) {
            i3 = 0;
        } else {
            i3 = num.hashCode();
        }
        int i7 = (a2 + i3) * 31;
        IHdrMetadataPack iHdrMetadataPack = this.f;
        if (iHdrMetadataPack == null) {
            i4 = 0;
        } else {
            i4 = iHdrMetadataPack.hashCode();
        }
        int a3 = u8b.a(this.h, rd5.a(this.g, (i7 + i4) * 31, 31), 31);
        Long l = this.i;
        if (l != null) {
            i5 = l.hashCode();
        }
        return a3 + i5;
    }

    public final String toString() {
        return "SaveFileTaskData(sourceFileUri=" + this.f5420a + ", saveType=" + this.b + ", saveFile=" + this.c + ", sourceVideoType=" + this.d + ", targetVideoType=" + this.e + ", metaData=" + this.f + ", isMultiple=" + this.g + ", createTimeStamp=" + this.h + ", oliveFeatureFlag=" + this.i + ')';
    }
}
