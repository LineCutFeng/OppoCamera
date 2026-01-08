package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MediaIdObserver.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.dataprocessor.MediaIdObserver$processUpdate$1", f = "MediaIdObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMediaIdObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaIdObserver.kt\ncom/oplus/gallery/basebiz/dataprocessor/MediaIdObserver$processUpdate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,65:1\n1855#2,2:66\n29#3:68\n81#4:69\n*S KotlinDebug\n*F\n+ 1 MediaIdObserver.kt\ncom/oplus/gallery/basebiz/dataprocessor/MediaIdObserver$processUpdate$1\n*L\n52#1:66,2\n61#1:68\n61#1:69\n*E\n"})
/* loaded from: classes8.dex */
public final class llc extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Pair<ContentValues, ContentValues>> $contentValuePairList;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public llc(List<Pair<ContentValues, ContentValues>> list, Continuation<? super llc> continuation) {
        super(2, continuation);
        this.$contentValuePairList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new llc(this.$contentValuePairList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        GalleryApplication galleryApplication;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = this.$contentValuePairList.iterator();
            while (true) {
                obj2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it.next();
                Long asLong = ((ContentValues) pair.getFirst()).getAsLong(GalleryOpenProvider.COLUMN_MEDIA_ID);
                ContentValues contentValues = (ContentValues) pair.getSecond();
                if (contentValues != null) {
                    obj2 = contentValues.getAsLong(GalleryOpenProvider.COLUMN_MEDIA_ID);
                }
                if (obj2 != null && !Intrinsics.areEqual(obj2, asLong)) {
                    Intrinsics.checkNotNull(asLong);
                    linkedHashMap.put(obj2, asLong);
                }
            }
            if (!linkedHashMap.isEmpty()) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    obj2 = galleryApplication.a(iea.class);
                }
                iea iea = (iea) obj2;
                if (iea != null) {
                    iea.g7(linkedHashMap);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((llc) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
