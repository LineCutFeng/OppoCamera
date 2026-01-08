package com.oplus.gallery.standard_lib.codec.drawable;

import android.os.Parcelable;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* compiled from: IHdrMetadataPack.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0000H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/standard_lib/codec/drawable/IHdrMetadataPack;", "Landroid/os/Parcelable;", TtmlNode.TAG_METADATA, "", "getMetadata", "()Ljava/lang/Object;", "copy", "getHdrType", "Lcom/oplus/gallery/standard_lib/codec/drawable/HdrImageType;", "size", "", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface IHdrMetadataPack extends Parcelable {
    IHdrMetadataPack copy();

    HdrImageType getHdrType();

    Object getMetadata();

    int size();
}
