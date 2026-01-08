package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class cf9 extends Lambda implements Function0<String> {
    final /* synthetic */ AABBBox $aabbBox;
    final /* synthetic */ int $rotation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cf9(int i, AABBBox aABBBox) {
        super(0);
        this.$rotation = i;
        this.$aabbBox = aABBBox;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[rotateTextureAndCallback] rotation=" + this.$rotation + ", rotatedRect=" + this.$aabbBox.getOutBound() + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
