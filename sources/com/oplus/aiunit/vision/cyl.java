package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextTranslateStorage.kt */
@SourceDebugExtension({"SMAP\nTextTranslateStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextTranslateStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/TextTranslateStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1726#2,3:96\n*S KotlinDebug\n*F\n+ 1 TextTranslateStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/TextTranslateStorage\n*L\n66#1:96,3\n*E\n"})
/* loaded from: classes11.dex */
public final class cyl extends cv1<TextTranslateItem> {

    /* renamed from: a  reason: collision with root package name */
    public final yxl f3049a;

    /* compiled from: TextTranslateStorage.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<String, Cursor> {
        final /* synthetic */ cyl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cyl cyl) {
            super(1);
            this.this$0 = cyl;
        }

        public final Cursor invoke(String str) {
            Object obj;
            Intrinsics.checkNotNullParameter(str, "where");
            cyl cyl = this.this$0;
            Cursor cursor = null;
            try {
                Result.Companion companion = Result.Companion;
                yxl yxl = cyl.f3049a;
                SupportSQLiteQuery create = SupportSQLiteQueryBuilder.builder("text_translate").columns(new String[]{"language_code", "language_text"}).selection(str, null).create();
                Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                obj = Result.m99constructorimpl(yxl.query(create));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                v83.f("getText e:", r6, "TextTranslateStorage", 3, null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                cursor = obj;
            }
            return cursor;
        }
    }

    public cyl() {
        yxl g = gxi.a().f4832a.g();
        Intrinsics.checkNotNullExpressionValue(g, "getTextTranslateDao(...)");
        this.f3049a = g;
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.resource.room.bean.Item' to match base method */
    @Override // com.oplus.aiunit.vision.cv1
    public final TextTranslateItem b(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        return null;
    }

    @Override // com.oplus.aiunit.vision.cv1
    public final List<TextTranslateItem> c() {
        return new ArrayList();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.resource.room.bean.Item] */
    @Override // com.oplus.aiunit.vision.cv1
    public final long d(TextTranslateItem textTranslateItem) {
        Intrinsics.checkNotNullParameter(textTranslateItem, MapController.ITEM_LAYER_TAG);
        return -1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem>] */
    @Override // com.oplus.aiunit.vision.cv1
    public final boolean e(List<? extends TextTranslateItem> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "items");
        try {
            Result.Companion companion = Result.Companion;
            List<Long> b = this.f3049a.b(list);
            if (!(b instanceof Collection) || !b.isEmpty()) {
                for (Number number : b) {
                    if (number.longValue() != -1) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (!z) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                v83.f("save e:", c, "TextTranslateStorage", 3, null);
            }
            return false;
        }
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.f3049a.a(str);
    }

    public final String g(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        return g1b.b(str, "text_id", "language_code", "language_text", new a(this));
    }
}
