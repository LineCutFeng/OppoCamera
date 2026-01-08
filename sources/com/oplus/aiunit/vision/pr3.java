package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.framework.abilities.cloudsync.CloudStorageSpaceInfo;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: CloudSpaceUtils.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.cloudspace.CloudSpaceUtils$gotoCloudSpaceNotEnoughRemind$1", f = "CloudSpaceUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class pr3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pr3(AppCompatActivity appCompatActivity, Continuation<? super pr3> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pr3(this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Float f;
        Float f2;
        Integer num;
        Integer num2;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            p6n p = vs3.p(this.$activity);
            int i = p.e + p.f;
            AppCompatActivity appCompatActivity = this.$activity;
            po3.f8587a.getClass();
            Object b = po3.b("cloud_space_hint", "space_threshold", "", "cloud_service");
            if (!(b instanceof String) || TextUtils.isEmpty((CharSequence) b)) {
                f = null;
            } else {
                f = StringsKt.toFloatOrNull((String) b);
            }
            Object b2 = po3.b("cloud_space_hint", "hint_interval", "", "cloud_service");
            if (!(b2 instanceof String) || TextUtils.isEmpty((CharSequence) b2)) {
                f2 = null;
            } else {
                f2 = StringsKt.toFloatOrNull((String) b2);
            }
            if (f2 != null) {
                num = Integer.valueOf((int) f2.floatValue());
            } else {
                num = null;
            }
            if (f != null) {
                num2 = Integer.valueOf((int) f.floatValue());
            } else {
                num2 = null;
            }
            boolean z2 = false;
            if (num == null || num2 == null) {
                kg8.e("CloudSpaceUtils", "request cloud space param is null.", null);
            } else {
                long currentTimeMillis = (System.currentTimeMillis() - bq4.g("last_show_cloud_space_not_enough_tips_time", 0)) / TextUtil.ONE_DAY;
                String i2 = bq4.i("cloud_storage_space_info", null);
                CloudStorageSpaceInfo.Companion.getClass();
                CloudStorageSpaceInfo a2 = CloudStorageSpaceInfo.b.a(i2);
                if (a2 != null) {
                    int availableStorage = (int) (a2.getAvailableStorage() / 1048576);
                    if (availableStorage == Integer.MIN_VALUE || availableStorage >= num2.intValue()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    kg8.e("CloudSpaceUtils", "needShowCloudSpaceNotEnoughTips: timeDistance=" + currentTimeMillis + " hintInterval=" + num + " isCloudSpaceSizeNotEnough=" + z + " availableAmount=" + availableStorage + " spaceThreshold=" + num2, null);
                    if (bq4.e("is_region_cn", false, 4) && tr3.b(appCompatActivity) && currentTimeMillis > ((long) num.intValue()) && i > 0 && a2.getPageType() == 1 && z) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                AppCompatActivity appCompatActivity2 = this.$activity;
                do3 do3 = do3.f3355a;
                Intrinsics.checkNotNullParameter(appCompatActivity2, "activity");
                kg8.e("CloudPageHelper", "showCloudSpaceNotEnoughDialog", null);
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity2), null, null, new lo3(appCompatActivity2, i, null), 3, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pr3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
