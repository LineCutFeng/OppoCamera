package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class qd0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $albumId;
    final /* synthetic */ String $albumPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qd0(int i, String str) {
        super(0);
        this.$albumId = i;
        this.$albumPath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getOrCreateVirtualAlbum: album is not found,create " + this.$albumId + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$albumPath;
    }
}
