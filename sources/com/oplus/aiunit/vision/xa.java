package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.photoeditor.R$drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateMenuItemViewUpdater.kt */
/* loaded from: classes10.dex */
public final class xa extends bxc {
    public final String c = "AIEliminateMenuItemViewUpdater";

    /* compiled from: AIEliminateMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<sl6, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sl6 sl6) {
            invoke(sl6);
            return Unit.INSTANCE;
        }

        public final void invoke(sl6 sl6) {
            Intrinsics.checkNotNullParameter(sl6, "it");
            sl6.setStatus(ItemStatus.READY_LOAD);
            sl6.setNonDefaultStatusIconResId(R$drawable.ic_editor_download);
        }
    }

    /* compiled from: AIEliminateMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<sl6, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sl6 sl6) {
            invoke(sl6);
            return Unit.INSTANCE;
        }

        public final void invoke(sl6 sl6) {
            Intrinsics.checkNotNullParameter(sl6, "it");
            sl6.setStatus(ItemStatus.DEFAULT);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public xa(com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter r3) {
        /*
            r2 = this;
            int r0 = com.oplus.aiunit.vision.so6.U
            java.lang.String r1 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            r2.<init>(r3, r0)
            java.lang.String r3 = "AIEliminateMenuItemViewUpdater"
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xa.<init>(com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter):void");
    }

    public static final void f(xa xaVar) {
        xaVar.getClass();
        if (bq4.e("is_need_download_ai_eliminate", false, 6)) {
            xaVar.e(ya.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final String b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void c() {
        ab.g.e = null;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void d() {
        ab abVar = ab.g;
        if (!bq4.e("is_need_download_ai_eliminate", false, 6)) {
            e(b.INSTANCE);
        } else if (!abVar.f) {
            e(a.INSTANCE);
            abVar.e = new sa(this);
        }
    }
}
