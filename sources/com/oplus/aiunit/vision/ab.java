package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.DownloadType;
import com.oplus.aiunit.core.data.SceneData;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.download.api.CustomTerms;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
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
import kotlinx.coroutines.Job;

/* compiled from: AIEliminateModelUpdater.kt */
/* loaded from: classes10.dex */
public final class ab extends cs1 {
    public static final ab g = new ab();

    /* compiled from: AIEliminateModelUpdater.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.eliminate.ai.AIEliminateModelUpdater$updateDownloadConfig$1", f = "AIEliminateModelUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$context, continuation);
        }

        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, android.os.Bundle, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            DownloadType downloadType;
            boolean z;
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            GalleryApplication galleryApplication2;
            AutoCloseable autoCloseable2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.$context;
                Intrinsics.checkNotNullParameter(context, "context");
                long currentTimeMillis = System.currentTimeMillis();
                boolean z2 = false;
                if (bq4.e("is_support_passers_eliminate", false, 6)) {
                    str = SceneName.AI_INTERACT_SEGMENT;
                } else {
                    str = SceneName.CLOUD_AI_REMOVE;
                }
                th = 0;
                SceneData sceneData$default = AISettings.getSceneData$default(context, str, th, 4, th);
                if (sceneData$default != null) {
                    downloadType = sceneData$default.getDownloadType();
                } else {
                    downloadType = th;
                }
                if (downloadType == DownloadType.DOWNLOAD_LOST) {
                    z = true;
                } else {
                    z = false;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                } else {
                    autoCloseable = th;
                }
                yla yla = (yla) autoCloseable;
                if (yla != null) {
                    try {
                        yla.o3(z);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                if (downloadType == DownloadType.DOWNLOAD_NEW) {
                    z2 = true;
                }
                Context applicationContext2 = context.getApplicationContext();
                if (applicationContext2 instanceof GalleryApplication) {
                    galleryApplication2 = (GalleryApplication) applicationContext2;
                } else {
                    galleryApplication2 = th;
                }
                if (galleryApplication2 != null) {
                    autoCloseable2 = galleryApplication2.a(yla.class);
                } else {
                    autoCloseable2 = th;
                }
                yla = (yla) autoCloseable2;
                if (yla != null) {
                    try {
                        yla.p8(z2);
                        Unit unit2 = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("[writePasserbyDownloadConfig] detectName:");
                sb.append(str);
                sb.append(", downloadType:");
                sb.append(downloadType);
                sb.append(", needDownload:");
                cm0.b(sb, z, ", needUpdate:", z2, ", cost time:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append("ms");
                kg8.b("AIUnitFeatureConfigHelper", 3, sb.toString());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final CustomTerms a(Context context, boolean z) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        CustomTerms customTerms = new CustomTerms();
        String string = context.getString(R$string.picture3d_editor_text_eliminate_install_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        customTerms.setTitle(string);
        if (z) {
            str = context.getString(R$string.picture3d_editor_text_eliminate_update_desc);
            Intrinsics.checkNotNull(str);
        } else {
            str = context.getString(R$string.picture3d_editor_text_eliminate_install_desc);
            Intrinsics.checkNotNull(str);
        }
        customTerms.setDescription(str);
        String string2 = context.getString(R$string.picture3d_editor_text_eliminate_toast_download_fail);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        customTerms.setDownloadRetry(string2);
        String string3 = context.getString(R$string.picture3d_editor_text_eliminate_toast_install_fail);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        customTerms.setInstallRetry(string3);
        if (z) {
            str2 = context.getString(R$string.picture3d_editor_text_eliminate_updating);
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = context.getString(R$string.picture3d_editor_text_eliminate_downloading);
            Intrinsics.checkNotNull(str2);
        }
        customTerms.setDownloading(str2);
        if (z) {
            str3 = context.getString(R$string.picture3d_editor_text_eliminate_update_finish);
            Intrinsics.checkNotNull(str3);
        } else {
            str3 = context.getString(R$string.picture3d_editor_text_eliminate_download_finish);
            Intrinsics.checkNotNull(str3);
        }
        customTerms.setComplete(str3);
        return customTerms;
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final String b() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final String c() {
        if (bq4.e("is_support_passers_eliminate", false, 6)) {
            return SceneName.AI_INTERACT_SEGMENT;
        }
        return SceneName.CLOUD_AI_REMOVE;
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final String d() {
        return "AIEliminateModelUpdater";
    }

    @Override // com.oplus.aiunit.vision.cs1
    public final void f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(context, null), 2, null);
    }
}
