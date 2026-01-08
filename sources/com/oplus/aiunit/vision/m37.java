package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EliminateSheet.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$onOperationalStackChange$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class m37 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $operation;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m37(y27 y27, Function0<Unit> function0, Continuation<? super m37> continuation) {
        super(2, continuation);
        this.this$0 = y27;
        this.$operation = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        m37 m37 = new m37(this.this$0, this.$operation, continuation);
        m37.L$0 = obj;
        return m37;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            xte f = this.this$0.c0().f();
            this.$operation.invoke();
            Bitmap g = this.this$0.c0().g();
            if (g != null) {
                y27 y27 = this.this$0;
                y27.l0(g);
                y27.X();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("EliminateSheet", "onOperationalStackChange error, bitmap is null", null);
            }
            y27 y272 = this.this$0;
            xte f2 = y272.c0().f();
            if (y272.F == EliminateType.PASSERBY) {
                if (f2 != null) {
                    if (f == null || f.c != f2.c) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : f2.b) {
                            if (((vkb) obj2).g) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Integer.valueOf(((vkb) it.next()).f11305a));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : f.b) {
                            if (((vkb) obj3).g) {
                                arrayList3.add(obj3);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(Integer.valueOf(((vkb) it2.next()).f11305a));
                        }
                        if (arrayList2.size() > arrayList4.size()) {
                            List minus = CollectionsKt.minus((Iterable) arrayList2, (Iterable) CollectionsKt.toSet(arrayList4));
                            if (!minus.isEmpty()) {
                                y27.j0(y272, PasserbyState.HIDE_LAYER, null, minus, 8);
                            }
                        } else {
                            List minus2 = CollectionsKt.minus((Iterable) arrayList4, (Iterable) CollectionsKt.toSet(arrayList2));
                            if (!minus2.isEmpty()) {
                                y27.j0(y272, PasserbyState.SHOW_LAYER, null, minus2, 8);
                            }
                        }
                    }
                }
                y272.i0(new j37(y272));
            }
            y27.j0(this.this$0, PasserbyState.HIDE_TIPS, null, null, 14);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m37) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
