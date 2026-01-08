package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class a46 extends Lambda implements Function1<m76, Unit> {
    final /* synthetic */ EditShortcutAlbumSetViewModel $this_apply;
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "changeShortCut failed, badge anim will not execute ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a46(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(1);
        this.this$0 = editShortcutAlbumSetFragment;
        this.$this_apply = editShortcutAlbumSetViewModel;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r6 == null) goto L_0x0029;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0084  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.m76 r18) {
        /*
        // Method dump skipped, instructions count: 228
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a46.invoke(com.oplus.aiunit.vision.m76):void");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(m76 m76) {
        invoke(m76);
        return Unit.INSTANCE;
    }
}
