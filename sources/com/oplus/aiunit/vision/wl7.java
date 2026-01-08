package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExtUnlockCameraAlbum.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.picture.set.ExtUnlockCameraAlbum$updateCache$1", f = "ExtUnlockCameraAlbum.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExtUnlockCameraAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtUnlockCameraAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtUnlockCameraAlbum$updateCache$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,511:1\n1855#2,2:512\n*S KotlinDebug\n*F\n+ 1 ExtUnlockCameraAlbum.kt\ncom/oplus/gallery/business_lib/model/data/picture/set/ExtUnlockCameraAlbum$updateCache$1\n*L\n229#1:512,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wl7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ v2a $cache;
    final /* synthetic */ Function0<Unit> $completeListener;
    final /* synthetic */ List<Pair<OperationType, Pair<ContentValues, ContentValues>>> $diffs;
    int label;

    /* compiled from: ExtUnlockCameraAlbum.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ v2a $cache;
        final /* synthetic */ Ref.BooleanRef $cacheChanged;
        final /* synthetic */ List<Pair<OperationType, Pair<ContentValues, ContentValues>>> $diffs;
        final /* synthetic */ long $startTime;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends kotlin.Pair<? extends com.oplus.gallery.foundation.database.trigger.operator.OperationType, kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, Ref.BooleanRef booleanRef, List<? extends Pair<? extends OperationType, Pair<ContentValues, ContentValues>>> list, v2a v2a) {
            super(0);
            this.$startTime = j;
            this.$cacheChanged = booleanRef;
            this.$diffs = list;
            this.$cache = v2a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updateCache] cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", cacheChanged:");
            sb.append(this.$cacheChanged.element);
            sb.append(" diffs:");
            nd5.a(this.$diffs, sb, " cacheCount:");
            sb.append(this.$cache.getItemCount());
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends kotlin.Pair<? extends com.oplus.gallery.foundation.database.trigger.operator.OperationType, kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wl7(List<? extends Pair<? extends OperationType, Pair<ContentValues, ContentValues>>> list, Function0<Unit> function0, v2a v2a, Continuation<? super wl7> continuation) {
        super(2, continuation);
        this.$diffs = list;
        this.$completeListener = function0;
        this.$cache = v2a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wl7(this.$diffs, this.$completeListener, this.$cache, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("ExtUnlockCameraAlbum.onChanged.updateCache");
            long currentTimeMillis = System.currentTimeMillis();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            v2a v2a = this.$cache;
            Iterator<T> it = this.$diffs.iterator();
            while (it.hasNext()) {
                if (v2a.d((Pair) it.next()) || booleanRef.element) {
                    z = true;
                } else {
                    z = false;
                }
                booleanRef.element = z;
            }
            this.$completeListener.invoke();
            kg8.c("ExtUnlockCameraAlbum", 3, new a(currentTimeMillis, booleanRef, this.$diffs, this.$cache));
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wl7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
