package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;

/* compiled from: EditorAiDM.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.EditorAiDM$insertCustomStickerItem$1", f = "EditorAiDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEditorAiDM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAiDM.kt\ncom/oplus/gallery/pictureeditorpage/EditorAiDM$insertCustomStickerItem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
/* loaded from: classes10.dex */
public final class ob6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ tt7 $file;
    final /* synthetic */ Long $time;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ob6(Context context, tt7 tt7, Function0<Unit> function0, Long l, Continuation<? super ob6> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$file = tt7;
        this.$callback = function0;
        this.$time = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ob6(this.$context, this.$file, this.$callback, this.$time, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StickerDatabase.Companion companion = StickerDatabase.f15028a;
            y9l d = companion.a(this.$context).d();
            q9l c = companion.a(this.$context).c();
            Intrinsics.checkNotNullParameter(d, "stickerItemDao");
            Intrinsics.checkNotNullParameter(c, "stickerCategoryDao");
            String a2 = mhc.a(this.$file);
            String o = this.$file.o();
            Intrinsics.checkNotNullExpressionValue(o, "getPath(...)");
            String str = StringsKt__StringsJVMKt.replaceFirst$default(o, this.$context.getFilesDir().getPath() + IOUtils.DIR_SEPARATOR_UNIX, "", false, 4, (Object) null);
            StickerItem stickerItem = new StickerItem();
            tt7 tt7 = this.$file;
            Long l = this.$time;
            stickerItem.setStickerCategoryId("custom");
            stickerItem.setFilePath(str);
            stickerItem.setFileMd5(a2);
            stickerItem.setThumbnailPath(str);
            stickerItem.setDisplayName(tt7.j());
            stickerItem.setBuildIn(2);
            if (l != null) {
                stickerItem.setRequestTime(Boxing.boxLong(l.longValue()));
            }
            Intrinsics.checkNotNullParameter(stickerItem, MeicamStickerEffect.JSON_TYPE_NAME);
            d.i(stickerItem);
            this.$callback.invoke();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ob6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
