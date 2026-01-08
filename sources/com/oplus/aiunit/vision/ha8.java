package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class ha8 extends Lambda implements Function0<String> {
    final /* synthetic */ int[] $outputSourceFormats;
    final /* synthetic */ int[] $outputSourceMapHeight;
    final /* synthetic */ int[] $outputSourceMapWidth;
    final /* synthetic */ int $outputSourceRoadMapCount;
    final /* synthetic */ int[] $outputSourceRoadMapIndex;
    final /* synthetic */ String[] $outputSourceRoadMapPackage;
    final /* synthetic */ String[] $outputSourceRoadMapSemantic;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ha8(int i, int[] iArr, String[] strArr, String[] strArr2, int[] iArr2, int[] iArr3, int[] iArr4) {
        super(0);
        this.$outputSourceRoadMapCount = i;
        this.$outputSourceRoadMapIndex = iArr;
        this.$outputSourceRoadMapSemantic = strArr;
        this.$outputSourceRoadMapPackage = strArr2;
        this.$outputSourceMapWidth = iArr2;
        this.$outputSourceMapHeight = iArr3;
        this.$outputSourceFormats = iArr4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str;
        StringBuilder sb = new StringBuilder("[prepareOutputResource] outputSourceRoadMapCount = ");
        sb.append(this.$outputSourceRoadMapCount);
        sb.append(", outputSourceRoadMapIndex = ");
        sb.append(this.$outputSourceRoadMapIndex);
        sb.append(", outputSourceRoadMapSemantic = ");
        String arrays = Arrays.toString(this.$outputSourceRoadMapSemantic);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(", outputSourceRoadMapPackage = ");
        String arrays2 = Arrays.toString(this.$outputSourceRoadMapPackage);
        Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
        sb.append(arrays2);
        sb.append(", outputSource(w*h): ");
        int[] iArr = this.$outputSourceMapWidth;
        String str2 = null;
        if (iArr != null) {
            str = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" * ");
        int[] iArr2 = this.$outputSourceMapHeight;
        if (iArr2 != null) {
            str2 = Arrays.toString(iArr2);
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        }
        sb.append(str2);
        sb.append(", outputSourceFormats: ");
        String arrays3 = Arrays.toString(this.$outputSourceFormats);
        Intrinsics.checkNotNullExpressionValue(arrays3, "toString(...)");
        sb.append(arrays3);
        return sb.toString();
    }
}
