package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.detect.DetectAlgo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DetectingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$detectingAllRep$1$onEmptyReply$1", f = "DetectingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class wg5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vg5 this$0;

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ioa, Boolean> {
        final /* synthetic */ vg5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vg5 vg5) {
            super(1);
            this.this$0 = vg5;
        }

        public final Boolean invoke(ioa ioa) {
            Map.Entry<yde, d4a> entry;
            AvEffect c;
            boolean z;
            Intrinsics.checkNotNullParameter(ioa, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            kg8.b("DetectingVM", 3, "[detectingAllRep] subscribeUntilConsumed , texture:" + ioa);
            vg5 vg5 = this.this$0;
            if (!vg5.e) {
                xpa xpa = vg5.c;
                boolean z2 = true;
                if (xpa != null && i4f.a(xpa)) {
                    kg8.b("DetectingVM", 3, "[detectIfNecessary] specific page.");
                } else if (!(ioa instanceof yah)) {
                    kg8.b("DetectingVM", 3, "[detectIfNecessary] invalid texture.");
                } else {
                    a0k a0k = vg5.f9810a.b;
                    int i = ((yah) ioa).q;
                    Iterator<Map.Entry<yde, d4a>> it = a0k.g.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            entry = null;
                            break;
                        }
                        entry = it.next();
                        if (entry.getValue().b() == i) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            break;
                        }
                    }
                    d4a value = entry != null ? entry.getValue() : null;
                    t58.c(new StringBuilder("[detectIfNecessary] detect triggered, effectName = "), (value == null || (c = value.c()) == null) ? null : c.b(), "DetectingVM", 3);
                    AvEffect c2 = value != null ? value.c() : null;
                    if (!Intrinsics.areEqual(c2, AvEffect.z.f14127a)) {
                        z2 = Intrinsics.areEqual(c2, AvEffect.v.f14123a);
                    }
                    if (z2) {
                        vg5.q(ioa, new og5(vg5));
                    } else {
                        LinkedHashMap linkedHashMap = vg5.f;
                        if (!linkedHashMap.containsKey(DetectAlgo.DETECT_SCANNING)) {
                            vg5.q(ioa, new pg5(vg5));
                        }
                        if (!linkedHashMap.containsKey(DetectAlgo.DETECT_BEAUTY)) {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(vg5, Dispatchers.getIO(), null, new qg5(vg5, null), 2, null);
                        }
                    }
                }
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wg5(vg5 vg5, Continuation<? super wg5> continuation) {
        super(2, continuation);
        this.this$0 = vg5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wg5(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            vg5 vg5 = this.this$0;
            xpa xpa = vg5.c;
            if (xpa != null) {
                han.m(xpa, "Pipeline/MainTexture", true, new a(vg5));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wg5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
