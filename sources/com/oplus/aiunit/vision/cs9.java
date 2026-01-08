package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageDrawableDataProcess.kt */
/* loaded from: classes10.dex */
public final class cs9 extends Lambda implements Function0<String> {
    final /* synthetic */ IAvSink.b $frame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cs9(IAvSink.b bVar) {
        super(0);
        this.$frame = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        IHdrMetadataPack metadata;
        Bitmap f;
        Bitmap f2;
        IHdrMetadataPack metadata2;
        HdrImageType hdrType;
        StringBuilder sb = new StringBuilder("[convertData], requestCode = ");
        sb.append(this.$frame.f);
        sb.append(", textureWidth = ");
        sb.append(this.$frame.b);
        sb.append(", textureHeight = ");
        sb.append(this.$frame.c);
        sb.append(", hdrImageType = ");
        rba rba = this.$frame.g;
        Object obj = null;
        sb.append((rba == null || (metadata2 = rba.getMetadata()) == null || (hdrType = metadata2.getHdrType()) == null) ? null : hdrType.name());
        sb.append(", gainBitmap.width = ");
        rba rba2 = this.$frame.g;
        sb.append((rba2 == null || (f2 = rba2.f()) == null) ? null : Integer.valueOf(f2.getWidth()));
        sb.append(", gainBitmap.height = ");
        rba rba3 = this.$frame.g;
        sb.append((rba3 == null || (f = rba3.f()) == null) ? null : Integer.valueOf(f.getHeight()));
        sb.append(", gainBitmap.metadata = ");
        rba rba4 = this.$frame.g;
        if (!(rba4 == null || (metadata = rba4.getMetadata()) == null)) {
            obj = metadata.getMetadata();
        }
        sb.append(obj);
        return sb.toString();
    }
}
