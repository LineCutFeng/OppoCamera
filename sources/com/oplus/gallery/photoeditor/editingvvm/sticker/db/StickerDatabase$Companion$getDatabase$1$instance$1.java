package com.oplus.gallery.photoeditor.editingvvm.sticker.db;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: StickerDatabase.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/sticker/db/StickerDatabase$Companion$getDatabase$1$instance$1", "Landroidx/room/RoomDatabase$Callback;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerDatabase$Companion$getDatabase$1$instance$1 extends RoomDatabase.Callback {

    /* compiled from: StickerDatabase.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase$Companion$getDatabase$1$instance$1$onOpen$1", f = "StickerDatabase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                StickerDatabase.Companion companion = StickerDatabase.f15028a;
                String a2 = vdo.a(new StringBuilder(), tt7.c, MeicamStickerEffect.JSON_TYPE_NAME);
                StringBuilder sb = new StringBuilder();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                sb.append(context.getFilesDir());
                sb.append(a2);
                String sb2 = sb.toString();
                if (!bq4.e("need_delete_sticker_file_lower_than_version3", false, 6)) {
                    if (!pv7.w(sb2)) {
                        kg8.e("StickerDatabase", "[clearOldStickerFile]: file not exist.", null);
                        StickerDatabase.Companion.b(true);
                    } else {
                        boolean q = pv7.q(new tt7(sb2));
                        kg8.e("StickerDatabase", "[start deleteOldStickerDir] result:" + q, null);
                        StickerDatabase.Companion.b(q);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // androidx.room.RoomDatabase.Callback
    public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
        Intrinsics.checkNotNullParameter(supportSQLiteDatabase, "db");
        super.onOpen(supportSQLiteDatabase);
        kg8.e("StickerDatabase", "===stickerDatabase onOpen===", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new a(null), 2, null);
    }
}
