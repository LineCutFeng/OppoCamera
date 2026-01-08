package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIntelliFuncComponent.kt */
/* loaded from: classes9.dex */
public final class twf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoIntelliFuncComponent this$0;

    /* compiled from: PhotoIntelliFuncComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshFuncList, current must not visible";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public twf(PhotoIntelliFuncComponent photoIntelliFuncComponent) {
        super(0);
        this.this$0 = photoIntelliFuncComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c(this.this$0.g, 3, a.INSTANCE);
        FuncAdapter funcAdapter = this.this$0.c;
        if (funcAdapter != null) {
            funcAdapter.z(CollectionsKt.emptyList(), false);
        }
    }
}
