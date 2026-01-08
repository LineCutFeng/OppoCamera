package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.baidu.mapapi.SDKInitializer;
import com.heytap.cloudkit.libcommon.bean.io.CloudSliceStatus;

/* compiled from: CloudSliceFile.java */
@Entity(primaryKeys = {"file_task_id", "number"})
/* loaded from: classes6.dex */
public final class vq3 {
    @ColumnInfo(name = "file_task_id")

    /* renamed from: a  reason: collision with root package name */
    public final long f11374a;
    @ColumnInfo(name = "size")
    public final long b;
    @ColumnInfo(name = "number")
    public final int c;
    @ColumnInfo(name = "chunk_size")
    public final long d;
    @ColumnInfo(defaultValue = "0", name = "status")
    public int e = CloudSliceStatus.INIT.getStatus();
    @ColumnInfo(defaultValue = "0", name = SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE)
    public int f = 0;
    @ColumnInfo(defaultValue = "", name = "error_msg")
    public String g = "";

    public vq3(int i, long j, long j2, long j3) {
        this.f11374a = j;
        this.b = j2;
        this.c = i;
        this.d = j3;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("CloudSliceFile{fileTaskId=");
        sb.append(this.f11374a);
        sb.append(", sliceSize=");
        sb.append(this.b);
        sb.append(", sliceNumber=");
        sb.append(this.c);
        sb.append(", chunkSize=");
        sb.append(this.d);
        sb.append(", status=");
        return kj1.a(sb, this.e, '}');
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("CloudSliceFile{fileTaskId=");
        sb.append(this.f11374a);
        sb.append(", sliceSize=");
        sb.append(this.b);
        sb.append(", sliceNumber=");
        sb.append(this.c);
        sb.append(", chunkSize=");
        sb.append(this.d);
        sb.append(", status=");
        sb.append(this.e);
        sb.append(", errorCode=");
        sb.append(this.f);
        sb.append(", errorMsg='");
        return vdo.a(sb, this.g, "'}");
    }
}
