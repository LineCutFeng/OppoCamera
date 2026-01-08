package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.PhotoSharedMediaSection;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoSharedMediaSection.kt */
/* loaded from: classes9.dex */
public final class dug extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoSharedMediaSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dug(PhotoSharedMediaSection photoSharedMediaSection) {
        super(0);
        this.this$0 = photoSharedMediaSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        nug Y = this.this$0.D().Y();
        Set<fue> set = this.this$0.D().Y().e;
        Y.getClass();
        Intrinsics.checkNotNullParameter(set, "selected");
        vtg vtg = Y.h;
        vtg.getClass();
        Intrinsics.checkNotNullParameter(set, "selected");
        vtg.h = false;
        Job unused = BuildersKt__Builders_commonKt.launch$default(vtg.c, Dispatchers.getIO(), null, new ztg(set, true, vtg, null), 2, null);
    }
}
