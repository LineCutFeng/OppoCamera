package com.oplus.gallery.foundation.tracing;

import android.content.Context;
import android.util.Base64;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.tu4;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.tracing.a;
import com.oplus.gallery.foundation.tracing.track.Track;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;

/* compiled from: TrackLifecycleCallback.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.tracing.TrackLifecycleCallback$storeTracks$1", f = "TrackLifecycleCallback.kt", i = {0}, l = {126}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nTrackLifecycleCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackLifecycleCallback.kt\ncom/oplus/gallery/foundation/tracing/TrackLifecycleCallback$storeTracks$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,180:1\n1855#2:181\n1855#2,2:182\n1856#2:184\n*S KotlinDebug\n*F\n+ 1 TrackLifecycleCallback.kt\ncom/oplus/gallery/foundation/tracing/TrackLifecycleCallback$storeTracks$1\n*L\n120#1:181\n121#1:182,2\n120#1:184\n*E\n"})
/* loaded from: classes9.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, Continuation<? super b> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.this$0, continuation);
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Iterator it;
        BufferedOutputStream bufferedOutputStream;
        HashMap hashMap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            arrayList = tu4.a(obj);
            ynm ynm = kom.b;
            synchronized (ynm) {
                hashMap = new HashMap();
                Iterator it2 = ynm.f12637a.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    hashMap.put((KClass) entry.getKey(), new HashMap((Map) entry.getValue()));
                }
            }
            it = hashMap.values().iterator();
        } else if (i == 1) {
            it = (Iterator) this.L$1;
            arrayList = (ArrayList) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            for (Track track : ((Map) it.next()).values()) {
                if (track.getAutoSaveWhenLaunch()) {
                    arrayList.add(track);
                }
            }
            this.L$0 = arrayList;
            this.L$1 = it;
            this.label = 1;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.deleteFile(a.C0770a.a());
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        FileOutputStream openFileOutput = context2.openFileOutput(a.C0770a.a(), 0);
        Intrinsics.checkNotNullExpressionValue(openFileOutput, "openFileOutput(...)");
        if (openFileOutput instanceof BufferedOutputStream) {
            bufferedOutputStream = (BufferedOutputStream) openFileOutput;
        } else {
            bufferedOutputStream = new BufferedOutputStream(openFileOutput, 8192);
        }
        try {
            String json = this.this$0.d.toJson(arrayList);
            Intrinsics.checkNotNull(json);
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            bufferedOutputStream.write(Base64.encode(bytes, 2));
            bufferedOutputStream.flush();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedOutputStream, null);
            return Unit.INSTANCE;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
