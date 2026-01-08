package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.helper.a;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CloseCardCaseOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CloseCardCaseOperation$onRun$1", f = "CloseCardCaseOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCloseCardCaseOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloseCardCaseOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CloseCardCaseOperation$onRun$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
/* loaded from: classes8.dex */
public final class ad3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $moveFilePathList;
    int label;
    final /* synthetic */ cd3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ad3(List<fue> list, cd3 cd3, Continuation<? super ad3> continuation) {
        super(2, continuation);
        this.$moveFilePathList = list;
        this.this$0 = cd3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ad3(this.$moveFilePathList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WeakReference weakReference;
        Fragment fragment;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$moveFilePathList.isEmpty()) {
                gxc.m(this.this$0, null, null, null, false, 15);
                return Unit.INSTANCE;
            }
            Object obj2 = this.this$0.b.get("fragment_ref");
            Unit unit = null;
            String str = null;
            unit = null;
            unit = null;
            if (obj2 instanceof WeakReference) {
                weakReference = (WeakReference) obj2;
            } else {
                weakReference = null;
            }
            if (weakReference != null) {
                fragment = (Fragment) weakReference.get();
            } else {
                fragment = null;
            }
            if (fragment != null) {
                cd3 cd3 = this.this$0;
                List<fue> list = this.$moveFilePathList;
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    if (!(!activity.isFinishing())) {
                        activity = null;
                    }
                    if (activity != null) {
                        Intrinsics.checkNotNull(activity);
                        cd3.getClass();
                        er4.a aVar = new er4.a(activity);
                        int i = R$string.base_move_to;
                        zc3 zc3 = new DialogInterface.OnClickListener(list, cd3) { // from class: com.oplus.aiunit.vision.zc3
                            public final /* synthetic */ List b;
                            public final /* synthetic */ cd3 c;

                            {
                                this.b = r2;
                                this.c = r3;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i2) {
                                Fragment fragment2 = Fragment.this;
                                Intrinsics.checkNotNullParameter(fragment2, "$fragment");
                                List<fue> list2 = this.b;
                                Intrinsics.checkNotNullParameter(list2, "$moveFilePathList");
                                cd3 cd32 = this.c;
                                Intrinsics.checkNotNullParameter(cd32, "this$0");
                                Lazy<Integer> lazy = BottomMenuHelper.o;
                                fue fue = t1l.G1;
                                bd3 bd3 = new bd3(cd32);
                                Intrinsics.checkNotNullParameter(fragment2, "fragment");
                                Intrinsics.checkNotNullParameter(fue, "srcAlbumPath");
                                Intrinsics.checkNotNullParameter(list2, "paths");
                                int c = z1n.c(list2);
                                g9d g9d = new g9d();
                                Intrinsics.checkNotNullParameter(list2, "paths");
                                g9d.d = list2;
                                g9d.j = true;
                                g9d.e(fragment2);
                                g9d.g = c;
                                g9d.i = 2;
                                String fue2 = fue.toString();
                                Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                                Intrinsics.checkNotNullParameter(fue2, "albumSetPath");
                                g9d.f = fue2;
                                g9d.d(fragment2.getLifecycle());
                                jxc.f(25, g9d.a(), new a(bd3, list2), 8);
                            }
                        };
                        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                        cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) zc3);
                        cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
                        Object obj3 = cd3.b.get("dialog_title");
                        if (obj3 instanceof String) {
                            str = (String) obj3;
                        }
                        aVar.j(str);
                        aVar.e(false);
                        aVar.a().k();
                        unit = Unit.INSTANCE;
                    }
                }
            }
            if (unit == null) {
                gxc.m(this.this$0, "result_failed", null, null, false, 14);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ad3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
