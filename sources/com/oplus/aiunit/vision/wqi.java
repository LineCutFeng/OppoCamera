package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.prk;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: RenameFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.RenameFileOperation$onRun$2", f = "RenameFileOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class wqi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ari this$0;

    /* compiled from: RenameFileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a implements prk.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f11815a;
        public final /* synthetic */ ari b;

        public a(String str, ari ari) {
            this.f11815a = str;
            this.b = ari;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            gxc.m(this.b, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, null), false, 10);
            this.b.n();
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            Object obj;
            if (str == null) {
                ari ari = this.b;
                kg8.K("MenuOperation", "onSaved, target name is null", null);
                gxc.m(ari, "result_invalid", null, null, false, 14);
                return;
            }
            boolean z = StringsKt__StringsJVMKt.equals$default(this.f11815a, str, false, 2, null);
            ari ari2 = this.b;
            if (z) {
                ari2.n();
                gxc.m(this.b, "result_invalid", null, null, false, 14);
                return;
            }
            qlc qlc = ari2.k;
            if (qlc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                qlc = null;
            }
            zj1 zj1 = new zj1();
            zj1.b = qlc.F();
            zj1.d = qlc.w();
            zj1.u = qlc.l;
            zj1.e = qlc.p();
            zj1.f = qlc.q();
            zj1.g = qlc.R();
            zj1.h = qlc.y();
            zj1.i = qlc.x();
            zj1.v = qlc.H();
            zj1.q = qlc.K();
            zj1.k = qlc.G();
            zj1.r = Long.valueOf(qlc.Q());
            zj1.s = qlc.u();
            zj1.l = qlc.n();
            zj1.m = qlc.s();
            zj1.j = qlc.r;
            zj1.w = qlc.s;
            zj1.x = qlc.v;
            if (qlc.O(1024) == 1024) {
                zj1.c = qlc.J();
            } else {
                zj1.c = str;
            }
            String x = com.oplus.gallery.standard_lib.file.utils.a.x(zj1.d, str);
            zj1.n = x;
            zj1.t = com.oplus.gallery.standard_lib.file.utils.a.m(x);
            if (new tt7(zj1.n).e()) {
                kg8.K("MenuOperation", "onSaved, file is exists", null);
                kim.g(R$string.base_rename_failed_file_already_exist);
                gxc.m(this.b, "result_failed", null, null, false, 14);
                return;
            }
            Intrinsics.checkNotNull(zj1);
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new zqi(zj1, ari2, null), 2, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                kg8.o("MenuOperation", "renameFileAndProcessResult", r11);
            }
            ari2.n();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wqi(ari ari, Continuation<? super wqi> continuation) {
        super(2, continuation);
        this.this$0 = ari;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wqi(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qlc qlc = this.this$0.k;
            Context context = null;
            if (qlc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
                qlc = null;
            }
            String z = com.oplus.gallery.standard_lib.file.utils.a.z(qlc.w());
            ari ari = this.this$0;
            prk.a aVar = new prk.a();
            Context context2 = ari.i;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            Intrinsics.checkNotNullParameter(context2, "context");
            aVar.b = context2;
            aVar.b(z);
            Context context3 = this.this$0.i;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            aVar.d(context3.getString(R$string.base_rename_photo));
            Context context4 = this.this$0.i;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context = context4;
            }
            aVar.c(context.getString(R$string.base_rename_edit_text_hint));
            aVar.g = Boxing.boxInt(R$string.base_rename_invalid_string);
            aVar.j = false;
            aVar.f8660a = new a(z, this.this$0);
            ari.l = aVar.a();
            prk prk = this.this$0.l;
            if (prk != null) {
                prk.c();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wqi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
