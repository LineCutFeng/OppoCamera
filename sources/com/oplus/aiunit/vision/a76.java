package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class a76 extends Lambda implements Function0<String> {
    final /* synthetic */ int $albumId;
    final /* synthetic */ EditGroupType $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a76(int i, EditGroupType editGroupType) {
        super(0);
        this.$albumId = i;
        this.$type = editGroupType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "mixUserAndFooterData fail, not find albumId " + this.$albumId + " in list, type=" + this.$type;
    }
}
