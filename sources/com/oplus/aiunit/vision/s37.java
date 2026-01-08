package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EliminateSheet.kt */
@SourceDebugExtension({"SMAP\nEliminateSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$startEliminateIfNeed$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1027:1\n1#2:1028\n*E\n"})
/* loaded from: classes10.dex */
public final class s37 extends Lambda implements Function2<Boolean, EliminateState, Unit> {
    final /* synthetic */ boolean $isEliminateAllPasserby;
    final /* synthetic */ u17 $path;
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s37(y27 y27, u17 u17, boolean z) {
        super(2);
        this.this$0 = y27;
        this.$path = u17;
        this.$isEliminateAllPasserby = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, EliminateState eliminateState) {
        invoke(bool.booleanValue(), eliminateState);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, EliminateState eliminateState) {
        qre qre = null;
        if (z) {
            y27 y27 = this.this$0;
            u17 u17 = this.$path;
            boolean z2 = this.$isEliminateAllPasserby;
            rv2<qre, qre> c = y27.c0().c();
            qre peek = c != null ? c.peek() : null;
            if (peek != null && peek.c) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y27.e0(), tfj.i(Dispatchers.INSTANCE), null, new r37(y27, null), 2, null);
            }
            qlc qlc = y37.f12385a;
            y37.k = System.currentTimeMillis();
            y37.j++;
            y37.o = z2;
            if (y27.F != EliminateType.PASSERBY && y37.m) {
                y37.p++;
            }
            if (y27.g != null) {
                l9a d0 = y27.d0();
                yyl yyl = y27.g;
                Intrinsics.checkNotNullExpressionValue(yyl, "<get-postTexture>(...)");
                Bitmap f0 = y27.f0();
                Intrinsics.checkNotNullExpressionValue(f0, "<get-postBitmap>(...)");
                EliminateType eliminateType = y27.F;
                rv2<qre, qre> c2 = y27.c0().c();
                if (c2 != null) {
                    qre = c2.peek();
                }
                d0.a(yyl, f0, eliminateType, new t17(qre, null, u17, y27.c0().f(), z2), y27.C).execute();
                return;
            }
            kg8.o("EliminateSheet", "[startEliminate] error, postTexture is null", null);
        } else if (eliminateState != null) {
            this.this$0.k0(new v37(eliminateState, null, null, 510));
        }
    }
}
