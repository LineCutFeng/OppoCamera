package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.y11;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoCleanHelper.kt */
@SourceDebugExtension({"SMAP\nPhotoCleanHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCleanHelper.kt\ncom/oplus/gallery/business_lib/photoclean/PhotoCleanHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,211:1\n29#2:212\n81#3:213\n*S KotlinDebug\n*F\n+ 1 PhotoCleanHelper.kt\ncom/oplus/gallery/business_lib/photoclean/PhotoCleanHelper\n*L\n58#1:212\n58#1:213\n*E\n"})
/* loaded from: classes8.dex */
public final class ybf {

    /* renamed from: a  reason: collision with root package name */
    public static final ybf f12484a = new ybf();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PhotoCleanHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (!bq4.d("is_region_cn", false, true) && y11.i.a()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: PhotoCleanHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isShowRedDot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isShowRedDot = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isPhotoCleanMenuEntryTipsRedDotShowing isShowRedDot:" + this.$isShowRedDot;
        }
    }

    /* compiled from: PhotoCleanHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupportPhotoClean, colorOs version is less than 11.3";
        }
    }

    /* compiled from: PhotoCleanHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupportPhotoClean, package name is not exist";
        }
    }

    /* compiled from: PhotoCleanHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupportPhotoClean, meta-data is not exist";
        }
    }

    public static boolean a() {
        return ((Boolean) b.getValue()).booleanValue();
    }

    public static boolean b() {
        boolean e2 = bq4.e("photo_clean_is_support_show_red_dot_local", true, 4);
        kg8.c("PhotoCleanHelper", 3, new b(e2));
        return e2;
    }

    public static boolean c(Context context) {
        String str;
        String str2;
        Boolean bool;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!csd.b(22)) {
            kg8.c("PhotoCleanHelper", 3, c.INSTANCE);
            return false;
        }
        if (a()) {
            str = (String) y11.f.b.getValue();
        } else {
            str = (String) y11.f.f12352a.getValue();
        }
        if (!voe.h(context, str)) {
            kg8.c("PhotoCleanHelper", 3, d.INSTANCE);
            return false;
        }
        if (a()) {
            str2 = (String) y11.f.b.getValue();
        } else {
            str2 = (String) y11.f.f12352a.getValue();
        }
        try {
            Result.Companion companion = Result.Companion;
            Bundle c2 = voe.c(str2);
            if (c2 != null) {
                if (a()) {
                    str4 = "com.oplus.phonemanager.gallery_clear";
                } else {
                    str4 = "com.coloros.phonemanager.gallery_clear";
                }
                str3 = c2.getString(str4);
            } else {
                str3 = null;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(Intrinsics.areEqual(str3, "phonemanager_gallery_clear")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(bool) != null) {
            kg8.H("PhotoCleanHelper", 3, zbf.INSTANCE);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        if (((Boolean) bool).booleanValue()) {
            return true;
        }
        kg8.c("PhotoCleanHelper", 3, e.INSTANCE);
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: com.oplus.aiunit.vision.er4$a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, android.content.DialogInterface$OnClickListener] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e9  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(androidx.fragment.app.FragmentActivity r9) {
        /*
        // Method dump skipped, instructions count: 296
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ybf.d(androidx.fragment.app.FragmentActivity):void");
    }
}
