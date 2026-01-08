package com.oplus.gallery.photoeditor.editingvvm.aibesttake;

import android.content.Context;
import android.content.IntentFilter;
import com.oplus.aiunit.vision.bxc;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.v1;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.photoeditor.R$id;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeMenuItemViewUpdater.kt */
/* loaded from: classes10.dex */
public final class AIBestTakeMenuItemViewUpdater extends bxc {
    public final Context c;
    public final String d = "AIBestTakeMenuItemViewUpdater";
    public final Lazy e = LazyKt.lazy(a.INSTANCE);
    public final AIBestTakeMenuItemViewUpdater$pendingActionReceiver$1 f = new AIBestTakeMenuItemViewUpdater$pendingActionReceiver$1(this);

    /* compiled from: AIBestTakeMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<IScanDM> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final IScanDM invoke() {
            return e01.i();
        }
    }

    /* compiled from: AIBestTakeMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<sl6, Unit> {
        final /* synthetic */ int $progress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(1);
            this.$progress = i;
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
            sl6.setStatus(ItemStatus.SCANNING);
            float f = (float) 100;
            sl6.setLoadProgress(((float) this.$progress) / f);
            sl6.setOldLoadProgress(((float) this.$progress) / f);
        }
    }

    /* compiled from: AIBestTakeMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<sl6, Unit> {
        public static final c INSTANCE = new c();

        public c() {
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

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIBestTakeMenuItemViewUpdater(Context context, EditorMenuAdapter<sl6> editorMenuAdapter) {
        super(editorMenuAdapter, R$id.strategy_ai_best_take);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorMenuAdapter, "adapter");
        this.c = context;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final String b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void c() {
        kg8.c(this.d, 3, v1.INSTANCE);
        nf2 nf2 = nf2.f7573a;
        Context applicationContext = this.c.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        nf2.getClass();
        nf2.i(applicationContext, this.f);
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void d() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_pending_action");
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_manual_pending_action");
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_success_action");
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_loading_action");
        nf2 nf2 = nf2.f7573a;
        Context applicationContext = this.c.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        nf2.getClass();
        nf2.f(applicationContext, this.f, intentFilter, "com.oppo.gallery3d.self.component.safe.permission");
        int H = ((IScanDM) this.e.getValue()).H();
        if (H > -1) {
            e(new b(H));
        } else {
            e(c.INSTANCE);
        }
    }
}
