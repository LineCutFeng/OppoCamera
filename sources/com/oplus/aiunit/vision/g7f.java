package com.oplus.aiunit.vision;

import android.view.MenuItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoBottomMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class g7f extends Lambda implements Function0<String> {
    final /* synthetic */ MenuItem $menuItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g7f(MenuItem menuItem) {
        super(0);
        this.$menuItem = menuItem;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getMenuIconView] Could not find icon view in view with id " + this.$menuItem.getItemId() + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
