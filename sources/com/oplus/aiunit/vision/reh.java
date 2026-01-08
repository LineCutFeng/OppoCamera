package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableKt;
import com.oplus.aiunit.vision.jeh;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerBeanUiId;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PmStickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerVM$loadStickerItems$2", f = "PmStickerVM.kt", i = {0}, l = {EventType.SCENE_MODE_FILE_UPLOAD}, m = "invokeSuspend", n = {"stickerItems"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nPmStickerVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PmStickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerVM$loadStickerItems$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n1#2:292\n1559#3:293\n1590#3,4:294\n*S KotlinDebug\n*F\n+ 1 PmStickerVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerVM$loadStickerItems$2\n*L\n216#1:293\n216#1:294,4\n*E\n"})
/* loaded from: classes10.dex */
public final class reh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ qeh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public reh(qeh qeh, Continuation<? super reh> continuation) {
        super(2, continuation);
        this.this$0 = qeh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new reh(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        List list;
        boolean z;
        Drawable drawable;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ArrayList a2 = tu4.a(obj);
            ArrayList arrayList = jeh.f5867a;
            CoroutineDispatcher io2 = Dispatchers.getIO();
            this.L$0 = a2;
            this.label = 1;
            obj2 = BuildersKt.withContext(io2, new keh(io2, null), this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = a2;
        } else if (i == 1) {
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!(!((List) obj2).isEmpty())) {
            obj2 = null;
        }
        List list2 = (List) obj2;
        if (list2 != null) {
            qeh qeh = this.this$0;
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            int i2 = 0;
            for (Object obj3 : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                jeh.a aVar = (jeh.a) obj3;
                if (i2 == 5) {
                    z = qeh.h;
                } else if (i2 != 6) {
                    z = true;
                } else {
                    z = qeh.i;
                }
                if (z) {
                    drawable = aVar.b;
                } else {
                    drawable = aVar.c;
                }
                if (drawable != null) {
                    bitmap = DrawableKt.toBitmap$default(drawable, ((Number) qeh.f.getValue()).intValue(), ((Number) qeh.f.getValue()).intValue(), null, 4, null);
                } else {
                    bitmap = null;
                }
                int i4 = aVar.f5868a;
                arrayList2.add(new heh(drawable, bitmap, z));
                i2 = i3;
            }
            Boxing.boxBoolean(list.addAll(arrayList2));
        }
        k8i<peh> k8i = this.this$0.o;
        if (k8i != null) {
            k8i.a(new peh(PmStickerBeanUiId.INIT, list));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((reh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
