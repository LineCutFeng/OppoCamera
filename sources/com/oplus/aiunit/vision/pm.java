package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class pm extends Lambda implements Function0<String> {
    final /* synthetic */ lu2 $cacheKey;
    final /* synthetic */ zu2 $cacheOptions;
    final /* synthetic */ Bitmap $it;
    final /* synthetic */ long $startTime;
    final /* synthetic */ gm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pm(long j, lu2 lu2, zu2 zu2, gm gmVar, Bitmap bitmap) {
        super(0);
        this.$startTime = j;
        this.$cacheKey = lu2;
        this.$cacheOptions = zu2;
        this.this$0 = gmVar;
        this.$it = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getBitmapFromGalleryThumbInfo] cost time=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", cacheKey:");
        sb.append(this.$cacheKey);
        sb.append(" cacheOptions:");
        sb.append(this.$cacheOptions);
        sb.append(' ');
        sb.append(this.this$0.c.a());
        sb.append(' ');
        Bitmap bitmap = this.$it;
        sb.append(bitmap != null ? a42.v(bitmap) : null);
        return sb.toString();
    }
}
