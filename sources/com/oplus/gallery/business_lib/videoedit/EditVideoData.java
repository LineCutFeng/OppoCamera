package com.oplus.gallery.business_lib.videoedit;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditVideoData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0010\u0018\u0000 (2\u00020\u0001:\u0001)B]\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b%\u0010&B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b \u0010\rR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b\"\u0010\u0011R\u0019\u0010#\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b$\u0010\r¨\u0006*"}, d2 = {"Lcom/oplus/gallery/business_lib/videoedit/EditVideoData;", "Landroid/os/Parcelable;", "", "describeContents", "Landroid/os/Parcel;", "parcel", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "", "uriPath", "Ljava/lang/String;", "getUriPath", "()Ljava/lang/String;", "duration", "I", "getDuration", "()I", "width", "getWidth", "height", "getHeight", "mediaHdrType", "getMediaHdrType", "mediaType", "getMediaType", "", "fileSize", "J", "getFileSize", "()J", "codecType", "getCodecType", "rotation", "getRotation", "mimeType", "getMimeType", "<init>", "(Ljava/lang/String;IIIIIJLjava/lang/String;ILjava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditVideoData implements Parcelable {
    public static final a CREATOR = new a();
    private final String codecType;
    private final int duration;
    private final long fileSize;
    private final int height;
    private final int mediaHdrType;
    private final int mediaType;
    private final String mimeType;
    private final int rotation;
    private final String uriPath;
    private final int width;

    /* compiled from: EditVideoData.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<EditVideoData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EditVideoData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditVideoData(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EditVideoData[] newArray(int i) {
            return new EditVideoData[i];
        }
    }

    public EditVideoData(String str, int i, int i2, int i3, int i4, int i5, long j, String str2, int i6, String str3) {
        Intrinsics.checkNotNullParameter(str, "uriPath");
        this.uriPath = str;
        this.duration = i;
        this.width = i2;
        this.height = i3;
        this.mediaHdrType = i4;
        this.mediaType = i5;
        this.fileSize = j;
        this.codecType = str2;
        this.rotation = i6;
        this.mimeType = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getCodecType() {
        return this.codecType;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMediaHdrType() {
        return this.mediaHdrType;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final String getUriPath() {
        return this.uriPath;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.uriPath);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.mediaHdrType);
        parcel.writeInt(this.mediaType);
        parcel.writeLong(this.fileSize);
        parcel.writeString(this.codecType);
        parcel.writeInt(this.rotation);
        parcel.writeString(this.mimeType);
    }

    public /* synthetic */ EditVideoData(String str, int i, int i2, int i3, int i4, int i5, long j, String str2, int i6, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, (i7 & 32) != 0 ? 0 : i5, j, str2, i6, str3);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditVideoData(android.os.Parcel r14) {
        /*
            r13 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = r14.readString()
            if (r0 != 0) goto L_0x000e
            java.lang.String r0 = ""
        L_0x000e:
            r2 = r0
            int r3 = r14.readInt()
            int r4 = r14.readInt()
            int r5 = r14.readInt()
            int r6 = r14.readInt()
            int r7 = r14.readInt()
            long r8 = r14.readLong()
            java.lang.String r10 = r14.readString()
            int r11 = r14.readInt()
            java.lang.String r12 = r14.readString()
            r1 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.videoedit.EditVideoData.<init>(android.os.Parcel):void");
    }
}
