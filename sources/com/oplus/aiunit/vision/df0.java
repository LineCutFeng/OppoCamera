package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.foundation.database.trigger.operator.entry.CShotAlbum;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class df0 extends Lambda implements Function0<String> {
    final /* synthetic */ CShotAlbum $album;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public df0(CShotAlbum cShotAlbum) {
        super(0);
        this.$album = cShotAlbum;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateAlbumCountWhenInsert:classified " + this.$album.getOperationType() + ' ' + this.$album.getUpdateCount() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$album.getTotalCount();
    }
}
