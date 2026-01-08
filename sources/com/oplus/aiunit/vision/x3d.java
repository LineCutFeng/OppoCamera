package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.gallery.foundation.database.album.entry.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MoreAlbumSet.kt */
/* loaded from: classes8.dex */
public final class x3d extends Lambda implements Function0<String> {
    final /* synthetic */ shc $album;
    final /* synthetic */ a $albumEntry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x3d(shc shc, a aVar) {
        super(0);
        this.$album = shc;
        this.$albumEntry = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateRecycleAlbumCount:" + this.$album.l0() + "->" + this.$albumEntry.h + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$albumEntry.i;
    }
}
