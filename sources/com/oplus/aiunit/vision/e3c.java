package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.net.Uri;
import com.coloros.gallery3d.app.MainActivity;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.PresentTypeGuideView;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.business_lib.ui.dialog.PhotoPresentGuideDialogBuilder;
import com.support.dialog.R$style;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$checkIfNeedShowPhotoPresentGuideDialog$1", f = "MainActivity.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/coloros/gallery3d/app/MainActivity$checkIfNeedShowPhotoPresentGuideDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,699:1\n50#2:700\n29#2:701\n81#3:702\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/coloros/gallery3d/app/MainActivity$checkIfNeedShowPhotoPresentGuideDialog$1\n*L\n273#1:700\n273#1:701\n273#1:702\n*E\n"})
/* loaded from: classes5.dex */
public final class e3c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $currentType;
        final /* synthetic */ boolean $isOldDevice;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, Integer num) {
            super(0);
            this.$isOldDevice = z;
            this.$currentType = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkIfNeedShowPhotoPresentGuideDialog] isOldDevice = " + this.$isOldDevice + " (OplusOsVersion =  " + csd.a() + ", FIRST_API_LEVEL = " + bi8.c0() + ") currentType=" + this.$currentType;
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkIfNeedShowPhotoPresentGuideDialog] currentType is NIL , set default DATE and return!";
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkIfNeedShowPhotoPresentGuideDialog] Already set no more show!";
        }
    }

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isExistLocalMedia;
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, MainActivity mainActivity) {
            super(0);
            this.$isExistLocalMedia = z;
            this.this$0 = mainActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[checkIfNeedShowPhotoPresentGuideDialog] isExistLocalMedia = ");
            sb.append(this.$isExistLocalMedia);
            sb.append(" , referrer.host = ");
            Uri referrer = this.this$0.getReferrer();
            sb.append(referrer != null ? referrer.getHost() : null);
            return sb.toString();
        }
    }

    /* compiled from: MainActivity.kt */
    @DebugMetadata(c = "com.coloros.gallery3d.app.MainActivity$checkIfNeedShowPhotoPresentGuideDialog$1$1$5", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes5.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $currentType;
        int label;
        final /* synthetic */ MainActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Integer num, MainActivity mainActivity, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$currentType = num;
            this.this$0 = mainActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$currentType, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PresentTypeGuideView presentTypeGuideView;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Integer num = this.$currentType;
                if (num == null) {
                    return null;
                }
                MainActivity mainActivity = this.this$0;
                int intValue = num.intValue();
                PhotoPresentType.Companion.getClass();
                PhotoPresentType photoPresentType = PhotoPresentType.IMMERSE;
                if (intValue != photoPresentType.value()) {
                    photoPresentType = PhotoPresentType.DATE;
                    if (intValue != photoPresentType.value()) {
                        photoPresentType = PhotoPresentType.NIL;
                    }
                }
                boolean z = MainActivity.W;
                if (!mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                    PhotoPresentGuideDialogBuilder photoPresentGuideDialogBuilder = new PhotoPresentGuideDialogBuilder(mainActivity, R$style.COUIAlertDialog_Custom);
                    photoPresentGuideDialogBuilder.mo84setTitle(R$string.base_photos_present_type_guide_title);
                    Intrinsics.checkNotNullParameter(photoPresentType, "type");
                    PhotoPresentType[] photoPresentTypeArr = PhotoPresentGuideDialogBuilder.j;
                    if (ArraysKt.contains(photoPresentTypeArr, photoPresentType)) {
                        photoPresentGuideDialogBuilder.b = photoPresentType;
                        photoPresentGuideDialogBuilder.a();
                        com.oplus.gallery.basebiz.widget.a aVar = photoPresentGuideDialogBuilder.c;
                        if (!(aVar == null || (presentTypeGuideView = aVar.f13527a[ArraysKt___ArraysKt.indexOf((PhotoPresentType[]) ((Serializable[]) photoPresentTypeArr), photoPresentType)]) == null)) {
                            presentTypeGuideView.setChecked(true);
                        }
                    }
                    eok eok = new eok(mainActivity, 1);
                    Intrinsics.checkNotNullParameter(eok, "onClickListener");
                    photoPresentGuideDialogBuilder.setPositiveButton(R$string.base_done, (DialogInterface.OnClickListener) new ysg(0, eok, photoPresentGuideDialogBuilder), true);
                    photoPresentGuideDialogBuilder.setOnDismissListener(new a3c(mainActivity));
                    mainActivity.O = photoPresentGuideDialogBuilder;
                    photoPresentGuideDialogBuilder.show();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e3c(MainActivity mainActivity, Continuation<? super e3c> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e3c(this.this$0, continuation);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005c, code lost:
        if (r6 != false) goto L_0x0061;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0066 A[Catch: all -> 0x0128, TRY_ENTER, TryCatch #1 {all -> 0x0128, blocks: (B:17:0x003d, B:19:0x0049, B:21:0x0051, B:31:0x0066, B:33:0x0072, B:37:0x0079, B:39:0x0082, B:42:0x008b, B:44:0x0091, B:49:0x00a9, B:51:0x00b7, B:55:0x00c4, B:56:0x00c7, B:58:0x00d3, B:60:0x00d9, B:63:0x00e9, B:65:0x00ef, B:68:0x0105, B:71:0x010e, B:73:0x0114), top: B:87:0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0082 A[Catch: all -> 0x0128, TryCatch #1 {all -> 0x0128, blocks: (B:17:0x003d, B:19:0x0049, B:21:0x0051, B:31:0x0066, B:33:0x0072, B:37:0x0079, B:39:0x0082, B:42:0x008b, B:44:0x0091, B:49:0x00a9, B:51:0x00b7, B:55:0x00c4, B:56:0x00c7, B:58:0x00d3, B:60:0x00d9, B:63:0x00e9, B:65:0x00ef, B:68:0x0105, B:71:0x010e, B:73:0x0114), top: B:87:0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0105 A[Catch: all -> 0x0128, TryCatch #1 {all -> 0x0128, blocks: (B:17:0x003d, B:19:0x0049, B:21:0x0051, B:31:0x0066, B:33:0x0072, B:37:0x0079, B:39:0x0082, B:42:0x008b, B:44:0x0091, B:49:0x00a9, B:51:0x00b7, B:55:0x00c4, B:56:0x00c7, B:58:0x00d3, B:60:0x00d9, B:63:0x00e9, B:65:0x00ef, B:68:0x0105, B:71:0x010e, B:73:0x0114), top: B:87:0x003d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
        // Method dump skipped, instructions count: 304
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e3c.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e3c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
