package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.o7h;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: JointHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.joint.JointHelper$onVideoImportResult$1", f = "JointHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class rcb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EditorActivity $editorActivity;
    final /* synthetic */ String[] $pathStrList;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rcb(EditorActivity editorActivity, String[] strArr, Continuation<? super rcb> continuation) {
        super(2, continuation);
        this.$editorActivity = editorActivity;
        this.$pathStrList = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rcb(this.$editorActivity, this.$pathStrList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ocb ocb = ocb.f7983a;
            EditorActivity editorActivity = this.$editorActivity;
            String[] strArr = this.$pathStrList;
            ocb.getClass();
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(fue.b(str));
            }
            List<qlc> filterNotNull = CollectionsKt.filterNotNull(fwb.j(arrayList, false));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterNotNull, 10));
            for (qlc qlc : filterNotNull) {
                o7h a2 = o7h.a.a(qlc);
                VideoEditorTrackerHelper.c(qlc, a2);
                arrayList2.add(a2);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorActivity), tfj.i(Dispatchers.INSTANCE), null, new pcb(tgn.e.a().g(arrayList2, new qcb(), null), arrayList2, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rcb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
