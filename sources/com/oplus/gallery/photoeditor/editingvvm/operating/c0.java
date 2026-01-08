package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.a0k;
import com.oplus.aiunit.vision.aee;
import com.oplus.aiunit.vision.bbn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lee;
import com.oplus.aiunit.vision.mgl;
import com.oplus.aiunit.vision.oa3;
import com.oplus.aiunit.vision.phi;
import com.oplus.aiunit.vision.xx6;
import com.oplus.aiunit.vision.yde;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$verifyRecordInvalid$1", f = "RecoverPreviewManager.kt", i = {}, l = {410, Const.TRANSFORM_CODE_OUTPUT_MAP_INDEX_INVALID, 431}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRecoverPreviewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$verifyRecordInvalid$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,998:1\n45#2,4:999\n*S KotlinDebug\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$verifyRecordInvalid$1\n*L\n414#1:999,4\n*E\n"})
/* loaded from: classes10.dex */
public final class c0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $createSuccess;
    final /* synthetic */ List<yde> $recordList;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[verifyRecordInvalid] create failed!";
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<yde> $recordList;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<? extends yde> list) {
            super(0);
            this.$recordList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[verifyRecordInvalid] records = ");
            List<yde> list = this.$recordList;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            return sb.toString();
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ RecoverPreviewManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecoverPreviewManager recoverPreviewManager) {
            super(0);
            this.this$0 = recoverPreviewManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[verifyRecordInvalid] checkResult = " + this.this$0.k;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z, RecoverPreviewManager recoverPreviewManager, List<? extends yde> list, Continuation<? super c0> continuation) {
        super(2, continuation);
        this.$createSuccess = z;
        this.this$0 = recoverPreviewManager;
        this.$recordList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c0 c0Var = new c0(this.$createSuccess, this.this$0, this.$recordList, continuation);
        c0Var.L$0 = obj;
        return c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        oa3 oa3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (!this.$createSuccess) {
                kg8.c("RecoverPreviewManager", 5, a.INSTANCE);
                this.this$0.k = new oa3(ResultCode.FAIL, CollectionsKt.emptyList());
                RecoverPreviewManager recoverPreviewManager = this.this$0;
                MutableSharedFlow<Integer> mutableSharedFlow = recoverPreviewManager.q;
                Integer boxInt = Boxing.boxInt(recoverPreviewManager.f);
                this.label = 1;
                if (mutableSharedFlow.emit(boxInt, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            List<yde> list = this.$recordList;
            if (list == null) {
                kg8.K("getOrLog", "getOrLog:  is null.", null);
                list = null;
            }
            if (list == null) {
                RecoverPreviewManager recoverPreviewManager2 = this.this$0;
                MutableSharedFlow<Integer> mutableSharedFlow2 = recoverPreviewManager2.q;
                Integer boxInt2 = Boxing.boxInt(recoverPreviewManager2.f);
                this.label = 2;
                if (mutableSharedFlow2.emit(boxInt2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            kg8.c("RecoverPreviewManager", 5, new b(this.$recordList));
            phi phi = new phi(list, this.this$0.b.b);
            CheckType checkType = CheckType.ALL_CHECK;
            Intrinsics.checkNotNullParameter(checkType, "type");
            ArrayList<aee> arrayList2 = phi.c;
            arrayList2.clear();
            int i2 = phi.a.f8511a[checkType.ordinal()];
            a0k a0k = phi.b;
            if (i2 == 1) {
                arrayList = CollectionsKt.arrayListOf(new mgl(a0k));
            } else if (i2 == 2) {
                arrayList = CollectionsKt.arrayListOf(new mgl(a0k), new bbn(), new xx6(a0k));
            } else {
                throw new NoWhenBranchMatchedException();
            }
            arrayList2.addAll(arrayList);
            RecoverPreviewManager recoverPreviewManager3 = this.this$0;
            List<yde> list2 = phi.f8510a;
            if (!list2.isEmpty()) {
                oa3 = new oa3(ResultCode.SUCCESS, list2);
                Iterator<aee> it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    oa3 = it.next().a(oa3.b);
                    if (oa3.f7956a == ResultCode.FAIL) {
                        kg8.b("RecoverOperatingRecordChecker", 5, "[check] check failed!");
                        break;
                    }
                }
            } else {
                kg8.b("RecoverOperatingRecordChecker", 5, "[check] return records isEmpty ");
                oa3 = new oa3(ResultCode.SUCCESS, list2);
            }
            recoverPreviewManager3.k = oa3;
            RecoverPreviewManager recoverPreviewManager4 = this.this$0;
            oa3 oa32 = recoverPreviewManager4.k;
            if (oa32 != null && oa32.f7956a == ResultCode.SUCCESS) {
                lee lee = recoverPreviewManager4.f14924a;
                lee.getClass();
                List<yde> list3 = oa32.b;
                Intrinsics.checkNotNullParameter(list3, "records");
                lee.c.addAll(list3);
            }
            kg8.c("RecoverPreviewManager", 5, new c(this.this$0));
            RecoverPreviewManager recoverPreviewManager5 = this.this$0;
            MutableSharedFlow<Integer> mutableSharedFlow3 = recoverPreviewManager5.q;
            Integer boxInt3 = Boxing.boxInt(recoverPreviewManager5.f);
            this.label = 3;
            if (mutableSharedFlow3.emit(boxInt3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else if (i == 3) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
