package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pqi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;

/* compiled from: CopyToOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyToOperation$renameTask$1", f = "CopyToOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class aw4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $targetCustomAlbumName;
    int label;
    final /* synthetic */ zv4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aw4(zv4 zv4, String str, Continuation<? super aw4> continuation) {
        super(2, continuation);
        this.this$0 = zv4;
        this.$targetCustomAlbumName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new aw4(this.this$0, this.$targetCustomAlbumName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        shc shc;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            oj5 oj5 = oj5.k;
            String str = this.this$0.x;
            Intrinsics.checkNotNull(str);
            String g = oj5.g(str);
            ArrayList f = a.f(g);
            Intrinsics.checkNotNull(f);
            pqi.b.a(f, g, this.$targetCustomAlbumName, Calendar.getInstance().getTimeInMillis());
            if (!f.isEmpty()) {
                MediaObject f2 = fue.b(t1l.i0.toString() + IOUtils.DIR_SEPARATOR_UNIX + f.get(0)).f();
                if (f2 instanceof shc) {
                    shc = (shc) f2;
                } else {
                    shc = null;
                }
                if (shc != null) {
                    shc.a0();
                    e01.c().V(shc);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((aw4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
