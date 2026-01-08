package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class k47 extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ d4a $effectUsage;
    final /* synthetic */ yde $record;
    final /* synthetic */ f47.b this$0;
    final /* synthetic */ f47 this$1;

    /* compiled from: EliminateVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ mp6 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mp6 mp6) {
            super(0);
            this.$it = mp6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestEliminate] onResult: " + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k47(f47.b bVar, f47 f47, yde yde, d4a d4a) {
        super(1);
        this.this$0 = bVar;
        this.this$1 = f47;
        this.$record = yde;
        this.$effectUsage = d4a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }

    public final void invoke(mp6 mp6) {
        EliminateState eliminateState;
        Intrinsics.checkNotNullParameter(mp6, "it");
        kg8.c("EliminateVM", 3, new a(mp6));
        f47.b bVar = this.this$0;
        bVar.i = false;
        if (mp6.c == 0) {
            if (this.this$1.z == EliminateType.PASSERBY) {
                yde yde = this.$record;
                f47.g.a aVar = bVar.n;
                if (aVar != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : aVar.b) {
                        if (!((Set) bVar.u.getValue()).contains(Integer.valueOf(((vkb) obj).f11305a))) {
                            arrayList.add(obj);
                        }
                    }
                    Intrinsics.checkNotNullParameter(arrayList, "layerInfos");
                    f47.g.a aVar2 = new f47.g.a(aVar.f3973a, arrayList);
                    bVar.n = aVar2;
                    String valueOf = String.valueOf(yde.hashCode());
                    f47.g gVar = bVar.o;
                    gVar.getClass();
                    Intrinsics.checkNotNullParameter(valueOf, "key");
                    Intrinsics.checkNotNullParameter(aVar2, "detectInfo");
                    kg8.c("PasserbyDetectInfoCache", 3, new h57(valueOf, aVar2));
                    gVar.f3972a.put(valueOf, aVar2);
                    bVar.D(false);
                    f47.a aVar3 = yde instanceof f47.a ? (f47.a) yde : null;
                    if (aVar3 != null) {
                        aVar3.i = !bVar.y();
                    }
                }
            }
            eliminateState = EliminateState.FINAL_RESULT;
        } else {
            this.this$1.f9810a.A();
            eliminateState = tnd.a(mp6.c);
        }
        if (eliminateState == EliminateState.FINAL_RESULT) {
            f47.b.s(this.this$0, true);
        }
        if (eliminateState.isFailed()) {
            this.this$0.j = null;
            s96.l(this.this$1, this.$record, false, 6);
            f47.b.s(this.this$0, false);
        }
        if (!this.this$0.k || eliminateState != EliminateState.CANCELED) {
            this.this$1.r(new w37(eliminateState, null, 0, 0, false, 30));
        }
        this.$effectUsage.h(Constant.IMME_KEY_RECOGNIZE_START, this.this$0.w);
        this.$effectUsage.h(Constant.IMME_KEY_RECOGNIZED_LAYER, this.this$0.x);
        this.$effectUsage.h(Constant.IMME_KEY_PRE_COMPLETE_LAYER, this.this$0.y);
        this.$effectUsage.h(Constant.IMME_KEY_COMPLETING_PROGRESS, this.this$0.z);
        this.$effectUsage.h(Constant.IMME_KEY_RECOGNIZE_IS_LAYER_SELECTED, this.this$0.A);
        this.$effectUsage.h(Constant.IMME_KEY_RECOGNIZE_FLAG_TYPE, this.this$0.B);
        this.$effectUsage.h(Constant.IMME_KEY_COMPLETE_RESPONSE_RESULT, this.this$0.C);
    }
}
