package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Size;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.bd9;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import java.util.Calendar;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GroupPhotoSaver.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoSaver$createTempGpImageFileInCache$3", f = "GroupPhotoSaver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ed9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ tt7 $dstFile;
    final /* synthetic */ Ref.BooleanRef $dstFileFillSucceed;
    final /* synthetic */ Size $dstImageSize;
    final /* synthetic */ Function2<tb9, FileExtendedContainer.Editor, Boolean> $extraFileOperator;
    final /* synthetic */ bd9.b $saveParams;
    int label;
    final /* synthetic */ bd9 this$0;

    /* compiled from: GroupPhotoSaver.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<tt7> {
        final /* synthetic */ tt7 $dstFile;
        final /* synthetic */ bd9.b $saveParams;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bd9.b bVar, tt7 tt7) {
            super(0);
            this.$saveParams = bVar;
            this.$dstFile = tt7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            bd9.b bVar = this.$saveParams;
            return l52.a(bVar.f2319a, bVar.k, this.$dstFile, bd9.c, 100);
        }
    }

    /* compiled from: GroupPhotoSaver.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<b.c, Unit> {
        final /* synthetic */ Size $dstImageSize;
        final /* synthetic */ bd9.b $saveParams;
        final /* synthetic */ String $srcOrientation;
        final /* synthetic */ bd9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Size size, String str, bd9 bd9, bd9.b bVar) {
            super(1);
            this.$dstImageSize = size;
            this.$srcOrientation = str;
            this.this$0 = bd9;
            this.$saveParams = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b.c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(b.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "exifEntry");
            cVar.h = String.valueOf(this.$dstImageSize.getWidth());
            cVar.g = String.valueOf(this.$dstImageSize.getHeight());
            Calendar instance = Calendar.getInstance();
            instance.setTimeInMillis(this.$saveParams.j);
            cVar.b = com.oplus.gallery.foundation.exif.raw.b.b(instance).toString();
            cVar.f13976a = this.$srcOrientation;
            this.this$0.f2318a = pd7.b(cVar, NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS, 1);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.tb9, ? super com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer$Editor, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ed9(tt7 tt7, bd9.b bVar, bd9 bd9, Context context, Ref.BooleanRef booleanRef, Function2<? super tb9, ? super FileExtendedContainer.Editor, Boolean> function2, Size size, Continuation<? super ed9> continuation) {
        super(2, continuation);
        this.$dstFile = tt7;
        this.$saveParams = bVar;
        this.this$0 = bd9;
        this.$context = context;
        this.$dstFileFillSucceed = booleanRef;
        this.$extraFileOperator = function2;
        this.$dstImageSize = size;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ed9(this.$dstFile, this.$saveParams, this.this$0, this.$context, this.$dstFileFillSucceed, this.$extraFileOperator, this.$dstImageSize, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00fe  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 457
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ed9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ed9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
