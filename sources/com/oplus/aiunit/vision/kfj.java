package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.DownloadType;
import com.oplus.aiunit.core.data.SceneData;
import com.oplus.aiunit.toolkits.AISettings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SceneDownloadStateConfig.kt */
/* loaded from: classes9.dex */
public final class kfj extends cm4<Integer> {
    public static final b c = new b();

    /* compiled from: SceneDownloadStateConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Context, Integer> {
        final /* synthetic */ String $sceneName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.$sceneName = str;
        }

        public final Integer invoke(Context context) {
            int i;
            Intrinsics.checkNotNullParameter(context, "it");
            b bVar = kfj.c;
            String str = this.$sceneName;
            bVar.getClass();
            int i2 = 0;
            try {
                Result.Companion companion = Result.Companion;
                long currentTimeMillis = System.currentTimeMillis();
                DownloadType downloadType = null;
                SceneData sceneData = AISettings.getSceneData(context, str, null);
                if (sceneData != null) {
                    downloadType = sceneData.getDownloadType();
                }
                kg8.c("DownloadStateConfig", 3, new lfj(downloadType, str, currentTimeMillis));
                if (downloadType == null) {
                    i = -1;
                } else {
                    i = b.a.f6289a[downloadType.ordinal()];
                }
                if (i == 1) {
                    i2 = 2;
                } else if (i == 2) {
                    i2 = 1;
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                int r6 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r7 = Result.m102exceptionOrNullimpl(r6);
                if (r7 != null) {
                    kg8.l("DownloadStateConfig", 3, "[getDownloadState] error", r7);
                }
                if (Result.m102exceptionOrNullimpl(r6) != null) {
                    r6 = 0;
                }
                i2 = ((Number) r6).intValue();
            }
            return Integer.valueOf(i2);
        }
    }

    /* compiled from: SceneDownloadStateConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b {

        /* compiled from: SceneDownloadStateConfig.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f6289a;

            static {
                int[] iArr = new int[DownloadType.values().length];
                try {
                    iArr[DownloadType.DOWNLOAD_NEW.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DownloadType.DOWNLOAD_LOST.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DownloadType.DOWNLOAD_NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f6289a = iArr;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kfj(String str, String str2) {
        super(str, new a(str2));
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(str2, "sceneName");
    }
}
