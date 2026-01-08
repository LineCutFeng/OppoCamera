package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerBackupRestore.kt */
@SourceDebugExtension({"SMAP\nStickerBackupRestore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerBackupRestore.kt\ncom/oplus/gallery/pictureeditorpage/br/StickerBackupRestore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n1549#2:151\n1620#2,3:152\n1549#2:155\n1620#2,3:156\n766#2:159\n857#2,2:160\n*S KotlinDebug\n*F\n+ 1 StickerBackupRestore.kt\ncom/oplus/gallery/pictureeditorpage/br/StickerBackupRestore\n*L\n76#1:151\n76#1:152,3\n106#1:155\n106#1:156,3\n118#1:159\n118#1:160,2\n*E\n"})
/* loaded from: classes10.dex */
public final class n9l {

    /* renamed from: a  reason: collision with root package name */
    public static final n9l f7499a = new n9l();

    /* compiled from: StickerBackupRestore.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @SerializedName("os_version")

        /* renamed from: a  reason: collision with root package name */
        private int f7500a;
        @SerializedName("db_version")
        private int b;
        @SerializedName("br_min_support_version")
        private int c;
        @SerializedName("app_version_name")
        private String d = "";
        @SerializedName("app_version_code")
        private long e;
        @SerializedName("custom_sticker_list")
        private List<StickerItem> f;

        public final int a() {
            return this.c;
        }

        public final List<StickerItem> b() {
            return this.f;
        }

        public final void c(long j) {
            this.e = j;
        }

        public final void d(String str) {
            this.d = str;
        }

        public final void e() {
            this.c = 4;
        }

        public final void f(List<StickerItem> list) {
            this.f = list;
        }

        public final void g(int i) {
            this.b = i;
        }

        public final void h(int i) {
            this.f7500a = i;
        }
    }

    /* compiled from: StickerBackupRestore.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[restoreStickerSet] restore db fail e = " + this.$it;
        }
    }

    public static void a(Context context, List list) {
        StickerDatabase.Companion companion = StickerDatabase.f15028a;
        y9l d = companion.a(context).d();
        q9l c = companion.a(context).c();
        Intrinsics.checkNotNullParameter(d, "stickerItemDao");
        Intrinsics.checkNotNullParameter(c, "stickerCategoryDao");
        List<StickerItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (StickerItem stickerItem : list2) {
            StickerItem stickerItem2 = new StickerItem();
            stickerItem2.setStickerCategoryId(stickerItem.getStickerCategoryId());
            stickerItem2.setRequestTime(stickerItem.getRequestTime());
            stickerItem2.setFilePath(stickerItem.getFilePath());
            stickerItem2.setFileMd5(stickerItem.getFileMd5());
            stickerItem2.setThumbnailPath(stickerItem.getThumbnailPath());
            stickerItem2.setDisplayName(stickerItem.getDisplayName());
            stickerItem2.setBuildIn(stickerItem.getBuildIn());
            arrayList.add(stickerItem2);
        }
        Intrinsics.checkNotNullParameter(arrayList, "stickers");
        d.c(arrayList);
    }

    public static boolean b(Context context, List list) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "migrateStickers");
        try {
            Result.Companion companion = Result.Companion;
            a(context, list);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 == null) {
            return true;
        }
        kg8.u("StickerBackupRestore", null, new b(r2), 2);
        return false;
    }
}
