package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.gm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class sm extends Lambda implements Function0<String> {
    final /* synthetic */ gm.i $decodeBitmapInfo;
    final /* synthetic */ Bitmap $requestedBitmap;
    final /* synthetic */ Ref.BooleanRef $shouldReleaseDecodedBitmap;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sm(long j, Ref.BooleanRef booleanRef, gm.i iVar, Bitmap bitmap) {
        super(0);
        this.$start = j;
        this.$shouldReleaseDecodedBitmap = booleanRef;
        this.$decodeBitmapInfo = iVar;
        this.$requestedBitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[resizeBitmap] consume=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", recycle=");
        sb.append(this.$shouldReleaseDecodedBitmap.element);
        sb.append(", ");
        zgl.a(this.$decodeBitmapInfo.f4642a, sb, 'x');
        rpb.a(this.$decodeBitmapInfo.f4642a, sb, "->");
        zgl.a(this.$requestedBitmap, sb, 'x');
        sb.append(this.$requestedBitmap.getHeight());
        return sb.toString();
    }
}
