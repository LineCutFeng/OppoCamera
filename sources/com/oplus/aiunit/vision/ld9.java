package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class ld9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $fileNameWithoutExt;
    final /* synthetic */ tt7 $folderFileParent;
    final /* synthetic */ String $saveFileStr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ld9(tt7 tt7, String str, String str2) {
        super(0);
        this.$folderFileParent = tt7;
        this.$fileNameWithoutExt = str;
        this.$saveFileStr = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getSaveFilePathStr> fileParent=" + this.$folderFileParent.f() + ", fileNameWithoutExt=" + this.$fileNameWithoutExt + ", saveFileStr=" + this.$saveFileStr;
    }
}
