package com.oplus.gallery.standard_lib.codec.drawable;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IHdrMetadataPack.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0001H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/drawable/LHdrMetadataPack;", "Lcom/oplus/gallery/standard_lib/codec/drawable/IHdrMetadataPack;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "copy", "size", "Lcom/oplus/gallery/standard_lib/codec/drawable/HdrImageType;", "getHdrType", "", "toString", "", TtmlNode.TAG_METADATA, "[B", "getMetadata", "()[B", "<init>", "([B)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LHdrMetadataPack implements IHdrMetadataPack {
    public static final a CREATOR = new a();
    private final byte[] metadata;

    /* compiled from: IHdrMetadataPack.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Parcelable.Creator<LHdrMetadataPack> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final LHdrMetadataPack createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LHdrMetadataPack(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final LHdrMetadataPack[] newArray(int i) {
            return new LHdrMetadataPack[i];
        }
    }

    public LHdrMetadataPack(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, TtmlNode.TAG_METADATA);
        this.metadata = bArr;
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public IHdrMetadataPack copy() {
        byte[] metadata = getMetadata();
        byte[] copyOf = Arrays.copyOf(metadata, metadata.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return new LHdrMetadataPack(copyOf);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public HdrImageType getHdrType() {
        return HdrImageType.LHDR;
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public int size() {
        return getMetadata().length;
    }

    @Override // java.lang.Object
    public String toString() {
        return "LHdrMetadataPack(metadata=" + getMetadata() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByteArray(getMetadata());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public LHdrMetadataPack(android.os.Parcel r2) {
        /*
            r1 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            byte[] r2 = r2.createByteArray()
            if (r2 != 0) goto L_0x000e
            r2 = 0
            byte[] r2 = new byte[r2]
        L_0x000e:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack.<init>(android.os.Parcel):void");
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public byte[] getMetadata() {
        return this.metadata;
    }
}
