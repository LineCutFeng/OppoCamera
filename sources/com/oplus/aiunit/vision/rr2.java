package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CShotUtils.kt */
@SourceDebugExtension({"SMAP\nCShotUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotUtils.kt\ncom/oplus/gallery/business_lib/model/data/cshot/CShotUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,214:1\n11065#2:215\n11400#2,3:216\n1855#3,2:219\n37#4,2:221\n*S KotlinDebug\n*F\n+ 1 CShotUtils.kt\ncom/oplus/gallery/business_lib/model/data/cshot/CShotUtils\n*L\n83#1:215\n83#1:216,3\n86#1:219,2\n195#1:221,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rr2 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<Long, Boolean> f9587a = new HashMap<>();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);
    public static final String d = vdo.a(new StringBuilder(UriUtils.CONTENT_PREFIX), (String) y11.c.c.getValue(), "/wallpaper/locked/");

    /* compiled from: CShotUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            boolean z = false;
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent((String) y11.a.b.getValue()), 0);
            Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
            if (queryIntentActivities.size() > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: CShotUtils.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(26));
        }
    }

    @JvmStatic
    public static final boolean a() {
        return ((Boolean) b.getValue()).booleanValue();
    }

    @JvmStatic
    public static final ArrayList<String> b() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] a2 = OplusEnvironment.a();
        Intrinsics.checkNotNull(a2);
        for (String str : a2) {
            oj5 oj5 = oj5.e;
            oj5 oj52 = oj5.j;
            Intrinsics.checkNotNull(str);
            tt7 tt7 = new tt7(oj52.b(str));
            if (tt7.e() && tt7.p()) {
                arrayList.add(tt7.f());
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<String> c() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] a2 = OplusEnvironment.a();
        Intrinsics.checkNotNull(a2);
        for (String str : a2) {
            oj5 oj5 = c.G;
            oj5 oj52 = c.O;
            Intrinsics.checkNotNull(str);
            arrayList.add(oj52.a(str));
            arrayList.add(c.P.a(str));
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<String> d(String str) {
        ArrayList<String> b2 = vk4.b(str, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        String[] a2 = OplusEnvironment.a();
        Intrinsics.checkNotNull(a2);
        for (String str2 : a2) {
            String[] c2 = avj.c();
            Intrinsics.checkNotNullExpressionValue(c2, "<get-SELF_ALBUM_FOLDERS>(...)");
            ArrayList arrayList = new ArrayList(c2.length);
            for (String str3 : c2) {
                Intrinsics.checkNotNull(str3);
                oj5 oj5 = new oj5(str3);
                Intrinsics.checkNotNull(str2);
                arrayList.add(oj5.h(str2, str + tt7.c + "Cshot"));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                tt7 tt7 = new tt7((String) it.next());
                if (tt7.e() && tt7.p()) {
                    b2.add(tt7.f());
                }
            }
        }
        return b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v18, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r5v25 */
    @JvmStatic
    public static final boolean e(int i, int i2, long j, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        String str2;
        Throwable th = null;
        boolean z4 = false;
        if (str == null) {
            kg8.o("CShotUtils", "isCShotTemporaryFile, item filePath is null", th);
            return false;
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || !m65.I(j)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        oj5 oj5 = oj5.j;
        String e = oj5.e();
        if (e != null) {
            String lowerCase2 = e.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            z2 = StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase2, false, 2, null);
        } else {
            z2 = false;
        }
        String d2 = oj5.d();
        if (d2 != null) {
            String lowerCase3 = d2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            z3 = StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase3, false, 2, null);
        } else {
            z3 = false;
        }
        if (!z2 && !z3) {
            return false;
        }
        if (i > 0 || i2 > 0 || kta.a(str) != 1) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            if (!TextUtils.isEmpty(str) && m65.I(j)) {
                kg8.e("CShotUtils", "isCShotTemporaryFileWhenCamera enter", th);
                long currentTimeMillis = System.currentTimeMillis();
                HashMap<Long, Boolean> hashMap = f9587a;
                Boolean bool = hashMap.get(Long.valueOf(j));
                if (bool != null) {
                    kg8.e("CShotUtils", "isCShotTemporaryFileWhenCamera, get from sTempCShotMap cost= " + (System.currentTimeMillis() - currentTimeMillis), th);
                    return bool.booleanValue();
                }
                long j2 = 0;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        String[] strArr = (String[]) new Regex("/").split(str, 0).toArray(new String[0]);
                        if (strArr.length > 1) {
                            j2 = Long.parseLong(strArr[strArr.length - 2]);
                        }
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable r14 = Result.m102exceptionOrNullimpl(obj);
                    if (r14 != null) {
                        jq.a("parseCShotFileTime failed ", r14, "CShotUtils", th);
                    }
                }
                Uri parse = Uri.parse(d + j2);
                if (a()) {
                    Context context = zt4.f13129a;
                    Context context2 = context;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = th;
                    }
                    ContentProviderClient acquireUnstableContentProviderClient = context2.getContentResolver().acquireUnstableContentProviderClient(parse);
                    if (acquireUnstableContentProviderClient != null) {
                        try {
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } finally {
                                AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, th3);
                            }
                        }
                    } else {
                        str2 = th;
                    }
                } else {
                    Context context3 = zt4.f13129a;
                    Context context4 = context3;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context4 = th;
                    }
                    str2 = context4.getContentResolver().getType(parse);
                }
                if (!TextUtils.isEmpty(str2) && Math.abs(System.currentTimeMillis() - j2) <= SDKConfig.CWR_TIME) {
                    z4 = true;
                }
                if (!z4) {
                    hashMap.put(Long.valueOf(j), Boolean.FALSE);
                }
                xn.c(currentTimeMillis, new StringBuilder("isCShotTemporaryFileWhenCamera, cost= "), "CShotUtils", th);
            }
            return z4;
        }
        kg8.e("CShotUtils", "isCShotTemporaryFile, this is cshot cache file", th);
        return true;
    }
}
