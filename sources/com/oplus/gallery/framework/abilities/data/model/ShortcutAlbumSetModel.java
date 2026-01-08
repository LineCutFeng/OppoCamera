package com.oplus.gallery.framework.abilities.data.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.CursorIndexOutOfBoundsException;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.apa;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bkk;
import com.oplus.aiunit.vision.cg2;
import com.oplus.aiunit.vision.ckk;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.dm0;
import com.oplus.aiunit.vision.dpc;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.ida;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.nmk;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.oz1;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.pr7;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.t8j;
import com.oplus.aiunit.vision.tg2;
import com.oplus.aiunit.vision.u7n;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.vjk;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.vxb;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShortcutAlbumSetModel.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001(B/\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010!\u001a\u00020\u0012\u0012\u0006\u0010\"\u001a\u00020\u0019\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b%\u0010&J\b\u0010\u0006\u001a\u00020\u0005H\u0003J\u001e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0019\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0016\u0010\u0016\u001a\u00020\u00152\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0017J\u0016\u0010\u0017\u001a\u00020\u00152\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0017J\u0016\u0010\u0018\u001a\u00020\u00152\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel;", "Lcom/oplus/aiunit/vision/vi0;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumMovable;", "Lcom/oplus/aiunit/vision/apa;", "Lcom/oplus/aiunit/vision/ida;", "", "queryMaxSort", "", "Lcom/oplus/aiunit/vision/fue;", "pathList", "Landroid/content/ContentValues;", "getShoutCutContentValuesByPathList", "path", "getSpecialAlbumIdWithPath", "(Lcom/oplus/aiunit/vision/fue;)Ljava/lang/Integer;", "albumId", "sort", Downloads.Impl.COLUMN_FLAGS, "", SmartOpenProvider.COLUMN_ALBUM_NAME, "buildShortcutContentValues", "", "moveOutShortcutAlbumSet", "moveInShortcutAlbumSet", "moveInSidePane", "", "status", "updateSafeBoxStatus", "isSupportMap", "supportMap", "Z", "getSupportMap", "()Z", "modelType", "isPositiveOrder", "Landroid/os/Bundle;", "bundle", "<init>", "(Lcom/oplus/aiunit/vision/fue;Ljava/lang/String;ZLandroid/os/Bundle;Z)V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShortcutAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,499:1\n1603#2,9:500\n1855#2:509\n1856#2:511\n1612#2:512\n1855#2,2:513\n1855#2,2:518\n1855#2,2:520\n1#3:510\n1#3:515\n37#4,2:516\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel\n*L\n113#1:500,9\n113#1:509\n113#1:511\n113#1:512\n115#1:513,2\n218#1:518,2\n265#1:520,2\n113#1:510\n145#1:516,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ShortcutAlbumSetModel extends vi0 implements AlbumMovable, apa, ida {
    public static final a Companion = new a();
    private static final String SHORTCUT_LIMIT;
    private static final String TAG;
    private static final int ZERO;
    private final boolean supportMap;

    /* compiled from: ShortcutAlbumSetModel.kt */
    @SourceDebugExtension({"SMAP\nShortcutAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,499:1\n1855#2,2:500\n1855#2,2:502\n1855#2,2:504\n215#3,2:506\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel$Companion\n*L\n315#1:500,2\n458#1:502,2\n461#1:504,2\n480#1:506,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* compiled from: ShortcutAlbumSetModel.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel$a$a */
        /* loaded from: classes9.dex */
        public static final class C0785a extends Lambda implements Function0<String> {
            public static final C0785a INSTANCE = new C0785a();

            public C0785a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "findTargetOrderPositionList, anchorAlbumId=-1";
            }
        }

        /* compiled from: ShortcutAlbumSetModel.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updateListOrder, not update";
            }
        }

        /* compiled from: ShortcutAlbumSetModel.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $anchorAlbumId;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i) {
                super(0);
                this.$anchorAlbumId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updateListOrder id same, albumId=" + this.$anchorAlbumId;
            }
        }

        /* compiled from: ShortcutAlbumSetModel.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updateListOrder, firstData is null";
            }
        }

        /* compiled from: ShortcutAlbumSetModel.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            final /* synthetic */ int $anchorAlbumId;
            final /* synthetic */ Map<Integer, Integer> $subOrderMap;
            final /* synthetic */ int $targetOrderPosition;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(Map<Integer, Integer> map, int i, int i2) {
                super(0);
                this.$subOrderMap = map;
                this.$targetOrderPosition = i;
                this.$anchorAlbumId = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "saveOrderToDb, map=" + this.$subOrderMap + ", position=" + this.$targetOrderPosition + ", albumId=" + this.$anchorAlbumId;
            }
        }

        @JvmStatic
        public static List a(int i) {
            if (i == -1) {
                kg8.c(ShortcutAlbumSetModel.TAG, 3, C0785a.INSTANCE);
                Intrinsics.checkNotNullExpressionValue("album_shortcut.shortcut_album_id  IS NULL AND album.flags & 32  !=  32 AND album.flags & 256  !=  256", "toString(...)");
                t8j t8j = new t8j();
                t8j.j(CollectionsKt.mutableListOf("album.album_id", "album.flags", "album.ordered_position", "album.ordered_sub_position"));
                t8j.b(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
                t8j.e("album_shortcut");
                t8j.g("album.album_id  =  album_shortcut.shortcut_album_id");
                t8j.k(w07.d("album_shortcut.shortcut_album_id  IS NULL AND album.flags & 32  !=  32 AND album.flags & 256  !=  256"));
                t8j.h("album.ordered_position , album.ordered_sub_position  ASC");
                t8j.f("1");
                return c(t8j.toString());
            }
            t8j t8j2 = new t8j();
            t8j2.j(CollectionsKt.mutableListOf("ordered_position", "ordered_sub_position"));
            t8j2.b(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
            t8j2.k("album_id  =  " + i);
            String t8j3 = t8j2.toString();
            Intrinsics.checkNotNullExpressionValue("album.ordered_position  =  anchorPosition.ordered_position AND album.ordered_sub_position  >=  anchorPosition.ordered_sub_position", "toString(...)");
            t8j t8j4 = new t8j();
            t8j4.j(CollectionsKt.mutableListOf("album.album_id", "album.ordered_position", "album.ordered_sub_position"));
            t8j4.b(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
            String d2 = w07.d(t8j3);
            Intrinsics.checkNotNullParameter(d2, "table");
            StringBuilder c2 = t8j4.c();
            c2.append(" INNER JOIN ");
            c2.append(d2);
            Intrinsics.checkNotNullParameter("anchorPosition", "alias");
            t8j4.c().append(" AS ".concat("anchorPosition"));
            t8j4.g(w07.d("album.ordered_position  =  anchorPosition.ordered_position AND album.ordered_sub_position  >=  anchorPosition.ordered_sub_position"));
            t8j4.h("album.ordered_sub_position  ASC");
            return c(t8j4.toString());
        }

        @JvmStatic
        public static LinkedHashMap b(List list, List list2, int i) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(Integer.valueOf(((Number) it.next()).intValue()), Integer.valueOf(i));
                i++;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                com.oplus.gallery.foundation.database.album.entry.a aVar = (com.oplus.gallery.foundation.database.album.entry.a) it2.next();
                if (linkedHashMap.get(Integer.valueOf(aVar.f13970a)) == null) {
                    linkedHashMap.put(Integer.valueOf(aVar.f13970a), Integer.valueOf(i));
                    i++;
                }
            }
            return linkedHashMap;
        }

        @JvmStatic
        public static List c(String str) {
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 4;
            aVar.b = 4;
            aVar.f = str;
            aVar.g = null;
            aVar.h = new vxb();
            return (List) cg2.a(aVar);
        }

        @JvmStatic
        public static boolean d(Map map, int i) {
            boolean z;
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 4;
            for (Map.Entry entry : map.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                int intValue2 = ((Number) entry.getValue()).intValue();
                h6n.a aVar2 = new h6n.a();
                aVar2.f6623a = 4;
                aVar2.b = 1;
                aVar2.g = bic.a("album_id  =  ", intValue);
                aVar2.f = new ckk(i, intValue2);
                aVar2.e.put("no-notify", "0");
                aVar.a(new h6n(aVar2));
            }
            oz1[] a2 = new nz1(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            if (a2.length == 0) {
                z = true;
            } else {
                z = false;
            }
            return !z;
        }

        @JvmStatic
        @WorkerThread
        public static boolean e(List list, int i) {
            Boolean bool;
            ArrayList arrayList;
            com.oplus.gallery.foundation.database.album.entry.a aVar;
            Intrinsics.checkNotNullParameter(list, "updateList");
            try {
                Result.Companion companion = Result.Companion;
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    if (!((HashSet) dm0.f.getValue()).contains(Integer.valueOf(intValue)) && !((HashSet) dm0.g.getValue()).contains(Integer.valueOf(intValue))) {
                        arrayList.add(Integer.valueOf(intValue));
                    }
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                bool = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (arrayList.isEmpty()) {
                kg8.c(ShortcutAlbumSetModel.TAG, 3, b.INSTANCE);
                return false;
            } else if (arrayList.size() == 1 && ((Number) arrayList.get(0)).intValue() == i) {
                kg8.c(ShortcutAlbumSetModel.TAG, 3, new c(i));
                return false;
            } else {
                List a2 = a(i);
                if (a2 != null) {
                    aVar = (com.oplus.gallery.foundation.database.album.entry.a) CollectionsKt.firstOrNull((List<? extends Object>) a2);
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    kg8.c(ShortcutAlbumSetModel.TAG, 3, d.INSTANCE);
                    return false;
                }
                int i2 = aVar.j;
                LinkedHashMap b2 = b(arrayList, a2, aVar.k);
                kg8.c(ShortcutAlbumSetModel.TAG, 3, new e(b2, i2, i));
                bool = Result.m99constructorimpl(Boolean.valueOf(d(b2, i2)));
                Throwable r8 = Result.m102exceptionOrNullimpl(bool);
                if (r8 != null) {
                    kg8.s(ShortcutAlbumSetModel.TAG, 3, r8, null, 8);
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m105isFailureimpl(bool)) {
                    bool = bool2;
                }
                return ((Boolean) bool).booleanValue();
            }
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getShoutCutContentValuesByPathList, pathList is null";
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getShoutCutContentValuesByPathList, album is null";
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $insertCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.IntRef intRef) {
            super(0);
            this.$insertCount = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "moveToShortcutAlbumSet: " + this.$insertCount.element;
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "moveToShortcutAlbumSet: error";
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ List<wmc> $clickedSets;
        final /* synthetic */ List<fue> $pathList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<fue> list, List<wmc> list2) {
            super(0);
            this.$pathList = list;
            this.$clickedSets = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("moveInSidePane pathList.size=");
            nd5.a(this.$pathList, sb, " clickedSets.size=");
            return dic.a(this.$clickedSets, sb);
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $deleteCount;
        final /* synthetic */ boolean $updateMyListResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.IntRef intRef, boolean z) {
            super(0);
            this.$deleteCount = intRef;
            this.$updateMyListResult = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeFromShortcutAlbumSet: " + this.$deleteCount.element + ", myListOk=" + this.$updateMyListResult;
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeFromShortcutAlbumSet: error";
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadShortcutSortList, SORT is not";
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadShortcutSortList, shortcut table is null";
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ CursorIndexOutOfBoundsException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(CursorIndexOutOfBoundsException cursorIndexOutOfBoundsException) {
            super(0);
            this.$e = cursorIndexOutOfBoundsException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadShortcutSortList, catch is " + this.$e.getMessage();
        }
    }

    /* compiled from: ShortcutAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$e, new StringBuilder("loadShortcutSortList, catch is "));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutAlbumSetModel(fue fue, String str, boolean z, Bundle bundle, boolean z2) {
        super(fue, str, z);
        vjk vjk;
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.supportMap = z2;
        wmc mediaSet = getMediaSet();
        if (mediaSet != null) {
            dpc dpc = new dpc(3);
            if (bundle.getBoolean("unsupportOlive")) {
                dpc.b = true;
            }
            if (bundle.getBoolean("unsupportPortraitBlur")) {
                dpc.c = true;
            }
            if (bundle.getBoolean("unsupportDolby")) {
                dpc.d = true;
            }
            mediaSet.d0(dpc);
        }
        wmc mediaSet2 = getMediaSet();
        if (mediaSet2 instanceof vjk) {
            vjk = (vjk) mediaSet2;
        } else {
            vjk = null;
        }
        if (vjk != null) {
            Intrinsics.checkNotNullParameter(this, "mapChecker");
            vjk.u = this;
        }
    }

    private final ContentValues buildShortcutContentValues(int i2, int i3, int i4, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("shortcut_album_id", Integer.valueOf(i2));
        contentValues.put("shortcut_sort", Integer.valueOf(i3));
        contentValues.put("shortcut_flags", Integer.valueOf(i4));
        contentValues.put("shortcut_album_name", str);
        return contentValues;
    }

    @JvmStatic
    private static final List<com.oplus.gallery.foundation.database.album.entry.a> findTargetOrderPositionList(int i2) {
        Companion.getClass();
        return a.a(i2);
    }

    @JvmStatic
    private static final Map<Integer, Integer> generateOrderSubPositionMap(List<Integer> list, List<com.oplus.gallery.foundation.database.album.entry.a> list2, int i2) {
        Companion.getClass();
        return a.b(list, list2, i2);
    }

    @JvmStatic
    private static final List<com.oplus.gallery.foundation.database.album.entry.a> getDbInfo(String str) {
        Companion.getClass();
        return a.c(str);
    }

    private final List<ContentValues> getShoutCutContentValuesByPathList(List<fue> list) {
        shc shc;
        if (list.isEmpty()) {
            kg8.s(TAG, 3, null, b.INSTANCE, 4);
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int queryMaxSort = queryMaxSort() + 1;
        for (fue fue : list) {
            Integer specialAlbumIdWithPath = getSpecialAlbumIdWithPath(fue);
            int i2 = 2;
            if (specialAlbumIdWithPath != null) {
                arrayList.add(buildShortcutContentValues(specialAlbumIdWithPath.intValue(), queryMaxSort, 2, ""));
            } else {
                MediaObject f2 = fue.f();
                if (f2 instanceof shc) {
                    shc = (shc) f2;
                } else {
                    shc = null;
                }
                if (shc != null) {
                    if (((List) dm0.b.getValue()).contains(Integer.valueOf(shc.i0()))) {
                        i2 = 1;
                    }
                    int i0 = shc.i0();
                    String E = shc.E();
                    Intrinsics.checkNotNullExpressionValue(E, "getName(...)");
                    arrayList.add(buildShortcutContentValues(i0, queryMaxSort, i2, E));
                } else {
                    kg8.s(TAG, 3, null, c.INSTANCE, 4);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return arrayList;
    }

    private final Integer getSpecialAlbumIdWithPath(fue fue) {
        String fue2 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        if (Intrinsics.areEqual(fue2, pr4.v)) {
            return Integer.valueOf(pr4.f());
        }
        if (Intrinsics.areEqual(fue2, pr4.s)) {
            return Integer.valueOf(pr4.u());
        }
        return null;
    }

    public static final ContentValues[] moveInShortcutAlbumSet$lambda$8$lambda$6(ContentValues[] contentValuesArr, Void r1) {
        Intrinsics.checkNotNullParameter(contentValuesArr, "$values");
        return contentValuesArr;
    }

    @WorkerThread
    private final int queryMaxSort() {
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.f = new String[]{"shortcut_sort"};
            aVar.b = 7;
            aVar.k = "shortcut_sort DESC ";
            aVar.l = "1";
            aVar.m = new pr7(1);
            Object a2 = new ebi(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            return ((Number) a2).intValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s(TAG, 3, null, new l(c2), 4);
            }
            return 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
        if (r7 == null) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r7 == null) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0041, code lost:
        return java.lang.Integer.valueOf(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Integer queryMaxSort$lambda$11$lambda$10(android.database.Cursor r7) {
        /*
            r0 = 4
            r1 = 0
            r2 = 3
            java.lang.String r3 = "ShortcutAlbumSetModel"
            r4 = 0
            if (r7 == 0) goto L_0x0028
            boolean r5 = r7.moveToNext()     // Catch: CursorIndexOutOfBoundsException -> 0x0026, all -> 0x0024
            if (r5 == 0) goto L_0x0028
            java.lang.String r5 = "shortcut_sort"
            int r5 = r7.getColumnIndex(r5)     // Catch: CursorIndexOutOfBoundsException -> 0x0026, all -> 0x0024
            r6 = -1
            if (r5 <= r6) goto L_0x001e
            int r0 = r7.getInt(r5)     // Catch: CursorIndexOutOfBoundsException -> 0x0026, all -> 0x0024
            r4 = r0
            goto L_0x002d
        L_0x001e:
            com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel$i r5 = com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel.i.INSTANCE     // Catch: CursorIndexOutOfBoundsException -> 0x0026, all -> 0x0024
            com.oplus.aiunit.vision.kg8.s(r3, r2, r1, r5, r0)     // Catch: CursorIndexOutOfBoundsException -> 0x0026, all -> 0x0024
            goto L_0x002d
        L_0x0024:
            r0 = move-exception
            goto L_0x0042
        L_0x0026:
            r5 = move-exception
            goto L_0x0030
        L_0x0028:
            com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel$j r5 = com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel.j.INSTANCE     // Catch: CursorIndexOutOfBoundsException -> 0x0026, all -> 0x0024
            com.oplus.aiunit.vision.kg8.s(r3, r2, r1, r5, r0)     // Catch: CursorIndexOutOfBoundsException -> 0x0026, all -> 0x0024
        L_0x002d:
            if (r7 == 0) goto L_0x003d
            goto L_0x003a
        L_0x0030:
            com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel$k r6 = new com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel$k     // Catch: all -> 0x0024
            r6.<init>(r5)     // Catch: all -> 0x0024
            com.oplus.aiunit.vision.kg8.s(r3, r2, r1, r6, r0)     // Catch: all -> 0x0024
            if (r7 == 0) goto L_0x003d
        L_0x003a:
            r7.close()
        L_0x003d:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            return r7
        L_0x0042:
            if (r7 == 0) goto L_0x0047
            r7.close()
        L_0x0047:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel.queryMaxSort$lambda$11$lambda$10(android.database.Cursor):java.lang.Integer");
    }

    @JvmStatic
    private static final boolean saveOrderToDb(Map<Integer, Integer> map, int i2) {
        Companion.getClass();
        return a.d(map, i2);
    }

    @JvmStatic
    @WorkerThread
    public static final boolean updateListOrder(List<Integer> list, int i2) {
        Companion.getClass();
        return a.e(list, i2);
    }

    public final boolean getSupportMap() {
        return this.supportMap;
    }

    @Override // com.oplus.aiunit.vision.ida
    public boolean isSupportMap() {
        return this.supportMap;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    @WorkerThread
    public void moveInShortcutAlbumSet(List<fue> list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "pathList");
        ContentValues[] contentValuesArr = (ContentValues[]) getShoutCutContentValuesByPathList(list).toArray(new ContentValues[0]);
        Ref.IntRef intRef = new Ref.IntRef();
        try {
            Result.Companion companion = Result.Companion;
            tg2.a aVar = new tg2.a();
            aVar.f6623a = 4;
            aVar.b = 7;
            aVar.f = new bkk(contentValuesArr, 0);
            Integer a2 = new tg2(aVar).a();
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                intRef.element = a2.intValue();
            }
            kg8.c(TAG, 3, new d(intRef));
            if (intRef.element > 0) {
                u7n.b(null, 7, 4);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.s(TAG, 3, null, e.INSTANCE, 4);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveInSidePane(List<fue> list) {
        ArrayList a2 = k90.a(list, "pathList");
        Iterator<T> it = list.iterator();
        while (true) {
            wmc wmc = null;
            if (!it.hasNext()) {
                break;
            }
            MediaObject l2 = j45.l((fue) it.next());
            if (l2 instanceof wmc) {
                wmc = (wmc) l2;
            }
            if (wmc != null) {
                a2.add(wmc);
            }
        }
        kg8.c(TAG, 3, new f(list, a2));
        nmk.f7656a.d(a2);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getContentResolver().notifyChange(j45.f5743a, null);
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    @WorkerThread
    public void moveOutShortcutAlbumSet(List<fue> list) {
        Object obj;
        shc shc;
        Intrinsics.checkNotNullParameter(list, "pathList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            Integer num = null;
            if (!it.hasNext()) {
                break;
            }
            fue fue = (fue) it.next();
            Integer specialAlbumIdWithPath = getSpecialAlbumIdWithPath(fue);
            if (specialAlbumIdWithPath == null) {
                MediaObject f2 = fue.f();
                if (f2 instanceof shc) {
                    shc = (shc) f2;
                } else {
                    shc = null;
                }
                if (shc != null) {
                    num = Integer.valueOf(shc.i0());
                }
            } else {
                num = specialAlbumIdWithPath;
            }
            if (num != null) {
                arrayList.add(num);
            }
        }
        nz1.a aVar = new nz1.a();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) it2.next()).intValue();
            ld5.a aVar2 = new ld5.a();
            aVar2.f6623a = 4;
            aVar2.b = 7;
            aVar2.f = bic.a("shortcut_album_id  =  ", intValue);
            aVar2.e.put("no-notify", "1");
            aVar.a(new ld5(aVar2));
        }
        Ref.IntRef intRef = new Ref.IntRef();
        try {
            Result.Companion companion = Result.Companion;
            aVar.f6623a = 4;
            oz1[] a2 = new nz1(aVar).a();
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                intRef.element = a2.length;
            }
            Companion.getClass();
            kg8.c(TAG, 3, new g(intRef, a.e(arrayList, -1)));
            if (intRef.element > 0) {
                u7n.b(null, 7, 4);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.s(TAG, 3, null, h.INSTANCE, 4);
        }
    }

    @Override // com.oplus.aiunit.vision.apa
    public void updateSafeBoxStatus(boolean z) {
        apa apa;
        wmc mediaSet = getMediaSet();
        if (mediaSet instanceof apa) {
            apa = (apa) mediaSet;
        } else {
            apa = null;
        }
        if (apa != null) {
            apa.updateSafeBoxStatus(z);
        }
    }
}
