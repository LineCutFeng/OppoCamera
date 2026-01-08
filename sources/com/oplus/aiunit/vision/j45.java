package com.oplus.aiunit.vision;

import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DataManager.kt */
@SourceDebugExtension({"SMAP\nDataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataManager.kt\ncom/oplus/gallery/business_lib/model/data/base/source/DataManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
/* loaded from: classes8.dex */
public final class j45 {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f5743a = Uri.parse("content://com.oplus.gallery.database.provider.gallery/albumssetreload");
    @JvmField
    public static final Uri b = Uri.parse("content://com.oplus.gallery.database.provider.gallery/cardcasereload");
    @JvmField
    public static final Uri c = Uri.parse("content://com.oplus.gallery.database.provider.gallery/timenodealbumreload");
    public static final Object d = new Object();
    public static final q45 e = new q45();
    public static final LinkedHashMap<String, ymc> f;
    public static int g;

    /* compiled from: DataManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: DataManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fue fue) {
            super(0);
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createMediaObject, cannot create media object: " + this.$path;
        }
    }

    /* compiled from: DataManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ MediaObject $mediaObject;
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(fue fue, MediaObject mediaObject) {
            super(0);
            this.$path = fue;
            this.$mediaObject = mediaObject;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createMediaObject path:" + this.$path + " -> mediaObject:" + this.$mediaObject;
        }
    }

    /* compiled from: DataManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(fue fue) {
            super(0);
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createMediaObject, cannot find media source for path: " + this.$path;
        }
    }

    /* compiled from: DataManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(fue fue) {
            super(0);
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getContentUri, mediaObject is null! path = " + this.$path;
        }
    }

    /* compiled from: DataManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(fue fue) {
            super(0);
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMediaType, mediaObject is null! path = " + this.$path;
        }
    }

    /* compiled from: DataManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(fue fue) {
            super(0);
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getMediaType, mediaObject is null! path = " + this.$path;
        }
    }

    static {
        Uri.parse("content://com.oplus.gallery.database.provider.gallery/albumsusersetchange");
        LinkedHashMap<String, ymc> linkedHashMap = new LinkedHashMap<>();
        f = linkedHashMap;
        if (!(!linkedHashMap.isEmpty())) {
            a(new vwb());
            a(new l6h());
            a(new sad());
            a(new s08());
            a(new v7n());
            a(new wik());
            a(new a3f());
            a(new zli());
            a(new jg0());
            a(new g1n());
            a(new s5f());
            a(new x2f());
            if (g > 0) {
                for (ymc ymc : linkedHashMap.values()) {
                    ymc.f();
                }
            }
        }
    }

    public static void a(ymc ymc) {
        String str = ymc.e;
        Intrinsics.checkNotNullExpressionValue(str, "getPrefix(...)");
        f.put(str, ymc);
    }

    @JvmStatic
    public static final MediaObject b(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        ymc ymc = f.get(fue.h());
        if (ymc != null) {
            try {
                MediaObject a2 = ymc.a(fue);
                if (a2 == null) {
                    kg8.H("DataManager", 3, new b(fue));
                } else if (bi8.g()) {
                    kg8.c("DataManager", 5, new c(fue, a2));
                }
                return a2;
            } catch (Exception e2) {
                kg8.J("dataabilitytmp", "DataManager", 3, "createMediaObject, exception in creating media object: " + fue + ' ', e2);
                return null;
            }
        } else {
            kg8.H("DataManager", 3, new d(fue));
            return null;
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final fue c(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        for (ymc ymc : f.values()) {
            fue b2 = ymc.b(uri, str);
            if (b2 != null) {
                return b2;
            }
        }
        return null;
    }

    @JvmStatic
    public static final Uri d(fue fue) {
        Uri e2;
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject g2 = g(fue);
        if (g2 != null && (e2 = g2.e()) != null) {
            return e2;
        }
        kg8.s("DataManager", 3, null, new e(fue), 4);
        return null;
    }

    @JvmStatic
    public static final fue e(fue fue) {
        Intrinsics.checkNotNullParameter(fue, MapController.ITEM_LAYER_TAG);
        ymc ymc = f.get(fue.h());
        if (ymc != null) {
            return ymc.c(fue);
        }
        return null;
    }

    @JvmStatic
    public static final MediaObject f(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        fue c2 = c(uri, null);
        if (c2 != null) {
            return g(c2);
        }
        return null;
    }

    @JvmStatic
    public static final MediaObject g(fue fue) {
        MediaObject f2;
        Intrinsics.checkNotNullParameter(fue, "path");
        synchronized (d) {
            f2 = fue.f();
            if (f2 == null) {
                f2 = b(fue);
            }
        }
        return f2;
    }

    @JvmStatic
    public static final wmc h(fue fue) {
        wmc wmc;
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject g2 = g(fue);
        if (g2 != null) {
            if (!g2.i()) {
                wmc = (wmc) g2;
            } else {
                wmc = null;
            }
            if (wmc != null) {
                return wmc;
            }
        }
        kg8.s("DataManager", 3, null, new f(fue), 4);
        return null;
    }

    @JvmStatic
    public static final wmc[] i(String str) {
        String[] m = fue.m(str);
        int length = m.length;
        wmc[] wmcArr = new wmc[length];
        for (int i = 0; i < length; i++) {
            fue b2 = fue.b(m[i]);
            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
            wmcArr[i] = h(b2);
        }
        return wmcArr;
    }

    @JvmStatic
    public static final int j(fue fue) {
        Integer num;
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject g2 = g(fue);
        if (g2 != null) {
            if (g2.i()) {
                num = Integer.valueOf(((qlc) g2).G());
            } else {
                num = null;
            }
            if (num != null) {
                return num.intValue();
            }
        }
        kg8.s("DataManager", 3, null, new g(fue), 4);
        return 0;
    }

    @JvmStatic
    public static final void k() {
        int i = g - 1;
        g = i;
        if (i == 0) {
            for (ymc ymc : f.values()) {
                ymc.e();
            }
        }
    }

    @JvmStatic
    public static final MediaObject l(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        return fue.f();
    }

    @JvmStatic
    public static final void m(Uri uri, u93 u93) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(u93, "notifier");
        q45 q45 = e;
        q45.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(u93, "notifier");
        q45.b(uri, u93);
        String f2 = OplusEnvironment.f();
        if (TextUtils.isEmpty(f2) || f2.equals("external")) {
            f2 = null;
        }
        if (!TextUtils.isEmpty(f2)) {
            if (Intrinsics.areEqual(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, uri)) {
                Uri contentUri = MediaStore.Images.Media.getContentUri(f2);
                Intrinsics.checkNotNullExpressionValue(contentUri, "getContentUri(...)");
                q45.b(contentUri, u93);
            } else if (Intrinsics.areEqual(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, uri)) {
                Uri contentUri2 = MediaStore.Video.Media.getContentUri(f2);
                Intrinsics.checkNotNullExpressionValue(contentUri2, "getContentUri(...)");
                q45.b(contentUri2, u93);
            }
        }
    }

    @JvmStatic
    public static final void n() {
        int i = g + 1;
        g = i;
        if (i == 1) {
            for (ymc ymc : f.values()) {
                ymc.f();
            }
        }
    }
}
