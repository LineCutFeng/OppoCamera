package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditOpType;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutMyAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditTitleAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditShortcutOpHelper.kt */
@SourceDebugExtension({"SMAP\nEditShortcutOpHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutOpHelper.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewmodel/helper/EditShortcutOpHelper\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1000:1\n18#2,4:1001\n50#2,7:1005\n1864#3,3:1012\n1855#3,2:1017\n1855#3,2:1019\n350#3,7:1022\n215#4,2:1015\n215#4,2:1029\n215#4,2:1031\n1#5:1021\n*S KotlinDebug\n*F\n+ 1 EditShortcutOpHelper.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewmodel/helper/EditShortcutOpHelper\n*L\n465#1:1001,4\n465#1:1005,7\n615#1:1012,3\n645#1:1017,2\n656#1:1019,2\n881#1:1022,7\n622#1:1015,2\n923#1:1029,2\n951#1:1031,2\n*E\n"})
/* loaded from: classes8.dex */
public final class k66 {
    public static final List<EditGroupType> h = CollectionsKt.mutableListOf(EditGroupType.Shortcut, EditGroupType.My, EditGroupType.MediaType, EditGroupType.More);

    /* renamed from: a */
    public final Function1<AlbumViewData, Unit> f6172a;
    public final o26 b;
    public final Function1<AlbumViewData, EditGroupType> c;
    public final Function1<EditGroupType, List<AlbumViewData>> d;
    public final Function0<Unit> e;
    public final Map<Integer, v76> f = Collections.synchronizedMap(new LinkedHashMap());
    public int g;

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6173a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[EditGroupType.values().length];
            try {
                iArr[EditGroupType.Shortcut.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditGroupType.My.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EditGroupType.MediaType.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EditGroupType.More.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f6173a = iArr;
            int[] iArr2 = new int[EditOpType.values().length];
            try {
                iArr2[EditOpType.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EditOpType.Move.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EditOpType.Remove.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $albumId;
        final /* synthetic */ EditOpType $nowEditType;
        final /* synthetic */ int $toIndex;
        final /* synthetic */ k66 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, EditOpType editOpType, int i2, k66 k66) {
            super(0);
            this.$toIndex = i;
            this.$nowEditType = editOpType;
            this.$albumId = i2;
            this.this$0 = k66;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "index=" + this.$toIndex + ", type=" + this.$nowEditType + ", albumId=" + this.$albumId + ", map=" + this.this$0.f;
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ EditGroupType $clickType;
        final /* synthetic */ int $index;
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditGroupType editGroupType, int i, AlbumViewData albumViewData) {
            super(0);
            this.$clickType = editGroupType;
            this.$index = i;
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "remove shortcut, type=" + this.$clickType + ", index=" + this.$index + ", viewData=" + this.$viewData;
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addToShortcut fail, viewDataMap is null";
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeShortcutByFooter, can not find target item";
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AlbumViewData albumViewData) {
            super(0);
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeShortcutByFooter, can not remove data: " + this.$viewData;
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Boolean> {
        final /* synthetic */ AlbumViewData $viewData;

        /* compiled from: EditShortcutOpHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<AlbumViewData, Boolean> {
            final /* synthetic */ AlbumViewData $viewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumViewData albumViewData) {
                super(1);
                this.$viewData = albumViewData;
            }

            public final Boolean invoke(AlbumViewData albumViewData) {
                return Boolean.valueOf(this.$viewData.getAlbumId() == albumViewData.getAlbumId());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(AlbumViewData albumViewData) {
            super(1);
            this.$viewData = albumViewData;
        }

        public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
            Intrinsics.checkNotNullParameter(function1, "$tmp0");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        public final Boolean invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
            Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "it");
            return Boolean.valueOf(copyOnWriteArrayList.removeIf(new iv8(new a(this.$viewData), 1)));
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AlbumViewData albumViewData) {
            super(0);
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeShortcutDirectly, not find shortcut data in other list. name is " + this.$viewData.getTitle();
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ k66 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(k66 k66) {
            super(0);
            this.this$0 = k66;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeShortcut, moveShortcutToMyList, ++, oldAnchorIndex=" + this.this$0.g;
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(AlbumViewData albumViewData) {
            super(0);
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeShortcutDirectly, can not remove data: " + this.$viewData;
        }
    }

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Boolean> {
        final /* synthetic */ AlbumViewData $viewData;

        /* compiled from: EditShortcutOpHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<AlbumViewData, Boolean> {
            final /* synthetic */ AlbumViewData $viewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumViewData albumViewData) {
                super(1);
                this.$viewData = albumViewData;
            }

            public final Boolean invoke(AlbumViewData albumViewData) {
                boolean z = false;
                if (albumViewData != null && this.$viewData.getAlbumId() == albumViewData.getAlbumId()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(AlbumViewData albumViewData) {
            super(1);
            this.$viewData = albumViewData;
        }

        public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
            Intrinsics.checkNotNullParameter(function1, "$tmp0");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        public final Boolean invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
            Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "list");
            return Boolean.valueOf(copyOnWriteArrayList.removeIf(new kv8(new a(this.$viewData), 1)));
        }
    }

    public k66(z46 z46, o26 o26, d56 d56, e56 e56, f56 f56) {
        Intrinsics.checkNotNullParameter(z46, "onCreateThumbTask");
        Intrinsics.checkNotNullParameter(o26, "listOperation");
        Intrinsics.checkNotNullParameter(d56, "findShortcutOriginalGroupType");
        Intrinsics.checkNotNullParameter(e56, "findReadOnlyListByType");
        Intrinsics.checkNotNullParameter(f56, "onChangeStateFinish");
        this.f6172a = z46;
        this.b = o26;
        this.c = d56;
        this.d = e56;
        this.e = f56;
    }

    public static EditTitleAlbumViewData a(String str, boolean z, int i2, EditGroupType editGroupType) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        EditTitleAlbumViewData editTitleAlbumViewData = new EditTitleAlbumViewData(z, null, 2, null);
        editTitleAlbumViewData.setTitle(str);
        editTitleAlbumViewData.setPosition(i2);
        editTitleAlbumViewData.setSupportedAbilities(new Bundle());
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        Bundle supportedAbilities = editTitleAlbumViewData.getSupportedAbilities();
        if (supportedAbilities != null) {
            supportedAbilities.putString(AlbumViewData.SUPPORT_GROUP_TYPE, editGroupType.name());
        }
        return editTitleAlbumViewData;
    }

    public static void b(Integer num, List list, ArrayList arrayList, List list2, v76 v76) {
        boolean z;
        boolean z2;
        EditShortcutAlbumViewData editShortcutAlbumViewData = v76.b;
        boolean z3 = true;
        if (num == null) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AlbumViewData) next).getAlbumId() == editShortcutAlbumViewData.getAlbumId()) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    obj = next;
                    break;
                }
            }
            obj = (AlbumViewData) obj;
        }
        if (obj == null) {
            z3 = false;
        }
        if (z && !z3) {
            arrayList.add(Integer.valueOf(editShortcutAlbumViewData.getAlbumId()));
            kg8.c("EditShortcutOperationHelper", 3, new y66(editShortcutAlbumViewData));
        } else if (z) {
            int i2 = v76.f11123a;
            if (i2 >= list2.size()) {
                list2.add(editShortcutAlbumViewData);
            } else {
                list2.add(i2, editShortcutAlbumViewData);
            }
        }
    }

    public static qlc c(AlbumViewData albumViewData) {
        if (albumViewData instanceof EditShortcutAlbumViewData) {
            return ((EditShortcutAlbumViewData) albumViewData).getCoverMediaItem();
        }
        if (albumViewData instanceof EditShortcutMyAlbumViewData) {
            return ((EditShortcutMyAlbumViewData) albumViewData).getCoverMediaItem();
        }
        if (albumViewData instanceof MediaAlbumViewData) {
            return ((MediaAlbumViewData) albumViewData).getCoverMediaItem();
        }
        return null;
    }

    public static String d(Context context, EditGroupType editGroupType) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        if (context == null) {
            return null;
        }
        int i2 = a.f6173a[editGroupType.ordinal()];
        if (i2 == 2) {
            return context.getString(R$string.model_title_more_album);
        }
        if (i2 == 3) {
            return context.getString(R$string.common_title_mediatype);
        }
        if (i2 != 4) {
            return null;
        }
        return context.getString(R$string.album_group_more_project);
    }

    public static void e(LinkedHashMap linkedHashMap, v76 v76, EditGroupType editGroupType) {
        boolean z;
        boolean z2;
        int albumId = v76.b.getAlbumId();
        List list = (List) linkedHashMap.get(editGroupType);
        List list2 = list;
        boolean z3 = false;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.s("EditShortcutOperationHelper", 3, null, new z66(editGroupType), 4);
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((AlbumViewData) it.next()).getAlbumId() == albumId) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            kg8.s("EditShortcutOperationHelper", 3, null, new a76(albumId, editGroupType), 4);
            return;
        }
        AlbumViewData copy = ((AlbumViewData) list.get(i2)).copy();
        if (v76.c != EditOpType.Remove) {
            z3 = true;
        }
        x76.j(copy, editGroupType, z3);
        list.set(i2, copy);
    }

    public static void f(LinkedHashMap linkedHashMap, ArrayList arrayList, Integer num, v76 v76, EditGroupType editGroupType) {
        boolean z;
        Object obj;
        boolean z2;
        List list = (List) linkedHashMap.get(EditGroupType.Shortcut);
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.s("EditShortcutOperationHelper", 3, null, d76.INSTANCE, 4);
            return;
        }
        int i2 = v76.f11123a;
        List list3 = (List) linkedHashMap.get(editGroupType);
        int i3 = a.b[v76.c.ordinal()];
        if (i3 != 1) {
            EditShortcutAlbumViewData editShortcutAlbumViewData = v76.b;
            if (i3 != 2) {
                kg8.s("EditShortcutOperationHelper", 3, null, new e76(CollectionsKt.removeAll(list, (Function1) new f76(editShortcutAlbumViewData)), editShortcutAlbumViewData), 4);
            } else if (num == null) {
                b(null, list3, arrayList, list, v76);
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((AlbumViewData) obj).getAlbumId() == editShortcutAlbumViewData.getAlbumId()) {
                        z2 = true;
                        continue;
                    } else {
                        z2 = false;
                        continue;
                    }
                    if (z2) {
                        break;
                    }
                }
                AlbumViewData albumViewData = (AlbumViewData) obj;
                if (!(albumViewData instanceof EditShortcutAlbumViewData)) {
                    kg8.s("EditShortcutOperationHelper", 3, null, new l76(albumViewData), 4);
                    return;
                }
                list.remove(albumViewData);
                if (!(albumViewData == null || editShortcutAlbumViewData == null)) {
                    if (albumViewData.getSupportedAbilities() == null) {
                        albumViewData.setSupportedAbilities(new Bundle());
                    }
                    x76.j(albumViewData, x76.f(EditGroupType.Shortcut, editShortcutAlbumViewData), x76.h(editShortcutAlbumViewData));
                }
                if (i2 >= list.size()) {
                    list.add(albumViewData);
                } else {
                    list.add(i2, albumViewData);
                }
            }
        } else {
            b(num, list3, arrayList, list, v76);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0093, code lost:
        if (r6 < r8) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0095, code lost:
        if (r6 >= r11) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0097, code lost:
        r2.f11123a = r6 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(int r8, com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData r9, com.oplus.gallery.albumsetpage.shortcutedit.bean.EditOpType r10, int r11) {
        /*
            r7 = this;
            java.lang.String r0 = "nowEditType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r9 != 0) goto L_0x0009
            return
        L_0x0009:
            int r0 = r9.getAlbumId()
            int[] r1 = com.oplus.aiunit.vision.k66.a.b
            int r2 = r10.ordinal()
            r1 = r1[r2]
            r2 = 2
            r3 = 3
            java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.v76> r4 = r7.f
            java.lang.String r5 = "userOpMapForShortcut"
            if (r1 == r2) goto L_0x0067
            if (r1 == r3) goto L_0x0031
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            com.oplus.aiunit.vision.v76 r1 = new com.oplus.aiunit.vision.v76
            r1.<init>(r8, r9, r10)
            r4.put(r11, r1)
            goto L_0x00ab
        L_0x0031:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.util.Set r11 = r4.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x003c:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x0057
            java.lang.Object r1 = r11.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.v76 r1 = (com.oplus.aiunit.vision.v76) r1
            int r2 = r1.f11123a
            if (r2 <= r8) goto L_0x003c
            int r2 = r2 + -1
            r1.f11123a = r2
            goto L_0x003c
        L_0x0057:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            com.oplus.aiunit.vision.v76 r1 = new com.oplus.aiunit.vision.v76
            r1.<init>(r8, r9, r10)
            r4.put(r11, r1)
            goto L_0x00ab
        L_0x0067:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.util.Set r1 = r4.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0072:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x009c
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.oplus.aiunit.vision.v76 r2 = (com.oplus.aiunit.vision.v76) r2
            int r6 = r2.f11123a
            if (r11 >= r8) goto L_0x0091
            if (r6 <= r11) goto L_0x0091
            if (r6 > r8) goto L_0x0091
            int r6 = r6 + -1
            r2.f11123a = r6
            goto L_0x0072
        L_0x0091:
            if (r11 <= r8) goto L_0x0072
            if (r6 < r8) goto L_0x0072
            if (r6 >= r11) goto L_0x0072
            int r6 = r6 + 1
            r2.f11123a = r6
            goto L_0x0072
        L_0x009c:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            com.oplus.aiunit.vision.v76 r1 = new com.oplus.aiunit.vision.v76
            r1.<init>(r8, r9, r10)
            r4.put(r11, r1)
        L_0x00ab:
            com.oplus.aiunit.vision.k66$b r9 = new com.oplus.aiunit.vision.k66$b
            r9.<init>(r8, r10, r0, r7)
            java.lang.String r7 = "EditShortcutOperationHelper"
            com.oplus.aiunit.vision.kg8.c(r7, r3, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k66.g(int, com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData, com.oplus.gallery.albumsetpage.shortcutedit.bean.EditOpType, int):void");
    }

    public final boolean h(Context context, EditGroupType editGroupType, int i2, AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(editGroupType, "clickType");
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        kg8.c("EditShortcutOperationHelper", 3, new c(editGroupType, i2, albumViewData));
        try {
            Result.Companion companion = Result.Companion;
            if (a.f6173a[editGroupType.ordinal()] == 1) {
                return j(context, i2, albumViewData);
            }
            return i(albumViewData);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 == null) {
                return false;
            }
            kg8.s("EditShortcutOperationHelper", 3, c2, null, 8);
            return false;
        }
    }

    public final boolean i(AlbumViewData albumViewData) {
        boolean z;
        AlbumViewData albumViewData2;
        List<AlbumViewData> invoke = this.d.invoke(EditGroupType.Shortcut);
        List<AlbumViewData> list = invoke;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.s("EditShortcutOperationHelper", 3, null, d.INSTANCE, 4);
            return false;
        }
        int size = invoke.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                albumViewData2 = null;
                i2 = -1;
                break;
            }
            albumViewData2 = invoke.get(i2);
            if (albumViewData.getAlbumId() == albumViewData2.getAlbumId()) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            kg8.s("EditShortcutOperationHelper", 3, null, e.INSTANCE, 4);
            return false;
        } else if (!this.b.b.invoke(EditGroupType.Shortcut, new g(albumViewData)).booleanValue()) {
            kg8.s("EditShortcutOperationHelper", 3, null, new f(albumViewData), 4);
            return false;
        } else {
            if (albumViewData2 instanceof EditShortcutAlbumViewData) {
                g(i2, (EditShortcutAlbumViewData) albumViewData2, EditOpType.Remove, 0);
            }
            this.e.invoke();
            return true;
        }
    }

    public final boolean j(Context context, int i2, AlbumViewData albumViewData) {
        boolean z;
        Bundle bundle;
        EditGroupType editGroupType = x76.f(EditGroupType.Shortcut, albumViewData);
        EditGroupType editGroupType2 = EditGroupType.Shortcut;
        if (editGroupType == editGroupType2) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (editGroupType = this.c.invoke(albumViewData)) != null) {
            EditGroupType editGroupType3 = EditGroupType.My;
            o26 o26 = this.b;
            if (editGroupType == editGroupType3) {
                EditShortcutMyAlbumViewData editShortcutMyAlbumViewData = new EditShortcutMyAlbumViewData(c(albumViewData), albumViewData);
                Bundle supportedAbilities = albumViewData.getSupportedAbilities();
                if (supportedAbilities != null) {
                    bundle = supportedAbilities.deepCopy();
                } else {
                    bundle = null;
                }
                editShortcutMyAlbumViewData.setSupportedAbilities(bundle);
                x76.j(editShortcutMyAlbumViewData, editGroupType, false);
                o26.f7874a.invoke(editGroupType, new j76(this, context, editGroupType, editShortcutMyAlbumViewData));
                List<AlbumViewData> invoke = this.d.invoke(editGroupType);
                if (invoke != null) {
                    kg8.s("EditShortcutOperationHelper", 3, null, new i(this), 4);
                    if (invoke.size() > 2) {
                        this.g++;
                    }
                }
            }
            if (!o26.b.invoke(editGroupType2, new k(albumViewData)).booleanValue()) {
                kg8.s("EditShortcutOperationHelper", 3, null, new j(albumViewData), 4);
                return false;
            }
            if (albumViewData instanceof EditShortcutAlbumViewData) {
                g(i2, (EditShortcutAlbumViewData) albumViewData, EditOpType.Remove, 0);
            }
            this.e.invoke();
            return true;
        }
        kg8.s("EditShortcutOperationHelper", 3, null, new h(albumViewData), 4);
        return false;
    }
}
