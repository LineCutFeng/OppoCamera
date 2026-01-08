package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuExecutor.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuExecutor.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuExecutor$diffedFocusViewDataCollector$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1855#2,2:448\n*S KotlinDebug\n*F\n+ 1 PhotoMenuExecutor.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuExecutor$diffedFocusViewDataCollector$1$2\n*L\n381#1:448,2\n*E\n"})
/* loaded from: classes8.dex */
public final class f9g extends Lambda implements Function0<Unit> {
    final /* synthetic */ jj5 $diff;
    final /* synthetic */ k9g this$0;

    /* compiled from: PhotoMenuExecutor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[focusViewDataObserver] diff.oldItem is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f9g(jj5 jj5, k9g k9g) {
        super(0);
        this.$diff = jj5;
        this.this$0 = k9g;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        jj5 jj5 = this.$diff;
        if ((jj5 != null ? jj5.f5920a : null) == null) {
            kg8.z("PhotoMenuExecutor", null, a.INSTANCE);
            return;
        }
        for (j3g j3g : this.this$0.c) {
            j3g.m(jj5);
        }
    }
}
