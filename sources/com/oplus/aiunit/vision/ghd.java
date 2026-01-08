package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateUtils;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NetSendPrivacyPermissionRule.kt */
@SourceDebugExtension({"SMAP\nNetSendPrivacyPermissionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetSendPrivacyPermissionRule.kt\ncom/oplus/gallery/basebiz/permission/NetSendPrivacyPermissionRule\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,38:1\n81#2:39\n*S KotlinDebug\n*F\n+ 1 NetSendPrivacyPermissionRule.kt\ncom/oplus/gallery/basebiz/permission/NetSendPrivacyPermissionRule\n*L\n27#1:39\n*E\n"})
/* loaded from: classes8.dex */
public final class ghd implements dea {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f4585a;

    public static String b(long j, int i, int i2, long j2, boolean z) {
        String str;
        int i3;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        Context context = null;
        if (z) {
            StringBuilder sb2 = new StringBuilder();
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            sb2.append(context2.getString(R$string.base_item_selected));
            sb2.append(FileHighlighter.PARAMS_DIVIDER);
            str = sb2.toString();
        } else {
            str = str2;
        }
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        String string = context3.getString(R$string.base_item_position, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context4 = zt4.f13129a;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        if (1 == i2) {
            i3 = R$string.base_media_type_image;
        } else {
            i3 = R$string.model_title_mediatype_video;
        }
        String string2 = context4.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Context context5 = zt4.f13129a;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context5 = null;
        }
        String B = uam.B(j2, context5);
        Intrinsics.checkNotNullExpressionValue(B, "makeVideoDurationToHMS(...)");
        if (3 == i2) {
            Context context6 = zt4.f13129a;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context6 = null;
            }
            str2 = context6.getString(R$string.base_video_duration, B);
        }
        Intrinsics.checkNotNull(str2);
        Context context7 = zt4.f13129a;
        if (context7 != null) {
            context = context7;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String formatDateTime = DateUtils.formatDateTime(context, j, 21);
        sb.append(str);
        sb.append(string);
        sb.append(",");
        sb.append(string2);
        String a2 = fu.a(sb, ",", str2, ",", formatDateTime);
        Intrinsics.checkNotNullExpressionValue(a2, "toString(...)");
        return a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.dea
    public boolean a() {
        GalleryApplication galleryApplication;
        bja bja;
        boolean z;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication == null || (bja = (bja) galleryApplication.a(bja.class)) == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1("authorize_request_server_update_and_download");
            if (A1 != null) {
                z = A1.booleanValue();
            } else {
                kg8.K("NetSendPrivacyPermissionRule", "checkIfPermitted, isPrivacyAuthorized == null, return false", th);
                z = false;
            }
            return z;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(bja, th);
            }
        }
    }
}
