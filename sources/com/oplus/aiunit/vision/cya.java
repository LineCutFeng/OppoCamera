package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ImageSpecChecker.kt */
@SourceDebugExtension({"SMAP\nImageSpecChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSpecChecker.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/ImageSpecChecker\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n29#2:171\n1#3:172\n*S KotlinDebug\n*F\n+ 1 ImageSpecChecker.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/ImageSpecChecker\n*L\n140#1:171\n*E\n"})
/* loaded from: classes11.dex */
public final class cya {

    /* compiled from: ImageSpecChecker.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Throwable th) {
            super(0);
            this.$filePath = str;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFileSize] failed to get file size for: " + this.$filePath + '\n' + this.$it;
        }
    }

    public static long a(String str) {
        long j;
        long j2;
        qlc qlc;
        try {
            Result.Companion companion = Result.Companion;
            if (StringsKt__StringsJVMKt.startsWith$default(str, UriUtils.CONTENT_PREFIX, false, 2, null)) {
                MediaObject f = j45.f(Uri.parse(str));
                if (f instanceof qlc) {
                    qlc = (qlc) f;
                } else {
                    qlc = null;
                }
                if (qlc != null) {
                    j2 = qlc.x();
                } else {
                    j2 = 0;
                }
            } else {
                j2 = new File(str).length();
            }
            j = Result.m99constructorimpl(Long.valueOf(j2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            j = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(j);
        if (r3 != null) {
            kg8.H("ImageSpecificationChecker", 3, new a(str, r3));
        }
        if (Result.m102exceptionOrNullimpl(j) != null) {
            j = 0L;
        }
        return ((Number) j).longValue();
    }
}
