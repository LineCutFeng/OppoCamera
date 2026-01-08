package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.toolkits.AISettings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetectDownloadStateConfig.kt */
/* loaded from: classes9.dex */
public final class eg5 extends cm4<Integer> {
    public static final b c = new b();

    /* compiled from: DetectDownloadStateConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Context, Integer> {
        final /* synthetic */ String $detectName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.$detectName = str;
        }

        public final Integer invoke(Context context) {
            Integer valueOf;
            Intrinsics.checkNotNullParameter(context, "it");
            b bVar = eg5.c;
            String str = this.$detectName;
            bVar.getClass();
            int i = 0;
            try {
                Result.Companion companion = Result.Companion;
                long currentTimeMillis = System.currentTimeMillis();
                DetectData detectData$default = AISettings.getDetectData$default(context, str, null, 4, null);
                valueOf = detectData$default != null ? Integer.valueOf(detectData$default.getState()) : null;
                kg8.c("DetectDownloadStateConfig", 3, new fg5(valueOf, currentTimeMillis));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                int r7 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r8 = Result.m102exceptionOrNullimpl(r7);
                if (r8 != null) {
                    kg8.s("DetectDownloadStateConfig", 3, null, new gg5(r8), 4);
                }
                if (Result.m102exceptionOrNullimpl(r7) != null) {
                    r7 = 0;
                }
                i = ((Number) r7).intValue();
            }
            if (valueOf != null && valueOf.intValue() == 4) {
                i = 2;
                return Integer.valueOf(i);
            }
            if (valueOf.intValue() == 6) {
                i = 1;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: DetectDownloadStateConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eg5(String str, String str2) {
        super(str, new a(str2));
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(str2, "detectName");
    }
}
