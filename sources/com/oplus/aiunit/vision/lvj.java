package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SendByAppsFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment$updateResolveInfo$2", f = "SendByAppsFragment.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class lvj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SendByAppsFragment this$0;

    /* compiled from: SendByAppsFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment$updateResolveInfo$2$1", f = "SendByAppsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ResolveInfo> $result;
        int label;
        final /* synthetic */ SendByAppsFragment this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends android.content.pm.ResolveInfo> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SendByAppsFragment sendByAppsFragment, List<? extends ResolveInfo> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = sendByAppsFragment;
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.L2(this.$result);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lvj(SendByAppsFragment sendByAppsFragment, Continuation<? super lvj> continuation) {
        super(2, continuation);
        this.this$0 = sendByAppsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lvj(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        PackageManager packageManager;
        ResolveInfo d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SendByAppsFragment sendByAppsFragment = this.this$0;
            Intent intent = sendByAppsFragment.G;
            if (intent == null) {
                kg8.K("SendByAppsFragment", "updateResolveInfo: originIntent is null", null);
                arrayList = new ArrayList();
            } else {
                Context context = sendByAppsFragment.getContext();
                if (context != null) {
                    packageManager = context.getPackageManager();
                } else {
                    packageManager = null;
                }
                if (packageManager == null) {
                    kg8.c("SendByAppsFragment", 3, hvj.INSTANCE);
                    arrayList = new ArrayList();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    boolean z = false;
                    List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                    Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
                    arrayList2.addAll(queryIntentActivities);
                    if (!((Boolean) sendByAppsFragment.O.getValue()).booleanValue()) {
                        Intent intent2 = sendByAppsFragment.G;
                        if (intent2 != null && a71.b(sendByAppsFragment.getContext())) {
                            int i2 = SendByNearbyShare.o;
                            Context requireContext = sendByAppsFragment.requireContext();
                            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                            ResolveInfo a2 = SendByNearbyShare.a.a(requireContext, intent2);
                            if (a2 != null) {
                                Iterator it = arrayList2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    ResolveInfo resolveInfo = (ResolveInfo) it.next();
                                    if (Intrinsics.areEqual(a2.activityInfo.name, resolveInfo.activityInfo.name)) {
                                        arrayList2.remove(resolveInfo);
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (((Boolean) sendByAppsFragment.P.getValue()).booleanValue()) {
                        Iterator it2 = arrayList2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (SendByAppsFragment.I2((ResolveInfo) it2.next())) {
                                    z = true;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (!z && (d = ShareUtils.d(sendByAppsFragment.G)) != null) {
                            arrayList2.add(d);
                        }
                    } else {
                        Iterator it3 = arrayList2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            ResolveInfo resolveInfo2 = (ResolveInfo) it3.next();
                            if (SendByAppsFragment.I2(resolveInfo2)) {
                                arrayList2.remove(resolveInfo2);
                                break;
                            }
                        }
                        ResolveInfo d2 = ShareUtils.d(sendByAppsFragment.G);
                        if (d2 != null) {
                            arrayList2.add(d2);
                        }
                    }
                    k6k.a(context, arrayList2);
                    arrayList = arrayList2;
                }
            }
            MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, arrayList, null);
            this.label = 1;
            if (BuildersKt.withContext(i3, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lvj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
