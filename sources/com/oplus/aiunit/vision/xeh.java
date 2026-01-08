package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableKt;
import com.oplus.aiunit.vision.jeh;
import com.oplus.gallery.pictureeditorpage.app.pmsticker.PmStickerViewModel;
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

/* compiled from: PmStickerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.pmsticker.PmStickerViewModel$loadStickerItems$2", f = "PmStickerViewModel.kt", i = {0}, l = {77}, m = "invokeSuspend", n = {"stickerItems"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nPmStickerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PmStickerViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/pmsticker/PmStickerViewModel$loadStickerItems$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1#2:105\n1559#3:106\n1590#3,4:107\n*S KotlinDebug\n*F\n+ 1 PmStickerViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/pmsticker/PmStickerViewModel$loadStickerItems$2\n*L\n79#1:106\n79#1:107,4\n*E\n"})
/* loaded from: classes10.dex */
public final class xeh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<heh>>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PmStickerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xeh(PmStickerViewModel pmStickerViewModel, Continuation<? super xeh> continuation) {
        super(2, continuation);
        this.this$0 = pmStickerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xeh(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        boolean z;
        Drawable drawable;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ArrayList a2 = tu4.a(obj);
            ArrayList arrayList = jeh.f5867a;
            CoroutineDispatcher coroutineDispatcher = this.this$0.f15311a;
            this.L$0 = a2;
            this.label = 1;
            Object withContext = BuildersKt.withContext(coroutineDispatcher, new keh(coroutineDispatcher, null), this);
            if (withContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = a2;
            obj = withContext;
        } else if (i == 1) {
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!(!((List) obj).isEmpty())) {
            obj = null;
        }
        List list2 = (List) obj;
        if (list2 != null) {
            PmStickerViewModel pmStickerViewModel = this.this$0;
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            int i2 = 0;
            for (Object obj2 : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                jeh.a aVar = (jeh.a) obj2;
                if (i2 == 5) {
                    z = pmStickerViewModel.d;
                } else if (i2 != 6) {
                    z = true;
                } else {
                    z = pmStickerViewModel.e;
                }
                if (z) {
                    drawable = aVar.b;
                } else {
                    drawable = aVar.c;
                }
                if (drawable != null) {
                    bitmap = DrawableKt.toBitmap$default(drawable, ((Number) pmStickerViewModel.c.getValue()).intValue(), ((Number) pmStickerViewModel.c.getValue()).intValue(), null, 4, null);
                } else {
                    bitmap = null;
                }
                int i4 = aVar.f5868a;
                arrayList2.add(new heh(drawable, bitmap, z));
                i2 = i3;
            }
            Boxing.boxBoolean(list.addAll(arrayList2));
        }
        return list;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<heh>> continuation) {
        return ((xeh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
