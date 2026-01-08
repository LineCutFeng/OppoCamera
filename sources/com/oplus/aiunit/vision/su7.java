package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.standard_lib.file.UriType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: FileExt.kt */
@SourceDebugExtension({"SMAP\nFileExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileExt.kt\ncom/oplus/gallery/business_lib/util/FileExtKt\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,108:1\n17#2,6:109\n1313#3,2:115\n*S KotlinDebug\n*F\n+ 1 FileExt.kt\ncom/oplus/gallery/business_lib/util/FileExtKt\n*L\n45#1:109,6\n76#1:115,2\n*E\n"})
/* loaded from: classes8.dex */
public final class su7 {

    /* compiled from: FileExt.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10080a;

        static {
            int[] iArr = new int[UriType.values().length];
            try {
                iArr[UriType.MEDIA_URI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UriType.CONTENT_URI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10080a = iArr;
        }
    }

    /* compiled from: FileExt.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $costTime;
        final /* synthetic */ Ref.ObjectRef<Uri> $mediaUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<Uri> objectRef, long j) {
            super(0);
            this.$mediaUri = objectRef;
            this.$costTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[convertUri] mediaUri=");
            sb.append(this.$mediaUri.element);
            sb.append(" costTime=");
            return tmc.a(sb, this.$costTime, " ms.");
        }
    }

    /* compiled from: FileExt.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertUri] createNewFile failed:";
        }
    }

    public static final Uri a(tt7 tt7, Context context, UriType uriType) {
        Object obj;
        Intrinsics.checkNotNullParameter(tt7, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uriType, "uriType");
        int i = a.f10080a[uriType.ordinal()];
        if (i == 1) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            long currentTimeMillis = System.currentTimeMillis();
            try {
                Result.Companion companion = Result.Companion;
                if (!tt7.e()) {
                    tt7.b();
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.L("FileExt", "FileExt", r3, 3, c.INSTANCE);
            }
            MediaStoreScannerHelper.h(context, tt7.o(), true, new o4b(objectRef));
            Uri uri = (Uri) objectRef.element;
            kg8.c("FileExt", 3, new b(objectRef, System.currentTimeMillis() - currentTimeMillis));
            return uri;
        } else if (i != 2) {
            return tt7.z();
        } else {
            GalleryFileProvider.Companion.getClass();
            return GalleryFileProvider.a.b(context, tt7);
        }
    }

    public static final tt7 b(tt7 tt7, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(tt7, "<this>");
        Intrinsics.checkNotNullParameter(str, "child");
        tt7 tt72 = null;
        try {
            Result.Companion companion = Result.Companion;
            tt7 tt73 = new tt7(tt7.b, str);
            String g = tt73.g();
            Intrinsics.checkNotNullExpressionValue(g, "getCanonicalPath(...)");
            String g2 = tt7.g();
            Intrinsics.checkNotNullExpressionValue(g2, "getCanonicalPath(...)");
            if (!(StringsKt__StringsJVMKt.startsWith$default(g, g2, false, 2, null))) {
                tt73 = null;
            }
            obj = Result.m99constructorimpl(tt73);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            v83.f("getLegalChild failed, ", r5, "FileExt", 3, null);
        }
        if (!Result.m105isFailureimpl(obj)) {
            tt72 = obj;
        }
        return tt72;
    }
}
