package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class xb9 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $byteArrOverallSize;
    final /* synthetic */ List<byte[]> $extraFrameDataArray;
    final /* synthetic */ int $frameNum;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xb9(int i, List<byte[]> list, Ref.LongRef longRef) {
        super(0);
        this.$frameNum = i;
        this.$extraFrameDataArray = list;
        this.$byteArrOverallSize = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[parseExtraFrameImageData] parseResult: frameNum= ");
        sb.append(this.$frameNum);
        sb.append(", extraFrameDataArray.size=");
        nd5.a(this.$extraFrameDataArray, sb, ". overallSize=");
        return mu7.a(sb, this.$byteArrOverallSize.element, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
