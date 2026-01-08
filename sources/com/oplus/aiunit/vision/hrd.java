package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OPOldHiddenCollectionHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.oldhidden.OPOldHiddenCollectionHelper$clear$1", f = "OPOldHiddenCollectionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOPOldHiddenCollectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper$clear$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,953:1\n1#2:954\n*E\n"})
/* loaded from: classes8.dex */
public final class hrd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $force;
    int label;
    final /* synthetic */ zrd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hrd(boolean z, zrd zrd, Continuation<? super hrd> continuation) {
        super(2, continuation);
        this.$force = z;
        this.this$0 = zrd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hrd(this.$force, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                kg8.e("OPOldHiddenCollectionHelper", "[clear] force=" + this.$force, null);
                ContentValues contentValues = new ContentValues();
                contentValues.put(zrd.v, Boxing.boxInt(0));
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                SQLiteDatabase openDatabase = SQLiteDatabase.openDatabase(context.getDatabasePath("gallery.db").getPath(), null, 0);
                zrd zrd = this.this$0;
                boolean z = this.$force;
                openDatabase.update("media", contentValues, m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, zrd.a(zrd, z)) + " AND " + zrd.x, null);
                CloseableKt.closeFinally(openDatabase, null);
                this.this$0.h = 2;
                zrd.n(2);
            } catch (SQLException e) {
                kg8.o("OPOldHiddenCollectionHelper", "[clear] e : " + e, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hrd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
