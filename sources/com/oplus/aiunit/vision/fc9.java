package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class fc9 extends Lambda implements Function0<String> {
    final /* synthetic */ byte[] $compatData;
    final /* synthetic */ boolean $compatRes;
    final /* synthetic */ byte[] $legacyData;
    final /* synthetic */ boolean $legacyRes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fc9(boolean z, byte[] bArr, boolean z2, byte[] bArr2) {
        super(0);
        this.$legacyRes = z;
        this.$legacyData = bArr;
        this.$compatRes = z2;
        this.$compatData = bArr2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[resetSubImageDataTransaction] done. legacyRes=");
        sb.append(this.$legacyRes);
        sb.append(", legacyDataNull?=");
        boolean z = true;
        sb.append(this.$legacyData == null);
        sb.append(". compatRes=");
        sb.append(this.$compatRes);
        sb.append(", compatDataNull?=");
        if (this.$compatData != null) {
            z = false;
        }
        return lg2.c(sb, z, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
