package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.dyb;
import com.oplus.aiunit.vision.utc;
import com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.AllAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.AllSelectableAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.MyAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.OtherAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.SidePaneSetModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: DataRepository.kt */
@SourceDebugExtension({"SMAP\nDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1499:1\n1855#2,2:1500\n1855#2,2:1502\n1855#2,2:1504\n1855#2,2:1506\n1855#2,2:1508\n1855#2,2:1510\n1855#2,2:1512\n1855#2,2:1514\n1855#2,2:1516\n1855#2,2:1518\n1855#2,2:1520\n1#3:1522\n*S KotlinDebug\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository\n*L\n212#1:1500,2\n217#1:1502,2\n232#1:1504,2\n243#1:1506,2\n248#1:1508,2\n253#1:1510,2\n258#1:1512,2\n266#1:1514,2\n276#1:1516,2\n284#1:1518,2\n293#1:1520,2\n*E\n"})
/* loaded from: classes9.dex */
public final class y45 {

    /* renamed from: a  reason: collision with root package name */
    public static final y45 f12397a = new y45();
    public static final HashMap<String, b> b = new HashMap<>();
    public static boolean c;

    /* compiled from: DataRepository.kt */
    @SourceDebugExtension({"SMAP\nDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository$ExtAlbumModelGetter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1499:1\n1#2:1500\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            fue fue;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Ext/Model")) {
                String string = bundle.getString("path_str");
                if (string != null) {
                    fue b = fue.b(string);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    boolean b2 = y45.b(y45.f12397a, bundle);
                    String string2 = bundle.getString("media-item-path");
                    if (string2 != null) {
                        fue = fue.b(string2);
                    } else {
                        fue = null;
                    }
                    return new hl7(str, b, b2, fue);
                }
                throw new IllegalArgumentException("getAlbumModel TYPE_EXT_ID_ALBUM KEY_PATH_STR value is null");
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public interface b {
        com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str);

        com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str);
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class c implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Label/LabelAlbumSet")) {
                return new vi0(t1l.n, "/Label/LabelAlbumSet", y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Lable/LabelAlbum")) {
                String string = bundle.getString("path_str");
                if (string == null || string.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int i = bundle.getInt("label_id");
                    sum.a("getLabelAlbumModel, labelId:", i, "LabelModelGetter", null);
                    if (i > 0) {
                        fue c = t1l.i1.c(i);
                        Intrinsics.checkNotNullExpressionValue(c, "getChild(...)");
                        return new dh0(c, "/Lable/LabelAlbum", y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("LabelModelGetter getLabelAlbumModel unsupported type: /Lable/LabelAlbum");
                }
                kg8.e("LabelModelGetter", "getLabelAlbumModel, path:" + string, null);
                fue b = fue.b(string);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                return new dh0(b, "/Lable/LabelAlbum", y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class d implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            com.oplus.gallery.framework.abilities.data.model.a aVar;
            com.oplus.gallery.framework.abilities.data.model.a aVar2;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            switch (str.hashCode()) {
                case -1982658907:
                    if (str.equals("Local/CacheMyAlbum")) {
                        return new lgd(bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 4355), y45.b(y45.f12397a, bundle), bundle.getBoolean("is_support_map"));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case -1960954725:
                    if (str.equals("/local/MoreAlbumSet")) {
                        return new vi0(t1l.F, "/local/MoreAlbumSet", false, 4, null);
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case -1824048999:
                    if (str.equals("/Local/Shortcut")) {
                        y45 y45 = y45.f12397a;
                        y45.getClass();
                        aVar = new ShortcutAlbumSetModel(t1l.T, "/Local/Shortcut", y45.b(y45, bundle), bundle, bundle.getBoolean("is_support_map"));
                        return aVar;
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case -1314057871:
                    if (str.equals("Local/CacheAlbum")) {
                        return new mp0(bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 259), y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case -943029936:
                    if (str.equals("/Local/SidePaneSet")) {
                        int i = bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 259);
                        boolean b = y45.b(y45.f12397a, bundle);
                        String string = bundle.getString("model_name", "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return new SidePaneSetModel(i, b, string);
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case -578534506:
                    if (str.equals("/Local/Shortcut/selection")) {
                        return new juj(bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 3), y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case -129469984:
                    if (str.equals("/Local/Shortcut/Edit")) {
                        y45 y452 = y45.f12397a;
                        y452.getClass();
                        aVar2 = new p76(bundle, y45.b(y452, bundle), bundle.getBoolean("is_support_map"));
                        return aVar2;
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 259004013:
                    if (str.equals("Local/AllEntrySet")) {
                        return new sub(bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 259), y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 295331799:
                    if (str.equals("/Local/OpenAllAlbumSet")) {
                        return new xce(bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 3), y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 657236267:
                    if (str.equals("/Local/mediaGroup/selection")) {
                        return new etj(bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 3), bundle, y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 701550770:
                    if (str.equals("/local/MyAlbumSet")) {
                        int i2 = bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 4355);
                        boolean b2 = y45.b(y45.f12397a, bundle);
                        String string2 = bundle.getString("model_name", "");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        return new MyAlbumSetModel(i2, b2, string2, bundle.getBoolean("is_support_map"));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 891077003:
                    if (str.equals("/Local/WidgetSet")) {
                        return new z2o(t1l.o, true);
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 893431344:
                    if (str.equals("/Local/OtherAlbumSet")) {
                        String string3 = bundle.getString("path_str");
                        if (string3 != null) {
                            fue b3 = fue.b(string3);
                            Intrinsics.checkNotNullExpressionValue(b3, "fromString(...)");
                            aVar2 = new vi0(b3, "/Local/OtherAlbumSet", y45.b(y45.f12397a, bundle));
                            return aVar2;
                        }
                        int i3 = bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 259);
                        boolean b4 = y45.b(y45.f12397a, bundle);
                        String string4 = bundle.getString("model_name", "");
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        return new OtherAlbumSetModel(i3, b4, string4);
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 1090713469:
                    if (str.equals("Local/CacheOtherAlbum")) {
                        return new dle(bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 259), y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 1184673812:
                    if (str.equals("/Local/AllSet")) {
                        int i4 = bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 259);
                        boolean b5 = y45.b(y45.f12397a, bundle);
                        String string5 = bundle.getString("model_name", "");
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        return new AllAlbumSetModel(i4, b5, string5);
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 1275983644:
                    if (str.equals("/Local/pickedRecommendAlbumSet")) {
                        aVar = new vi0(t1l.f0, "/Local/pickedRecommendAlbumSet", y45.b(y45.f12397a, bundle));
                        return aVar;
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 1800039774:
                    if (str.equals("/Local/AllSelectableSet")) {
                        int i5 = bundle.getInt(RequestParamConstant.RSP_KEY_MODE, 259);
                        boolean b6 = y45.b(y45.f12397a, bundle);
                        String string6 = bundle.getString("model_name", "");
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        return new AllSelectableAlbumSetModel(i5, b6, string6);
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                case 2085002350:
                    if (str.equals("/Local/mediaGroup")) {
                        return new bpc(bundle, y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
                default:
                    throw new UnsupportedOperationException("getAlbumSetModel unsupported type: ".concat(str));
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:100:0x0233, code lost:
            if (r9.equals("/Local/LocalAlbum") != false) goto L_0x0235;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:101:0x0235, code lost:
            r7 = r8.getString("path_str");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:102:0x0239, code lost:
            if (r7 == null) goto L_0x024f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:103:0x023b, code lost:
            r7 = com.oplus.aiunit.vision.fue.b(r7);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, "fromString(...)");
            r0 = new com.oplus.aiunit.vision.dh0(r7, r9, com.oplus.aiunit.vision.y45.b(com.oplus.aiunit.vision.y45.f12397a, r8));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:105:0x0258, code lost:
            throw new java.lang.IllegalArgumentException("getAlbumModel unsupported type: ".concat(r9));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x0132, code lost:
            if (r9.equals("/Local/CameraAlbum") != false) goto L_0x0235;
         */
        @Override // com.oplus.aiunit.vision.y45.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.framework.abilities.data.model.a b(android.os.Bundle r8, java.lang.String r9) {
            /*
            // Method dump skipped, instructions count: 972
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y45.d.b(android.os.Bundle, java.lang.String):com.oplus.gallery.framework.abilities.data.model.a");
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class e implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            dyb.a aVar;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            boolean b = y45.b(y45.f12397a, bundle);
            Serializable serializable = bundle.getSerializable("key_location_sorter");
            if (serializable instanceof dyb.a) {
                aVar = (dyb.a) serializable;
            } else {
                aVar = null;
            }
            return new dyb(b, aVar);
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Location/LocationAlbum")) {
                String string = bundle.getString("path_str");
                boolean z2 = false;
                if (string == null || string.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String string2 = bundle.getString("location_name");
                    if3.b("getLocationAlbumModel, locationName:", string2, "LocationModelGetter", null);
                    if (string2 == null || string2.length() == 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        fue e = t1l.f1.e(string2);
                        Intrinsics.checkNotNullExpressionValue(e, "getChild(...)");
                        return new dh0(e, "/Location/LocationAlbum", y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("LocationModelGetter getLocationAlbumModel unsupported type:/Location/LocationAlbum");
                }
                kg8.e("LocationModelGetter", "getLocationAlbumModel, path:" + string, null);
                fue b = fue.b(string);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                return new dh0(b, "/Location/LocationAlbum", y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    @SourceDebugExtension({"SMAP\nDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository$MemoriesModelGetter\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,1499:1\n31#2,6:1500\n*S KotlinDebug\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository$MemoriesModelGetter\n*L\n1136#1:1500,6\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Memories/MemoriesAlbumSet")) {
                return new gtc(t1l.k, y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Memories/MemoriesAlbum")) {
                String string = bundle.getString("path_str");
                if (string == null || string.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int i = bundle.getInt("memories_id");
                    long nanoTime = System.nanoTime();
                    utc.b j = utc.j(i);
                    long nanoTime2 = System.nanoTime() - nanoTime;
                    StringBuilder sb = new StringBuilder("getAlbumModel, memoriesId:");
                    sb.append(i);
                    sb.append(" memoriesEntry=");
                    sb.append(j);
                    sb.append(" time=");
                    x63.b(sb, nanoTime2, "MemoriesModelGetter", null);
                    if (j != null) {
                        fue c = t1l.N0.c(i);
                        Intrinsics.checkNotNullExpressionValue(c, "getChild(...)");
                        return new usc(c, j.b, j.c, j.d, j.e, y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("MemoriesModelGetter getAlbumSetModel unsupported type: /Memories/MemoriesAlbum");
                }
                kg8.e("MemoriesModelGetter", "getAlbumModel, path:" + string + " bundle:" + bundle, null);
                String string2 = bundle.getString("memories_name");
                int i2 = bundle.getInt("memories_type");
                int i3 = bundle.getInt("memories_count");
                String string3 = bundle.getString("memories_sub_title");
                fue b = fue.b(string);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                return new usc(b, string2, i2, string3, i3, y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class g implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            return new vi0(u1l.f10621a, "/Mtp/MtpAlbumSet", false, 4, null);
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            fue b = fue.b(bundle.getString("path_str"));
            Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
            return new dh0(b, "/Mtp/MtpAlbum", false);
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class h implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            int hashCode = str.hashCode();
            if (hashCode != -2095241469) {
                if (hashCode != 1100642256) {
                    if (hashCode == 1300031251 && str.equals("/Person/PersonAlbumSet")) {
                        return new oxe(y45.b(y45.f12397a, bundle));
                    }
                } else if (str.equals("/Person/ExplorePersonAlbumSet")) {
                    return new jf7(y45.b(y45.f12397a, bundle));
                }
            } else if (str.equals("/Person/PersonOtherAlbumSet")) {
                return new gle(y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException("unsupported type: ".concat(str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Person/PersonAlbum")) {
                String string = bundle.getString("path_str");
                if (string == null || string.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    long j = bundle.getLong("group_id");
                    db1.a("getPersonAlbumModel, groupId:", j, "PersonModelGetter", null);
                    if (j > 0) {
                        fue d = v1l.d.d(j);
                        Intrinsics.checkNotNullExpressionValue(d, "getChild(...)");
                        return new vwe(d, y45.b(y45.f12397a, bundle));
                    }
                    throw new UnsupportedOperationException("PersonModelGetter getAlbumModel unsupported type: /Person/PersonAlbum");
                }
                kg8.e("PersonModelGetter", "getPersonAlbumModel, path:" + string, null);
                fue b = fue.b(string);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                return new vwe(b, y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class i implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/PersonPet/PersonPetGroupAlbumSet")) {
                return new k1f(y45.b(y45.f12397a, bundle));
            }
            if (Intrinsics.areEqual(str, "/PersonPet/PersonPetAlbumSet")) {
                return new rze(y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            com.oplus.gallery.framework.abilities.data.model.a aVar;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            int hashCode = str.hashCode();
            boolean z = false;
            if (hashCode == -983582202) {
                if (str.equals("/PersonPet/PersonAlbum")) {
                    String string = bundle.getString("path_str");
                    if (string == null || string.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        long j = bundle.getLong("group_id");
                        kg8.c("PersonPetModelGetter", 3, new z45(j));
                        if (j > 0) {
                            fue d = v1l.d.d(j);
                            Intrinsics.checkNotNullExpressionValue(d, "getChild(...)");
                            return new vwe(d, y45.b(y45.f12397a, bundle));
                        }
                        throw new UnsupportedOperationException("PersonModelGetter getAlbumModel unsupported type: /PersonPet/PersonAlbum");
                    }
                    kg8.c("PersonPetModelGetter", 3, new a55(string));
                    fue b = fue.b(string);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    aVar = new vwe(b, y45.b(y45.f12397a, bundle));
                    return aVar;
                }
                throw new UnsupportedOperationException("unsupported type: ".concat(str));
            } else if (hashCode != 1600878150) {
                if (hashCode == 1835132452 && str.equals("/PersonPet/PetAlbum")) {
                    String string2 = bundle.getString("path_str");
                    if (string2 == null || string2.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        long j2 = bundle.getLong("group_id");
                        kg8.c("PersonPetModelGetter", 3, new b55(j2));
                        if (j2 > 0) {
                            fue d2 = x1l.b.d(j2);
                            Intrinsics.checkNotNullExpressionValue(d2, "getChild(...)");
                            return new p3f(d2, y45.b(y45.f12397a, bundle));
                        }
                        throw new UnsupportedOperationException("PersonPetModelGetter getAlbumModel unsupported type: /PersonPet/PetAlbum");
                    }
                    kg8.c("PersonPetModelGetter", 3, new c55(string2));
                    fue b2 = fue.b(string2);
                    Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
                    aVar = new p3f(b2, y45.b(y45.f12397a, bundle));
                    return aVar;
                }
                throw new UnsupportedOperationException("unsupported type: ".concat(str));
            } else {
                if (str.equals("/PersonPet/PersonPetGroupAlbum")) {
                    String string3 = bundle.getString("path_str");
                    if (string3 == null || string3.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        long j3 = bundle.getLong("group_id");
                        kg8.c("PersonPetModelGetter", 3, new d55(j3));
                        if (j3 > 0) {
                            fue d3 = w1l.c.d(j3);
                            Intrinsics.checkNotNullExpressionValue(d3, "getChild(...)");
                            return new r0f(d3, y45.b(y45.f12397a, bundle));
                        }
                        throw new UnsupportedOperationException("PersonPetModelGetter getAlbumModel unsupported type: /PersonPet/PersonPetGroupAlbum");
                    }
                    kg8.c("PersonPetModelGetter", 3, new e55(string3));
                    fue b3 = fue.b(string3);
                    Intrinsics.checkNotNullExpressionValue(b3, "fromString(...)");
                    aVar = new r0f(b3, y45.b(y45.f12397a, bundle));
                    return aVar;
                }
                throw new UnsupportedOperationException("unsupported type: ".concat(str));
            }
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class j implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            return new dcf();
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class k implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Picked/DayAlbum")) {
                String string = bundle.getString("path_str");
                if (string == null) {
                    return new e5h(y1l.b, str, y45.b(y45.f12397a, bundle));
                }
                fue b = fue.b(string);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                return new e5h(b, str, y45.b(y45.f12397a, bundle));
            } else if (Intrinsics.areEqual(str, "/Picked/YearMonthAlbum")) {
                String string2 = bundle.getString("path_str");
                if (string2 == null) {
                    return new ux1(y1l.f12362a, str, y45.b(y45.f12397a, bundle));
                }
                fue b2 = fue.b(string2);
                Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
                return new ux1(b2, str, y45.b(y45.f12397a, bundle));
            } else {
                throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
            }
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class l implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            return new y8j();
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class m implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Share/Model")) {
                String string = bundle.getString("path_str");
                if (string != null) {
                    fue b = fue.b(string);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    return new dh0(b, str, false);
                }
                throw new IllegalArgumentException(lda.b("getAlbumModel TYPE_SHARE_MODEL unsupported type: ", str));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class n implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Shared/SharedAlbumSet")) {
                int i = bundle.getInt(RequestParamConstant.RSP_KEY_MODE);
                fue fue = a2l.f1766a;
                Intrinsics.checkNotNullParameter(fue, "path");
                if ((i & 2048) != 0) {
                    fue = b2l.a(fue, "FilterLocal");
                }
                return new vi0(fue, "/Shared/SharedAlbumSet", false, 4, null);
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Shared/SharedAlbum")) {
                String string = bundle.getString("path_str");
                if (string == null) {
                    string = "";
                }
                fue b = fue.b(string);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                return new fcm("/Shared/SharedAlbum", b, false, true);
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class o implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            boolean z = false;
            if (Intrinsics.areEqual(str, "/Local/FilePathAlbum")) {
                String string = bundle.getString("path_str");
                if (string != null) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_FILE_PATH_LIST");
                    int i = bundle.getInt("KEY_MEDIA_TYPE_SUPPORT");
                    int i2 = bundle.getInt("KEY_ORDER_TYPE");
                    boolean b = y45.b(y45.f12397a, bundle);
                    if (stringArrayList == null || stringArrayList.isEmpty()) {
                        z = true;
                    }
                    if (!z) {
                        fue b2 = fue.b(string);
                        Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
                        return new k3l(b2, i, stringArrayList, i2, b);
                    }
                    throw new IllegalArgumentException(lda.b("getAlbumModel, filePathList isNullOrEmpty, unsupported type: ", str));
                }
                throw new IllegalArgumentException(lda.b("getAlbumModel unsupported type: ", str));
            } else if (Intrinsics.areEqual(str, "/Local/IdListAlbum")) {
                String string2 = bundle.getString("path_str");
                if (string2 != null) {
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_ID_LIST");
                    int i3 = bundle.getInt("KEY_MEDIA_TYPE_SUPPORT");
                    int i4 = bundle.getInt("KEY_ORDER_TYPE");
                    boolean b3 = y45.b(y45.f12397a, bundle);
                    if (stringArrayList2 == null || stringArrayList2.isEmpty()) {
                        z = true;
                    }
                    if (!z) {
                        fue b4 = fue.b(string2);
                        Intrinsics.checkNotNullExpressionValue(b4, "fromString(...)");
                        return new l3l(b4, i3, stringArrayList2, i4, b3);
                    }
                    throw new IllegalArgumentException(lda.b("getAlbumModel, idsList isNullOrEmpty, unsupported type: ", str));
                }
                throw new IllegalArgumentException(lda.b("getAlbumModel unsupported type: ", str));
            } else {
                throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
            }
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class p implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException(lda.b("getAlbumSetModel unsupported type:", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Study/StudyAlbum")) {
                fue b = fue.b(bundle.getString("path_str"));
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                return new dh0(b, "/Study/StudyAlbum", y45.b(y45.f12397a, bundle));
            }
            throw new UnsupportedOperationException(lda.b("getAlbumModel unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    @SourceDebugExtension({"SMAP\nDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository$TimelineModelGetter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1499:1\n1#2:1500\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class q implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException();
        }

        /* JADX WARNING: Removed duplicated region for block: B:29:0x006e  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x008e  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x0099  */
        @Override // com.oplus.aiunit.vision.y45.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.framework.abilities.data.model.a b(android.os.Bundle r9, java.lang.String r10) {
            /*
                r8 = this;
                java.lang.String r8 = "type"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r8)
                java.lang.String r8 = "bundle"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r8)
                java.lang.String r8 = "/Local/TimelineAlbum"
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r8)
                if (r8 == 0) goto L_0x00a5
                java.lang.String r8 = "is_support_revert_order"
                r0 = 1
                boolean r8 = r9.getBoolean(r8, r0)
                if (r8 == 0) goto L_0x0026
                com.oplus.aiunit.vision.y45 r1 = com.oplus.aiunit.vision.y45.f12397a
                boolean r1 = com.oplus.aiunit.vision.y45.b(r1, r9)
                if (r1 == 0) goto L_0x0026
                r1 = r0
                goto L_0x0027
            L_0x0026:
                r1 = 0
            L_0x0027:
                java.lang.String r2 = "path_str"
                java.lang.String r2 = r9.getString(r2)
                if (r2 == 0) goto L_0x003f
                com.oplus.aiunit.vision.fcm r9 = new com.oplus.aiunit.vision.fcm
                com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.fue.b(r2)
                java.lang.String r2 = "fromString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                r9.<init>(r10, r0, r1, r8)
                goto L_0x00a4
            L_0x003f:
                java.lang.String r2 = "mode"
                int r9 = r9.getInt(r2)
                r2 = r9 & 3
                r3 = 2
                r4 = 3
                r5 = 1024(0x400, float:1.435E-42)
                r6 = 256(0x100, float:3.59E-43)
                if (r2 != r4) goto L_0x0050
                goto L_0x006b
            L_0x0050:
                r2 = r9 & 4
                r7 = 4
                if (r2 != r7) goto L_0x0057
                r2 = r6
                goto L_0x006c
            L_0x0057:
                r2 = r9 & 1
                if (r2 != r0) goto L_0x005d
                r2 = r0
                goto L_0x006c
            L_0x005d:
                r2 = r9 & 2
                if (r2 != r3) goto L_0x0063
                r2 = r3
                goto L_0x006c
            L_0x0063:
                r2 = r9 & 512(0x200, float:7.17E-43)
                r7 = 512(0x200, float:7.17E-43)
                if (r2 != r7) goto L_0x006b
                r2 = r5
                goto L_0x006c
            L_0x006b:
                r2 = r4
            L_0x006c:
                if (r2 == r0) goto L_0x008e
                if (r2 == r3) goto L_0x008b
                if (r2 == r4) goto L_0x0088
                if (r2 == r6) goto L_0x0085
                if (r2 != r5) goto L_0x0079
                com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.t1l.S0
                goto L_0x0090
            L_0x0079:
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r10 = "TimelineModel not support mode:"
                java.lang.String r9 = com.oplus.aiunit.vision.bic.a(r10, r9)
                r8.<init>(r9)
                throw r8
            L_0x0085:
                com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.t1l.R0
                goto L_0x0090
            L_0x0088:
                com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.t1l.O0
                goto L_0x0090
            L_0x008b:
                com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.t1l.Q0
                goto L_0x0090
            L_0x008e:
                com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.t1l.P0
            L_0x0090:
                java.lang.String r2 = "path"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
                r9 = r9 & 2048(0x800, float:2.87E-42)
                if (r9 == 0) goto L_0x009f
                java.lang.String r9 = "FilterLocal"
                com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.b2l.a(r0, r9)
            L_0x009f:
                com.oplus.aiunit.vision.fcm r9 = new com.oplus.aiunit.vision.fcm
                r9.<init>(r10, r0, r1, r8)
            L_0x00a4:
                return r9
            L_0x00a5:
                java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
                java.lang.String r9 = "unsupported type: "
                java.lang.String r9 = com.oplus.aiunit.vision.lda.b(r9, r10)
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y45.q.b(android.os.Bundle, java.lang.String):com.oplus.gallery.framework.abilities.data.model.a");
        }
    }

    /* compiled from: DataRepository.kt */
    /* loaded from: classes9.dex */
    public static final class r implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Travel/TravelAllAlbumSet")) {
                boolean b = y45.b(y45.f12397a, bundle);
                kg8.c("TravelModelGetter", 3, new h55(b));
                return new iwm(b);
            } else if (Intrinsics.areEqual(str, "/Travel/TravelYearAlbumSet")) {
                y45 y45 = y45.f12397a;
                fue a2 = y45.a(y45, bundle);
                if (a2 == null) {
                    fue fue = c2l.f2626a;
                    a2 = c2l.b;
                }
                boolean b2 = y45.b(y45, bundle);
                kg8.c("TravelModelGetter", 3, new i55(b2));
                return new i1n(a2, b2);
            } else {
                kg8.H("TravelModelGetter", 3, new j55(str));
                throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
            }
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Travel/TravelAlbum")) {
                y45 y45 = y45.f12397a;
                fue a2 = y45.a(y45, bundle);
                if (a2 == null) {
                    a2 = c2l.c;
                }
                kg8.c("TravelModelGetter", 3, new f55(a2));
                return new cwm(a2, y45.b(y45, bundle));
            }
            kg8.H("TravelModelGetter", 3, new g55(str));
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    /* compiled from: DataRepository.kt */
    @SourceDebugExtension({"SMAP\nDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository$UriModelGetter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1499:1\n13309#2,2:1500\n*S KotlinDebug\n*F\n+ 1 DataRepository.kt\ncom/oplus/gallery/framework/abilities/data/DataRepository$UriModelGetter\n*L\n1306#1:1500,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class s implements b {
        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a a(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }

        @Override // com.oplus.aiunit.vision.y45.b
        public final com.oplus.gallery.framework.abilities.data.model.a b(Bundle bundle, String str) {
            List list;
            List list2;
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (Intrinsics.areEqual(str, "/Uri/UriAlbum")) {
                String string = bundle.getString("path_str");
                if (string != null) {
                    String[] stringArray = bundle.getStringArray("key_uri_array");
                    z6n z6n = null;
                    if (stringArray != null) {
                        Intrinsics.checkNotNull(stringArray);
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : stringArray) {
                            Uri parse = Uri.parse(str2);
                            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                            arrayList.add(parse);
                        }
                        list = CollectionsKt.toList(arrayList);
                    } else {
                        list = null;
                    }
                    String[] stringArray2 = bundle.getStringArray("key_mime_type_array");
                    if (stringArray2 != null) {
                        Intrinsics.checkNotNull(stringArray2);
                        list2 = ArraysKt.toList(stringArray2);
                    } else {
                        list2 = null;
                    }
                    if (list == null || list2 == null) {
                        kg8.o("UriModelGetter", "getAlbumModel, uris or mimeTypes is null, return null, uris is " + list + ", mimeTypes is " + list2, null);
                    } else {
                        fue b = fue.b(string);
                        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                        z6n = new z6n(b, list, list2);
                    }
                    if (z6n != null) {
                        return z6n;
                    }
                }
                throw new IllegalArgumentException(lda.b("getAlbumModel TYPE_URIS_MODEL unsupported type: ", str));
            }
            throw new UnsupportedOperationException(lda.b("unsupported type: ", str));
        }
    }

    static {
        HashMap<String, b> hashMap;
        d dVar = new d();
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{"/Local/AllSet", "/Local/SidePaneSet", "/Local/AllSelectableSet", "Local/AllEntrySet", "/Local/AllPicture", "/Local/LocalAlbum", "/Local/EnhanceTextAlbum", "/Local/CreateNewAlbumModel", "/Local/FavoritesAlbum", "/Local/CameraAlbum", "/Local/OtherAlbumSet", "/Local/CShotAlbum", "/Local/FastVideoAlbum", "/Local/OliveAlbum", "/Local/GifAlbum", "/Local/PortraitBlurAlbum", "/Local/PanoramaAlbum", "/Local/RawAlbum", "/Local/SlowMotionAlbum", "/Local/LogVideoAlbum", "/Local/RecycleAlbum", "/Local/album/ext/doubleExposure", "/Local/VideoAlbum", "/Local/DolbyAlbum", "/Local/CardCaseAlbum", "/Local/WidgetAlbum", "/Local/WidgetDisplayListAlbum", "/Local/WidgetSet", "/Local/CshotDetailAlbum", "Local/CacheAlbum", "Local/CacheOtherAlbum", "Local/CacheMyAlbum", "/local/MyAlbumSet", "/local/MoreAlbumSet", "/Local/Shortcut", "/Local/Shortcut/selection", "/Local/Shortcut/Edit", "/Local/mediaGroup", "/Local/mediaGroup/selection", "/Local/pickedRecommendAlbumSet", "/Local/OpenAllAlbumSet"}).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = b;
            if (!hasNext) {
                break;
            }
            hashMap.put((String) it.next(), dVar);
        }
        c cVar = new c();
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"/Lable/LabelAlbum", "/Label/LabelAlbumSet"})) {
            hashMap.put(str, cVar);
        }
        hashMap.put("/Study/StudyAlbum", new p());
        i iVar = new i();
        for (String str2 : CollectionsKt.listOf((Object[]) new String[]{"/PersonPet/PersonPetGroupAlbumSet", "/PersonPet/PersonPetAlbumSet", "/PersonPet/PersonPetGroupAlbum", "/PersonPet/PersonAlbum", "/PersonPet/PetAlbum"})) {
            hashMap.put(str2, iVar);
        }
        h hVar = new h();
        for (String str3 : CollectionsKt.listOf((Object[]) new String[]{"/Person/PersonAlbum", "/Person/PersonAlbumSet", "/Person/PersonOtherAlbumSet", "/Person/ExplorePersonAlbumSet"})) {
            hashMap.put(str3, hVar);
        }
        e eVar = new e();
        for (String str4 : CollectionsKt.listOf((Object[]) new String[]{"/Location/LocationAlbum", "/Location/LocationAlbumSet"})) {
            hashMap.put(str4, eVar);
        }
        f fVar = new f();
        for (String str5 : CollectionsKt.listOf((Object[]) new String[]{"/Memories/MemoriesAlbum", "/Memories/MemoriesAlbumSet"})) {
            hashMap.put(str5, fVar);
        }
        g gVar = new g();
        for (String str6 : CollectionsKt.listOf((Object[]) new String[]{"/Mtp/MtpAlbum", "/Mtp/MtpAlbumSet"})) {
            hashMap.put(str6, gVar);
        }
        n nVar = new n();
        for (String str7 : CollectionsKt.listOf((Object[]) new String[]{"/Shared/SharedAlbum", "/Shared/SharedAlbumSet"})) {
            hashMap.put(str7, nVar);
        }
        hashMap.put("/Local/TimelineAlbum", new q());
        k kVar = new k();
        for (String str8 : CollectionsKt.listOf((Object[]) new String[]{"/Picked/DayAlbum", "/Picked/YearMonthAlbum"})) {
            hashMap.put(str8, kVar);
        }
        o oVar = new o();
        for (String str9 : CollectionsKt.listOf((Object[]) new String[]{"/Local/FilePathAlbum", "/Local/IdListAlbum"})) {
            hashMap.put(str9, oVar);
        }
        r rVar = new r();
        for (String str10 : CollectionsKt.listOf((Object[]) new String[]{"/Travel/TravelAlbum", "/Travel/TravelAllAlbumSet", "/Travel/TravelYearAlbumSet"})) {
            hashMap.put(str10, rVar);
        }
        hashMap.put("/Share/Model", new m());
        hashMap.put("/Uri/UriAlbum", new s());
        hashMap.put("/SafeBox/Model", new l());
        hashMap.put("/PhotoClean/Model", new j());
        hashMap.put("/Ext/Model", new a());
    }

    public static final fue a(y45 y45, Bundle bundle) {
        y45.getClass();
        String string = bundle.getString("path_str");
        if (string == null) {
            return null;
        }
        if (!(!StringsKt.isBlank(string))) {
            string = null;
        }
        if (string != null) {
            return fue.b(string);
        }
        return null;
    }

    public static final boolean b(y45 y45, Bundle bundle) {
        y45.getClass();
        Object obj = bundle.get("is_positive_order");
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        return e01.j().e();
    }

    @JvmStatic
    public static final com.oplus.gallery.framework.abilities.data.model.a c(Bundle bundle, String str) {
        com.oplus.gallery.framework.abilities.data.model.a aVar;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        b bVar = b.get(str);
        if (bVar != null && (aVar = (com.oplus.gallery.framework.abilities.data.model.a) qi8.b(lda.b("getAlbumModel ", str), new k55(bVar, str, bundle))) != null) {
            return aVar;
        }
        throw new UnsupportedOperationException(lda.b("getAlbumModel error, type=", str));
    }

    @JvmStatic
    public static final com.oplus.gallery.framework.abilities.data.model.a d(Bundle bundle, String str) {
        com.oplus.gallery.framework.abilities.data.model.a a2;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        b bVar = b.get(str);
        if (bVar != null && (a2 = bVar.a(bundle, str)) != null) {
            return a2;
        }
        throw new UnsupportedOperationException(lda.b("type: ", str));
    }

    public static String e(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        String name = wmc.getClass().getName();
        if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.a.class.getName())) {
            return "/Local/AllPicture";
        }
        if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.r.class.getName())) {
            return "/Local/LocalAlbum";
        }
        if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.q.class.getName())) {
            return "/Local/FavoritesAlbum";
        }
        if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.p.class.getName())) {
            return "/Local/EnhanceTextAlbum";
        }
        if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.b.class.getName())) {
            return "/Local/CameraAlbum";
        }
        if (Intrinsics.areEqual(name, xx4.class.getName())) {
            return "/Local/CreateNewAlbumModel";
        }
        if (!Intrinsics.areEqual(name, wke.class.getName())) {
            if (Intrinsics.areEqual(name, had.class.getName())) {
                return "/Mtp/MtpAlbumSet";
            }
            if (Intrinsics.areEqual(name, gad.class.getName())) {
                return "/Mtp/MtpAlbum";
            }
            if (Intrinsics.areEqual(name, hxe.class.getName())) {
                return "/Person/PersonAlbumSet";
            }
            if (Intrinsics.areEqual(name, cye.class.getName())) {
                return "/PersonPet/PersonPetAlbumSet";
            }
            if (Intrinsics.areEqual(name, z0f.class.getName())) {
                return "/PersonPet/PersonPetGroupAlbumSet";
            }
            if (Intrinsics.areEqual(name, fle.class.getName())) {
                return "/Person/PersonOtherAlbumSet";
            }
            if (Intrinsics.areEqual(name, if7.class.getName())) {
                return "/Person/ExplorePersonAlbumSet";
            }
            if (Intrinsics.areEqual(name, uwe.class.getName())) {
                return "/PersonPet/PersonAlbum";
            }
            if (Intrinsics.areEqual(name, n0f.class.getName())) {
                return "/PersonPet/PersonPetGroupAlbum";
            }
            if (Intrinsics.areEqual(name, l3f.class.getName())) {
                return "/PersonPet/PetAlbum";
            }
            if (Intrinsics.areEqual(name, cyb.class.getName())) {
                return "/Location/LocationAlbumSet";
            }
            if (Intrinsics.areEqual(name, byb.class.getName())) {
                return "/Location/LocationAlbum";
            }
            if (Intrinsics.areEqual(name, ehb.class.getName())) {
                return "/Label/LabelAlbumSet";
            }
            if (Intrinsics.areEqual(name, ngb.class.getName())) {
                return "/Lable/LabelAlbum";
            }
            if (Intrinsics.areEqual(name, qel.class.getName())) {
                return "/Study/StudyAlbum";
            }
            if (Intrinsics.areEqual(name, etc.class.getName())) {
                return "/Memories/MemoriesAlbumSet";
            }
            if (Intrinsics.areEqual(name, ssc.class.getName())) {
                return "/Memories/MemoriesAlbum";
            }
            if (Intrinsics.areEqual(name, efk.class.getName())) {
                return "/Shared/SharedAlbumSet";
            }
            if (Intrinsics.areEqual(name, kbk.class.getName())) {
                return "/Shared/SharedAlbum";
            }
            if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.s.class.getName())) {
                return "/Local/VideoAlbum";
            }
            if (Intrinsics.areEqual(name, aim.class.getName())) {
                return "/Local/TitleAlbum";
            }
            if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.c.class.getName())) {
                return "/Local/CardCaseAlbum";
            }
            if (Intrinsics.areEqual(name, v1o.class.getName())) {
                return "/Local/WidgetAlbum";
            }
            if (Intrinsics.areEqual(name, i2o.class.getName())) {
                return "/Local/WidgetDisplayListAlbum";
            }
            if (!Intrinsics.areEqual(name, cle.class.getName())) {
                if (Intrinsics.areEqual(name, kgd.class.getName())) {
                    return "/local/MyAlbumSet";
                }
                if (Intrinsics.areEqual(name, xoc.class.getName())) {
                    return "/Local/mediaGroup";
                }
                if (Intrinsics.areEqual(name, w3d.class.getName())) {
                    return "/local/MoreAlbumSet";
                }
                if (Intrinsics.areEqual(name, hwm.class.getName())) {
                    return "/Travel/TravelAllAlbumSet";
                }
                if (Intrinsics.areEqual(name, h1n.class.getName())) {
                    return "/Travel/TravelYearAlbumSet";
                }
                if (Intrinsics.areEqual(name, wvm.class.getName())) {
                    return "/Travel/TravelAlbum";
                }
                if (Intrinsics.areEqual(name, kji.class.getName())) {
                    return "/Local/RecycleAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.f.class.getName())) {
                    return "/Local/DolbyAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.j.class.getName())) {
                    return "/Local/OliveAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.h.class.getName())) {
                    return "/Local/GifAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.l.class.getName())) {
                    return "/Local/PortraitBlurAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.m.class.getName())) {
                    return "/Local/RawAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.e.class.getName())) {
                    return "/Local/CShotAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.k.class.getName())) {
                    return "/Local/PanoramaAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.g.class.getName())) {
                    return "/Local/FastVideoAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.n.class.getName())) {
                    return "/Local/SlowMotionAlbum";
                }
                if (Intrinsics.areEqual(name, com.oplus.gallery.business_lib.model.data.local.set.i.class.getName())) {
                    return "/Local/LogVideoAlbum";
                }
                return "";
            }
        }
        return "/Local/OtherAlbumSet";
    }
}
