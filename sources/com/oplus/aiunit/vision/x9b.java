package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.b4a;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.beauty.data.InputFuncType;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: IpuBeautyProcessor.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.base.processor.ipubeauty.IpuBeautyProcessor$doBeauty$job$1$onRun$3", f = "IpuBeautyProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class x9b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<BeautyEntry, Integer> $beautyConfigMap;
    final /* synthetic */ boolean $doFaceDetect;
    final /* synthetic */ boolean $shouldCached;
    int label;
    final /* synthetic */ s9b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x9b(s9b s9b, boolean z, boolean z2, Map<BeautyEntry, Integer> map, Continuation<? super x9b> continuation) {
        super(2, continuation);
        this.this$0 = s9b;
        this.$doFaceDetect = z;
        this.$shouldCached = z2;
        this.$beautyConfigMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new x9b(this.this$0, this.$doFaceDetect, this.$shouldCached, this.$beautyConfigMap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        bh1 a2;
        d4a d4a;
        bh1 a3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            s9b s9b = this.this$0;
            boolean z = this.$doFaceDetect;
            boolean z2 = this.$shouldCached;
            Map map = this.$beautyConfigMap;
            if (s9b.k != null) {
                kg8.H("IpuBeautyProcessor", 3, new r9b(z, z2));
                s9b.p = z;
                if (z) {
                    map = new LinkedHashMap();
                }
                String str = s9b.s;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    BeautyEntry beautyEntry = (BeautyEntry) entry.getKey();
                    Integer num = (Integer) entry.getValue();
                    if (beautyEntry.i && num != null) {
                        int intValue = num.intValue();
                        kg8.c("IpuBeautyProcessor", 3, new z9b(beautyEntry, intValue));
                        arrayList.add(Integer.valueOf(intValue));
                    }
                }
                b02 b02 = new b02(Const.IPU_BEAUTY_CMD_RENDER, z, z2, t65.a(s9b.j, str, arrayList, InputFuncType.AI_PHOTO.getValue()), 1);
                AvEffect a4 = AvEffect.r.a(b02.e());
                if (a4 != null) {
                    a4a a4a = s9b.n;
                    if (a4a != null) {
                        if (z) {
                            q9b q9b = new q9b(b02, s9b);
                            c9a c9a = s9b.k;
                            if (c9a == null || (a3 = c9a.a()) == null) {
                                d4a = null;
                            } else {
                                d4a = b4a.a.c(a3, a4a, a4, false, q9b, 12);
                            }
                            s9b.o = d4a;
                        } else {
                            d4a d4a2 = s9b.o;
                            if (d4a2 != null) {
                                cab cab = new cab(b02, s9b);
                                c9a c9a2 = s9b.k;
                                if (!(c9a2 == null || (a2 = c9a2.a()) == null)) {
                                    b4a.a.d(a2, d4a2, false, cab, 6);
                                }
                            }
                        }
                    }
                } else {
                    throw new IllegalArgumentException("The special effect command you are currently operating does not exist");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((x9b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
