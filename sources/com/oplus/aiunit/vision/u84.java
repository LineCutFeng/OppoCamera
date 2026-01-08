package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import com.oplus.aiunit.vision.q84;
import com.oplus.aiunit.vision.z84;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.support.dialog.R$style;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageExportViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.export.CollageExportViewBinder$bind$3$1$1$1", f = "CollageExportViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class u84 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1<Boolean, Unit> $finishShelf;
    final /* synthetic */ z84.a $it;
    final /* synthetic */ dk8 $notificationDisplayManager;
    final /* synthetic */ Function2<qlc, Uri, Unit> $onExportSuccess;
    final /* synthetic */ z84 $viewModel;
    int label;
    final /* synthetic */ x84 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.qlc, ? super android.net.Uri, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u84(x84 x84, Activity activity, z84 z84, z84.a aVar, Function2<? super qlc, ? super Uri, Unit> function2, Function1<? super Boolean, Unit> function1, dk8 dk8, Continuation<? super u84> continuation) {
        super(2, continuation);
        this.this$0 = x84;
        this.$activity = activity;
        this.$viewModel = z84;
        this.$it = aVar;
        this.$onExportSuccess = function2;
        this.$finishShelf = function1;
        this.$notificationDisplayManager = dk8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u84(this.this$0, this.$activity, this.$viewModel, this.$it, this.$onExportSuccess, this.$finishShelf, this.$notificationDisplayManager, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            x84 x84 = this.this$0;
            Activity activity = this.$activity;
            z84 z84 = this.$viewModel;
            z84.a aVar = this.$it;
            Function2<qlc, Uri, Unit> function2 = this.$onExportSuccess;
            Function1<Boolean, Unit> function1 = this.$finishShelf;
            dk8 dk8 = this.$notificationDisplayManager;
            x84.getClass();
            if (!activity.isFinishing()) {
                if (aVar instanceof z84.a.d) {
                    x84.a(activity, z84);
                } else {
                    boolean z = true;
                    if (aVar instanceof z84.a.C0594a) {
                        z84.a.C0594a aVar2 = (z84.a.C0594a) aVar;
                        h6i h6i = x84.f12007a;
                        if (h6i == null || !h6i.f()) {
                            z = false;
                        }
                        if (z) {
                            h6i.o(aVar2.f12882a);
                        }
                    } else if (aVar instanceof z84.a.e) {
                        z84.a.e eVar = (z84.a.e) aVar;
                        if (eVar.c == z84.e && !z84.f) {
                            z = false;
                        }
                        if (!z) {
                            h6i h6i2 = x84.f12007a;
                            if (h6i2 != null) {
                                h6i2.b();
                            }
                            z84.f12881a.H().c(0);
                            function2.invoke(eVar.b, eVar.f12886a);
                            function1.invoke(Boolean.TRUE);
                        } else {
                            bw7 bw7 = z84.d;
                            if (bw7 != null) {
                                z84.c(bw7);
                            }
                        }
                    } else if (aVar instanceof z84.a.b) {
                        m84 m84 = ((z84.a.b) aVar).f12883a;
                        if (m84 instanceof q84.i) {
                            dk8.e(new mcl(0, null, new w84(), true, Integer.valueOf(R$style.COUIAlertDialog_Bottom), Integer.valueOf(d0m.b()), 3));
                        } else if (m84 instanceof q84.c) {
                            int i = R$string.collage_export_failure_please_pause_video_application;
                            CollageViewModel collageViewModel = z84.f12881a;
                            qc4 J = collageViewModel.J();
                            String string = collageViewModel.getApplication().getString(i);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            J.c(string);
                        } else {
                            int i2 = com.oplus.gallery.basebiz.R$string.common_saving_failure;
                            CollageViewModel collageViewModel2 = z84.f12881a;
                            qc4 J2 = collageViewModel2.J();
                            String string2 = collageViewModel2.getApplication().getString(i2);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            J2.c(string2);
                        }
                        h6i h6i3 = x84.f12007a;
                        if (h6i3 != null) {
                            h6i3.b();
                        }
                    } else {
                        h6i h6i4 = x84.f12007a;
                        if (h6i4 != null) {
                            h6i4.b();
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u84) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
