package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class ne9 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Bitmap> $compatSubBitmap;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $legacySubBitmap;
    final /* synthetic */ nc9 $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ne9(nc9 nc9, Ref.ObjectRef<Bitmap> objectRef, Ref.ObjectRef<Bitmap> objectRef2) {
        super(0);
        this.$state = nc9;
        this.$legacySubBitmap = objectRef;
        this.$compatSubBitmap = objectRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<decideMainAndSubImageData> done. state=");
        sb.append(this.$state);
        sb.append(". legacyNull?=");
        boolean z = true;
        sb.append(this.$legacySubBitmap.element == null);
        sb.append(", compatNull?=");
        if (this.$compatSubBitmap.element != null) {
            z = false;
        }
        return lg2.c(sb, z, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
