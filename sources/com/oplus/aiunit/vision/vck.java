package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainActivity;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment;
import java.util.Date;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumHelper.kt */
/* loaded from: classes10.dex */
public final class vck {

    /* compiled from: SharedAlbumHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.util.SharedAlbumHelperKt$exitSharedAlbum$1$1", f = "SharedAlbumHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Fragment $this_apply;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$this_apply = fragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$this_apply, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            AlertDialog alertDialog;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AlertDialog alertDialog2 = sck.f9849a;
                if (alertDialog2 == null || !alertDialog2.isShowing()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && (alertDialog = sck.f9849a) != null) {
                    alertDialog.dismiss();
                }
                BaseActivity baseActivity = null;
                sck.f9849a = null;
                FragmentActivity activity = this.$this_apply.getActivity();
                if (activity instanceof BaseActivity) {
                    baseActivity = (BaseActivity) activity;
                }
                if (baseActivity != null) {
                    String name = SharedAlbumMainFragment.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    baseActivity.u(1, name);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void a(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        if (fragment.getActivity() instanceof SharedAlbumMainActivity) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragment), tfj.i(Dispatchers.INSTANCE), null, new a(fragment, null), 2, null);
    }

    public static final String b(long j, Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder();
        sb.append(DateUtils.formatDateTime(context, j, 524288));
        sb.append(' ');
        uam.k kVar = uam.f10726a;
        if (DateFormat.is24HourFormat(context)) {
            str = "Hm";
        } else {
            str = "hm";
        }
        sb.append(android.icu.text.DateFormat.getInstanceForSkeleton(str).format(new Date(j)));
        return sb.toString();
    }
}
