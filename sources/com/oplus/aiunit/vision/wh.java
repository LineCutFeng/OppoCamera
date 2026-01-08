package com.oplus.aiunit.vision;

import android.content.Context;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$drawable;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: AIUnitModelMenuItemViewUpdater.kt */
@SourceDebugExtension({"SMAP\nAIUnitModelMenuItemViewUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelMenuItemViewUpdater.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/AIUnitModelMenuItemViewUpdater\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,175:1\n29#2:176\n29#2:178\n81#3:177\n81#3:179\n*S KotlinDebug\n*F\n+ 1 AIUnitModelMenuItemViewUpdater.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/AIUnitModelMenuItemViewUpdater\n*L\n68#1:176\n70#1:178\n68#1:177\n70#1:179\n*E\n"})
/* loaded from: classes10.dex */
public final class wh extends bxc implements jh {
    public final Context c;
    public final q2d d;
    public boolean g;
    public h7a i;
    public w1a j;
    public final CompletableJob e = JobKt.Job$default((Job) null, 1, (Object) null);
    public final vh f = new vh(this);
    public final String h = "AIUnitModelMenuItemViewUpdater";

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCancel";
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.AIUnitModelMenuItemViewUpdater$onCancel$2", f = "AIUnitModelMenuItemViewUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ wh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(wh whVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = whVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                wh whVar = this.this$0;
                if (whVar.g) {
                    return Unit.INSTANCE;
                }
                w1a w1a = whVar.j;
                if (w1a != null) {
                    w1a.x7(whVar.c, whVar.f(), this.this$0);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $err;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$err = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFail, errorCode:" + this.$err;
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onInstall";
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<sl6, Unit> {
        public static final e INSTANCE = new e();

        public e() {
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
            sl6.setStatus(ItemStatus.INSTALLING);
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPrepare";
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<sl6, Unit> {
        public static final g INSTANCE = new g();

        public g() {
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
            sl6.setStatus(ItemStatus.LOADING);
            sl6.setLoadProgress(0.0f);
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<sl6, Unit> {
        final /* synthetic */ long $fullSize;
        final /* synthetic */ long $offsetSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j, long j2) {
            super(1);
            this.$offsetSize = j;
            this.$fullSize = j2;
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
            sl6.setStatus(ItemStatus.LOADING);
            sl6.setLoadProgress(((float) this.$offsetSize) / ((float) this.$fullSize));
            sl6.setOldLoadProgress(((float) this.$offsetSize) / ((float) this.$fullSize));
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSuccess";
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<sl6, Unit> {
        public static final j INSTANCE = new j();

        public j() {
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

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<sl6, Unit> {
        public static final k INSTANCE = new k();

        public k() {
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

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.AIUnitModelMenuItemViewUpdater$updateView$2", f = "AIUnitModelMenuItemViewUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ wh this$0;

        /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateView] job is not active, return";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(wh whVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = whVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.this$0, continuation);
            lVar.L$0 = obj;
            return lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive((CoroutineScope) this.L$0)) {
                    kg8.c(this.this$0.h, 3, a.INSTANCE);
                    return Unit.INSTANCE;
                }
                wh whVar = this.this$0;
                w1a w1a = whVar.j;
                if (w1a != null) {
                    w1a.x7(whVar.c, whVar.f(), this.this$0);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIUnitModelMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<sl6, Unit> {
        public static final m INSTANCE = new m();

        public m() {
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
    public wh(Context context, EditorMenuAdapter<sl6> editorMenuAdapter, q2d q2d) {
        super(editorMenuAdapter, q2d.f8788a);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorMenuAdapter, "adapter");
        Intrinsics.checkNotNullParameter(q2d, MapController.ITEM_LAYER_TAG);
        this.c = context;
        this.d = q2d;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final String b() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void c() {
        w1a w1a = this.j;
        if (w1a != null) {
            w1a.d2(f());
        }
        w1a w1a2 = this.j;
        if (w1a2 != null) {
            w1a2.close();
        }
        this.j = null;
        h7a h7a = this.i;
        if (h7a != null) {
            h7a.i8(this.d.b.b(), this.f);
        }
        h7a h7a2 = this.i;
        if (h7a2 != null) {
            h7a2.close();
        }
        this.i = null;
        Job.DefaultImpls.cancel$default((Job) this.e, (CancellationException) null, 1, (Object) null);
        this.g = true;
    }

    @Override // com.oplus.aiunit.vision.bxc
    public final void d() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        GalleryApplication galleryApplication2;
        Context context = this.c;
        Context applicationContext = context.getApplicationContext();
        AutoCloseable autoCloseable2 = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(w1a.class);
        } else {
            autoCloseable = null;
        }
        this.j = (w1a) autoCloseable;
        g();
        Context applicationContext2 = context.getApplicationContext();
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication2 = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication2 = null;
        }
        if (galleryApplication2 != null) {
            autoCloseable2 = galleryApplication2.a(h7a.class);
        }
        h7a h7a = (h7a) autoCloseable2;
        this.i = h7a;
        if (h7a != null) {
            h7a.Y7(this.d.b.b(), this.f);
        }
    }

    public final String f() {
        return this.d.b.g().a();
    }

    public final void g() {
        if (this.d.b.d().invoke().booleanValue()) {
            e(k.INSTANCE);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, this.e.plus(Dispatchers.getIO()), null, new l(this, null), 2, null);
            return;
        }
        e(m.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void onCancel() {
        kg8.i(this.h, a.INSTANCE, 2);
        if (this.d.b.d().invoke().booleanValue()) {
            e(xh.INSTANCE);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void onFail(int i2) {
        kg8.i(this.h, new c(i2), 2);
        if (this.d.b.d().invoke().booleanValue()) {
            e(xh.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void onInstall() {
        kg8.i(this.h, d.INSTANCE, 2);
        e(e.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void onPrepare(long j2, long j3) {
        kg8.i(this.h, f.INSTANCE, 2);
        e(g.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void onProgress(long j2, long j3, long j4) {
        if (j2 <= 0) {
            kg8.l(this.h, 3, "[onProgress] fullSize can't not less than 0", null);
        } else {
            e(new h(j3, j2));
        }
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void onSuccess(long j2, long j3, boolean z) {
        kg8.i(this.h, i.INSTANCE, 2);
        e(j.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.jh
    public final void onStart(long j2, long j3) {
    }
}
