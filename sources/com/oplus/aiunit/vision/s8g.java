package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class s8g extends Lambda implements Function0<String> {
    final /* synthetic */ String $focusPath;
    final /* synthetic */ String $hintPath;
    final /* synthetic */ boolean $isFromEditPhoto;
    final /* synthetic */ boolean $isThumbLineEnabled;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s8g(boolean z, boolean z2, String str, String str2) {
        super(0);
        this.$isFromEditPhoto = z;
        this.$isThumbLineEnabled = z2;
        this.$hintPath = str;
        this.$focusPath = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[suppressTopMenuIconShowIfNeed] no need to suppress top menu display, return. isFromEditPhoto = " + this.$isFromEditPhoto + ", isThumbLineEnabled = " + this.$isThumbLineEnabled + ", hintPath = " + this.$hintPath + ", focusPath = " + this.$focusPath;
    }
}
