package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: CloudSyncTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper$onGalleryStart$2", f = "CloudSyncTrackHelper.kt", i = {0}, l = {411}, m = "invokeSuspend", n = {"context"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class ku3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    public ku3(Continuation<? super ku3> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ku3(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        boolean z;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            if (System.currentTimeMillis() - r8j.e(context2, null, "cloud_pref_file_list_last_time_static_key", 0) <= 43200000) {
                return Unit.INSTANCE;
            }
            this.L$0 = context2;
            this.label = 1;
            if (DelayKt.delay(5000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            context = context2;
        } else if (i2 == 1) {
            context = (Context) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        dhm.a(new ArrayList(), new ArrayList(), arrayList);
        StringBuilder sb = new StringBuilder("{");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.checkNotNull(str);
            String e = new oj5(str).e();
            if (e != null) {
                tt7 tt7 = new tt7(e);
                sb.append("{ Dir : ");
                sb.append(que.b.a(e));
                if (!tt7.e() || !tt7.p()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (tt7.u() == null) {
                        i = 0;
                    } else {
                        tt7[] u = tt7.u();
                        if (u != null) {
                            i = Integer.valueOf(u.length);
                        } else {
                            i = null;
                        }
                    }
                    String str2 = "bucket_id=" + a.e(e);
                    Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
                    int i3 = CloudSyncTrackHelper.i(0, str2);
                    String l = CloudSyncTrackHelper.l(str, CloudSyncTrackHelper.c);
                    String l2 = CloudSyncTrackHelper.l(str, CloudSyncTrackHelper.d);
                    sb.append(", File Count : ");
                    sb.append(i);
                    sb.append(", Media Count : ");
                    sb.append(i3);
                    sb.append(", Min Added Time : ");
                    sb.append(l);
                    sb.append(", Max Added Time : ");
                    sb.append(l2);
                    StringBuilder sb2 = new StringBuilder("[appendFileStatistic] dir : ");
                    sb2.append(e);
                    sb2.append("; fileCount=");
                    sb2.append(i);
                    sb2.append("; mediaCount=");
                    d3c.a(sb2, i3, "CloudSyncTrackHelper", null);
                } else {
                    sb.append(" [NOT_EXIST] ");
                }
                sb.append("}\n");
            }
        }
        sb.append("}");
        HashMap hashMap = new HashMap();
        hashMap.put("file_time_list_count", sb.toString());
        SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
        do1.b("2006014016", new pu3(hashMap));
        StringBuilder sb3 = new StringBuilder("[trackFileTimeLineList] spend : ");
        kg8 kg8 = kg8.f6299a;
        sb3.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("CloudSyncTrackHelper", sb3.toString(), null);
        r8j.k(context, null, "cloud_pref_file_list_last_time_static_key", System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ku3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
