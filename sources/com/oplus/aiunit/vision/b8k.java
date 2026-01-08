package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.provider.Settings;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$updateSharePinnedData$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nShareInnerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$updateSharePinnedData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1262:1\n1855#2,2:1263\n*S KotlinDebug\n*F\n+ 1 ShareInnerViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/ShareInnerViewModel$updateSharePinnedData$1\n*L\n1082#1:1263,2\n*E\n"})
/* loaded from: classes10.dex */
public final class b8k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b8k(ShareInnerViewModel shareInnerViewModel, Continuation<? super b8k> continuation) {
        super(2, continuation);
        this.this$0 = shareInnerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b8k(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ArrayList a2 = tu4.a(obj);
            Iterator it = this.this$0.d0.iterator();
            while (it.hasNext()) {
                a2.add(((l26) it.next()).f6593a);
            }
            Context context = this.this$0.getContext();
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(a2, "resolveInfoList");
            ArrayList arrayList = new ArrayList();
            Iterator it2 = a2.iterator();
            while (it2.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it2.next()).activityInfo;
                String flattenToShortString = new ComponentName(activityInfo.packageName, activityInfo.name).flattenToShortString();
                Intrinsics.checkNotNullExpressionValue(flattenToShortString, "flattenToShortString(...)");
                arrayList.add(flattenToShortString);
            }
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i == size - 1) {
                    sb.append((String) arrayList.get(i));
                } else {
                    sb.append((String) arrayList.get(i));
                    sb.append(';');
                }
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            Settings.Secure.putString(context.getContentResolver(), "gallery_pin_list", sb2);
            kg8.c("ShareUtils", 3, new q9k(arrayList));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b8k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
