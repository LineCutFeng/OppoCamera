package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.content.Context;
import android.os.Bundle;
import com.baidu.platform.comapi.UIMsg;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nkk;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.z1l;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.d;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VirtualEntryBuilder.kt */
@SourceDebugExtension({"SMAP\nVirtualEntryBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualEntryBuilder.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/VirtualEntryBuilder\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,331:1\n526#2:332\n511#2,6:333\n*S KotlinDebug\n*F\n+ 1 VirtualEntryBuilder.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/VirtualEntryBuilder\n*L\n124#1:332\n124#1:333,6\n*E\n"})
/* loaded from: classes8.dex */
public class g {
    public static final thc f = new thc(R$drawable.main_ic_list_encrypt, R$string.main_title_safe_box, 10, 0, 1720);
    public static final Lazy<thc> g = LazyKt.lazy(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f13330a;
    public final Lazy b = LazyKt.lazy(new e(this));
    public final Lazy c = LazyKt.lazy(new d(this));
    public final Lazy d;
    public final HashMap<Integer, thc> e;

    /* compiled from: VirtualEntryBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* compiled from: VirtualEntryBuilder.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.allalbum.ui.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0624a extends Lambda implements Function0<String> {
            final /* synthetic */ int $albumId;
            final /* synthetic */ wmc $mediaSet;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0624a(int i, wmc wmc) {
                super(0);
                this.$albumId = i;
                this.$mediaSet = wmc;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "createViewData:" + this.$albumId + ' ' + this.$mediaSet.E();
            }
        }

        public static thc a(boolean z) {
            Lazy<thc> lazy = g.g;
            lazy.getValue().d = z;
            return thc.a(lazy.getValue());
        }

        public static MediaAlbumViewData b(Context context, wmc wmc) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(wmc, "mediaSet");
            int b = MediaSetUtils.b(wmc);
            Pair<Integer, Integer> pair = nkk.f7634a.get(Integer.valueOf(b));
            if (pair == null) {
                pair = new Pair<>(-1, -1);
            }
            String str = null;
            if (pair.getSecond().intValue() == -1) {
                kg8.m("VirtualEntryBuilder", 3, null, new C0624a(b, wmc));
                if (bi8.f2380a) {
                    StringBuilder a2 = be8.a("createViewData not found title resId albumId=", b, "  ");
                    a2.append(wmc.E());
                    a2.append(' ');
                    a2.append(pair);
                    throw new IllegalArgumentException(a2.toString());
                }
            }
            int q = wmc.q();
            String fue = wmc.b.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            y45.f12397a.getClass();
            String e = y45.e(wmc);
            if (pair.getSecond().intValue() != -1) {
                str = context.getString(pair.getSecond().intValue());
            }
            MediaAlbumViewData mediaAlbumViewData = new MediaAlbumViewData(fue, e, str, q, new thc(pair.getFirst().intValue(), pair.getSecond().intValue(), 0, q, UIMsg.MsgDefine.MSG_ONLINE_UPDATA), 0, 32, null);
            mediaAlbumViewData.setAlbumId(b);
            mediaAlbumViewData.setVersion(wmc.f13572a);
            return mediaAlbumViewData;
        }

        public static Bundle c(Context context) {
            Bundle bundle = new Bundle();
            int i = com.oplus.gallery.business_lib.model.data.local.set.d.F;
            bundle.putIntegerArrayList("bucketIdList", CollectionsKt.arrayListOf(Integer.valueOf(d.b.a("/.AllCShotSet"))));
            if (context != null) {
                bundle.putString("bucketName", context.getString(R$string.main_title_mediatype_cshot));
            }
            return bundle;
        }

        public static void d(MediaAlbumViewData mediaAlbumViewData, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(mediaAlbumViewData, "albumViewData");
            thc mediaEntry = mediaAlbumViewData.getMediaEntry();
            if (z) {
                i = R$drawable.common_icon_edit_added_successfully;
            } else {
                i = R$drawable.common_icon_edit_add;
            }
            mediaEntry.j = i;
            mediaEntry.k = true;
            mediaEntry.e = false;
            mediaEntry.g = false;
            mediaEntry.d = false;
            mediaEntry.i = false;
        }

        public static thc e(int i) {
            thc thc = g.f;
            thc.f = i;
            thc.d = false;
            kg8.e("VirtualEntryBuilder", "updateSafeBoxAlbum fileCount : " + i + ", showRedDot : false", null);
            return thc.a(thc);
        }
    }

    /* compiled from: VirtualEntryBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<thc> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final thc invoke() {
            return new thc(R$drawable.main_ic_photo_clean_dark, R$string.main_title_photo_clean, 11, 0, 1720);
        }
    }

    /* compiled from: VirtualEntryBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive", false, 6));
        }
    }

    /* compiled from: VirtualEntryBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Map<Integer, com.oplus.gallery.framework.abilities.data.model.a<?>>> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, com.oplus.gallery.framework.abilities.data.model.a<?>> invoke() {
            return this.this$0.g();
        }
    }

    /* compiled from: VirtualEntryBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Pair<? extends Integer, ? extends com.oplus.gallery.framework.abilities.data.model.a<?>>> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(g gVar) {
            super(0);
            this.this$0 = gVar;
        }

        /* Return type fixed from 'kotlin.Pair<java.lang.Integer, com.oplus.gallery.framework.abilities.data.model.a<?>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Pair<? extends Integer, ? extends com.oplus.gallery.framework.abilities.data.model.a<?>> invoke() {
            return new Pair<>(0, this.this$0.a(0));
        }
    }

    public g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13330a = context;
        Lazy lazy = LazyKt.lazy(c.INSTANCE);
        this.d = lazy;
        HashMap<Integer, thc> hashMap = new HashMap<>();
        f(1, R$drawable.main_ic_dolby_vision, hashMap);
        if (((Boolean) lazy.getValue()).booleanValue()) {
            f(2, R$drawable.main_ic_list_olive, hashMap);
        }
        f(3, R$drawable.main_ic_list_gif, hashMap);
        f(4, R$drawable.main_ic_list_portrait_blur, hashMap);
        f(5, R$drawable.main_ic_list_raw, hashMap);
        f(6, R$drawable.main_ic_list_burst, hashMap);
        f(7, R$drawable.main_ic_list_panorama, hashMap);
        f(8, R$drawable.main_ic_list_timelapse, hashMap);
        f(9, R$drawable.main_ic_list_slow_motion, hashMap);
        this.e = hashMap;
    }

    public static int c(int i) {
        switch (i) {
            case 0:
                return R$string.main_title_recycle;
            case 1:
                return R$string.main_title_dolby_vision_album;
            case 2:
                return R$string.model_title_olive;
            case 3:
                return R$string.main_title_mediatype_for_gif;
            case 4:
                return R$string.main_title_mediatype_portrait_blur;
            case 5:
                return R$string.main_title_mediatype_raw;
            case 6:
                return R$string.main_title_mediatype_cshot;
            case 7:
                return R$string.main_title_mediatype_panorama;
            case 8:
                return R$string.main_title_mediatype_fastvideo;
            case 9:
                return R$string.main_title_mediatype_slow_motion;
            case 10:
                return R$string.main_title_safe_box;
            case 11:
                return R$string.main_title_photo_clean;
            default:
                return -1;
        }
    }

    public static String d(int i) {
        switch (i) {
            case 0:
                return "/Local/RecycleAlbum";
            case 1:
                return "/Local/DolbyAlbum";
            case 2:
                return "/Local/OliveAlbum";
            case 3:
                return "/Local/GifAlbum";
            case 4:
                return "/Local/PortraitBlurAlbum";
            case 5:
                return "/Local/RawAlbum";
            case 6:
                return "/Local/CShotAlbum";
            case 7:
                return "/Local/PanoramaAlbum";
            case 8:
                return "/Local/FastVideoAlbum";
            case 9:
                return "/Local/SlowMotionAlbum";
            case 10:
                return "/SafeBox/Model";
            case 11:
                return "/PhotoClean/Model";
            default:
                return "";
        }
    }

    public static void f(int i, int i2, HashMap hashMap) {
        hashMap.put(Integer.valueOf(i), new thc(i2, c(i), i, 0, 2040));
    }

    public final com.oplus.gallery.framework.abilities.data.model.a<?> a(int i) {
        return y45.c(b(i), d(i));
    }

    public final Bundle b(int i) {
        Bundle bundle = new Bundle();
        if (i == 6) {
            int i2 = com.oplus.gallery.business_lib.model.data.local.set.d.F;
            bundle.putIntegerArrayList("bucketIdList", CollectionsKt.arrayListOf(Integer.valueOf(d.b.a("/.AllCShotSet"))));
            bundle.putString("bucketName", this.f13330a.getString(R$string.main_title_mediatype_cshot));
        }
        return bundle;
    }

    public final AlbumViewData e(int i) {
        String str;
        switch (i) {
            case 0:
                str = z1l.f12809a.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 1:
                str = t1l.D0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 2:
                str = t1l.B0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 3:
                str = t1l.C0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 4:
                str = t1l.M0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 5:
                str = t1l.F0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 6:
                str = t1l.y0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 7:
                str = t1l.E0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 8:
                str = t1l.A0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            case 9:
                str = t1l.G0.toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                break;
            default:
                str = "";
                break;
        }
        return new AlbumViewData(str, 0, d(i), true, 0, 0, this.f13330a.getString(c(i)), null, null, null, null, null, 0, 8064, null);
    }

    public LinkedHashMap g() {
        return h();
    }

    public final LinkedHashMap h() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (((Boolean) this.d.getValue()).booleanValue()) {
            linkedHashMap.put(2, a(2));
        }
        linkedHashMap.put(3, a(3));
        boolean z = false;
        if (bq4.e("feature_is_support_portraitblur", false, 6)) {
            linkedHashMap.put(4, a(4));
        }
        linkedHashMap.put(5, a(5));
        linkedHashMap.put(6, a(6));
        linkedHashMap.put(7, a(7));
        linkedHashMap.put(8, a(8));
        linkedHashMap.put(9, a(9));
        linkedHashMap.put(10, a(10));
        linkedHashMap.put(11, a(11));
        if (bq4.e("is_support_dolby_decode", false, 6) && bq4.e("is_support_dolby_encode", false, 6)) {
            z = true;
        }
        if (z) {
            linkedHashMap.put(1, a(1));
        }
        return linkedHashMap;
    }
}
