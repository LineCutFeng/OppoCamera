package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: RenameFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.RenameFileOperation$renameFileAndProcessResult$1$1", f = "RenameFileOperation.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class zqi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ zj1 $backupEntry;
    final /* synthetic */ ari $this_runCatching;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zqi(zj1 zj1, ari ari, Continuation<? super zqi> continuation) {
        super(2, continuation);
        this.$backupEntry = zj1;
        this.$this_runCatching = ari;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.gallery.foundation.util.storage.OplusEnvironment$StorageType */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.foundation.util.storage.StorageLimitHelper$State */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void invokeSuspend$lambda$0(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, OplusEnvironment.StorageType storageType, StorageLimitHelper.State state) {
        Intrinsics.checkNotNull(storageType);
        objectRef.element = storageType;
        Intrinsics.checkNotNull(state);
        objectRef2.element = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zqi(this.$backupEntry, this.$this_runCatching, continuation);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, com.oplus.gallery.foundation.util.storage.OplusEnvironment$StorageType] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.oplus.gallery.foundation.util.storage.StorageLimitHelper$State] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            Ref.ObjectRef b = ou8.b(obj);
            b.element = OplusEnvironment.StorageType.PHONE_STORAGE;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = StorageLimitHelper.State.OK;
            ArrayList<zj1> arrayListOf = CollectionsKt.arrayListOf(this.$backupEntry);
            Context context = this.$this_runCatching.i;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            int i2 = new z8d(context, 2, new yqi(b, objectRef)).i(arrayListOf);
            if (i2 > 0) {
                e01.c().t("sync_incr", "sync_type_rename_file");
                Context context3 = this.$this_runCatching.i;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context2 = context3;
                }
                z8d.k(context2);
            }
            ari ari = this.$this_runCatching;
            OplusEnvironment.StorageType storageType = (OplusEnvironment.StorageType) b.element;
            this.label = 1;
            ari.getClass();
            Object withContext = BuildersKt.withContext(tfj.i(Dispatchers.INSTANCE), new xqi((StorageLimitHelper.State) objectRef.element, ari, storageType, i2, null), this);
            if (withContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                withContext = Unit.INSTANCE;
            }
            if (withContext == coroutine_suspended) {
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
        return ((zqi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
