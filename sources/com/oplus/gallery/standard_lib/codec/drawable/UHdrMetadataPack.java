package com.oplus.gallery.standard_lib.codec.drawable;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IHdrMetadataPack.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/drawable/UHdrMetadataPack;", "Lcom/oplus/gallery/standard_lib/codec/drawable/IHdrMetadataPack;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "Lcom/oplus/gallery/standard_lib/codec/drawable/HdrImageType;", "getHdrType", "copy", "size", "", "toString", "Lcom/oplus/gallery/addon/graphics/UltraHdrInfo;", TtmlNode.TAG_METADATA, "Lcom/oplus/gallery/addon/graphics/UltraHdrInfo;", "getMetadata", "()Lcom/oplus/gallery/addon/graphics/UltraHdrInfo;", "<init>", "(Lcom/oplus/gallery/addon/graphics/UltraHdrInfo;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class UHdrMetadataPack implements IHdrMetadataPack {
    public static final a CREATOR = new a();
    private final UltraHdrInfo metadata;

    /* compiled from: IHdrMetadataPack.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Parcelable.Creator<UHdrMetadataPack> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final UHdrMetadataPack createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UHdrMetadataPack(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final UHdrMetadataPack[] newArray(int i) {
            return new UHdrMetadataPack[i];
        }
    }

    public UHdrMetadataPack(UltraHdrInfo ultraHdrInfo) {
        Intrinsics.checkNotNullParameter(ultraHdrInfo, TtmlNode.TAG_METADATA);
        this.metadata = ultraHdrInfo;
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public IHdrMetadataPack copy() {
        UltraHdrInfo metadata = getMetadata();
        float[] ratioMin = metadata.getRatioMin();
        float[] copyOf = Arrays.copyOf(ratioMin, ratioMin.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        float[] ratioMax = metadata.getRatioMax();
        float[] copyOf2 = Arrays.copyOf(ratioMax, ratioMax.length);
        Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
        float[] gamma = metadata.getGamma();
        float[] copyOf3 = Arrays.copyOf(gamma, gamma.length);
        Intrinsics.checkNotNullExpressionValue(copyOf3, "copyOf(...)");
        float[] epsilonSdr = metadata.getEpsilonSdr();
        float[] copyOf4 = Arrays.copyOf(epsilonSdr, epsilonSdr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf4, "copyOf(...)");
        float[] epsilonHdr = metadata.getEpsilonHdr();
        float[] copyOf5 = Arrays.copyOf(epsilonHdr, epsilonHdr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf5, "copyOf(...)");
        return new UHdrMetadataPack(UltraHdrInfo.copy$default(metadata, copyOf, copyOf2, copyOf3, copyOf4, copyOf5, 0.0f, 0.0f, 0.0f, 0, 0, 992, null));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public HdrImageType getHdrType() {
        return HdrImageType.UHDR;
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public UltraHdrInfo getMetadata() {
        return this.metadata;
    }

    @Override // com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack
    public int size() {
        return getMetadata().size();
    }

    @Override // java.lang.Object
    public String toString() {
        return "UHdrMetadataPack(metadata=" + getMetadata().toDetailString() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(getMetadata(), i);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UHdrMetadataPack(android.os.Parcel r2) {
        /*
            r1 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Class<com.oplus.gallery.addon.graphics.UltraHdrInfo> r0 = com.oplus.gallery.addon.graphics.UltraHdrInfo.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r2 = r2.readParcelable(r0)
            com.oplus.gallery.addon.graphics.UltraHdrInfo r2 = (com.oplus.gallery.addon.graphics.UltraHdrInfo) r2
            if (r2 != 0) goto L_0x0015
            com.oplus.gallery.addon.graphics.UltraHdrInfo r2 = com.oplus.gallery.addon.graphics.a.f13293a
        L_0x0015:
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack.<init>(android.os.Parcel):void");
    }
}
