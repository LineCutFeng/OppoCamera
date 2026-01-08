package com.oplus.aiunit.vision;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;
import androidx.core.provider.FontsContractCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.openabilitypage.OpenAbilityCallManager$getGalleryOpenService$1;
import com.oplus.ocs.gallery.galleryService.IOpenCapability;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: OpenAbilityCallManager.kt */
@SourceDebugExtension({"SMAP\nOpenAbilityCallManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenAbilityCallManager.kt\ncom/oplus/gallery/openabilitypage/OpenAbilityCallManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,925:1\n29#2:926\n29#2:928\n29#2:930\n81#3:927\n81#3:929\n81#3:931\n*S KotlinDebug\n*F\n+ 1 OpenAbilityCallManager.kt\ncom/oplus/gallery/openabilitypage/OpenAbilityCallManager\n*L\n869#1:926\n894#1:928\n917#1:930\n869#1:927\n894#1:929\n917#1:931\n*E\n"})
/* loaded from: classes9.dex */
public final class tce {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f10290a = LazyKt.lazy(b.INSTANCE);
    public static final SparseArray<Bundle> b = new SparseArray<>();

    /* compiled from: OpenAbilityCallManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $open;
        final /* synthetic */ int $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, int i) {
            super(0);
            this.$open = z;
            this.$result = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[enableAlbumSyncSwitch] done. open=");
            sb.append(this.$open);
            sb.append(", resultCode=");
            return kj1.a(sb, this.$result, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: OpenAbilityCallManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<IOpenCapability.Stub> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final IOpenCapability.Stub invoke() {
            Lazy lazy = tce.f10290a;
            return new OpenAbilityCallManager$getGalleryOpenService$1();
        }
    }

    public static final String a() {
        StringBuilder sb = new StringBuilder("&from_ocs=true");
        int callingUid = Binder.getCallingUid();
        int callingPid = Binder.getCallingPid();
        sb.append("&callingPid=" + callingPid);
        sb.append("&callingUid=" + callingUid);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final Bundle b(boolean z) {
        int v = e01.c().v(z);
        kg8.i("OpenAbilityCallManager", new a(z, v), 2);
        Bundle bundle = new Bundle();
        bundle.putInt("apiproxy_biz_code", v);
        return bundle;
    }

    @JvmStatic
    public static final Bundle c(int i, int i2) {
        if (!d(i, i2)) {
            return uic.a(FontsContractCompat.Columns.RESULT_CODE, 403);
        }
        Bundle bundle = new Bundle();
        Lazy lazy = f10290a;
        bundle.putBinder("key_thumbnail", (IBinder) lazy.getValue());
        bundle.putBinder("openAbility", (IBinder) lazy.getValue());
        return bundle;
    }

    @JvmStatic
    public static final boolean d(int i, int i2) {
        Bundle bundle = b.get(i2);
        if (bundle == null) {
            f("0", "0");
            return false;
        }
        kg8.e("OpenAbilityCallManager", "[call] sAuthResultBundleMap is contains " + i2, null);
        int i3 = bundle.getInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
        int i4 = bundle.getInt("uid");
        if (i3 == i && i4 == i2) {
            f("1", "");
            return true;
        }
        kg8.K("OpenAbilityCallManager", yge.a(bl2.a("[call] authPid:", i3, ", callingPid", i, ", authUid"), i4, ", callingUid", i2), null);
        wce.d(wce.a(GalleryOpenProvider.TAG_GET_THUMBNAIL, GalleryOpenProvider.TAG_GET_THUMBNAIL, umj.b, "0", "1", null), null);
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(com.oplus.aiunit.vision.ek8.a r21, long r22, java.lang.StringBuilder r24, java.lang.StringBuilder r25, android.os.Bundle r26, java.lang.String r27, java.lang.String r28, java.lang.String r29) {
        /*
        // Method dump skipped, instructions count: 344
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tce.e(com.oplus.aiunit.vision.ek8$a, long, java.lang.StringBuilder, java.lang.StringBuilder, android.os.Bundle, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static void f(String str, String str2) {
        wce.d(wce.a(GalleryOpenProvider.TAG_GET_THUMBNAIL, GalleryOpenProvider.TAG_GET_THUMBNAIL, umj.b, str, str2, null), null);
    }
}
