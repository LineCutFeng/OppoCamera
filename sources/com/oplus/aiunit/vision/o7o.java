package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XqipCacheKeyConvert.kt */
/* loaded from: classes8.dex */
public final class o7o implements s7a<Cursor, List<? extends a>> {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f7929a = {"_id", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "month", "orientation", "media_type", "crop_rect"};

    /* compiled from: XqipCacheKeyConvert.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f7930a;
        public final long b;
        public final long c;
        public final int d;
        public final int e;
        public final int f;
        public final String g;

        public a(String str, long j, long j2, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(str, "cropRectSet");
            this.f7930a = i;
            this.b = j;
            this.c = j2;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = str;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f7930a == (aVar = (a) obj).f7930a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && Intrinsics.areEqual(this.g, aVar.g)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.g.hashCode() + l65.a(this.f, l65.a(this.e, l65.a(this.d, u8b.a(this.c, u8b.a(this.b, Integer.hashCode(this.f7930a) * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("XqipCacheKey(id=");
            sb.append(this.f7930a);
            sb.append(", size=");
            sb.append(this.b);
            sb.append(", dateModified=");
            sb.append(this.c);
            sb.append(", month=");
            sb.append(this.d);
            sb.append(", orientation=");
            sb.append(this.e);
            sb.append(", mediaType=");
            sb.append(this.f);
            sb.append(", cropRectSet=");
            return q15.a(sb, this.g, ')');
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<? extends a> convert(Cursor cursor) {
        Object obj;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor2 != null && cursor2.getCount() > 0) {
            while (cursor2.moveToNext()) {
                int i = cursor2.getInt(0);
                long j = cursor2.getLong(1);
                long j2 = cursor2.getLong(2);
                int i2 = cursor2.getInt(3);
                int i3 = cursor2.getInt(4);
                int i4 = cursor2.getInt(5);
                String string = cursor2.getString(6);
                if (string == null) {
                    string = "";
                } else {
                    Intrinsics.checkNotNull(string);
                }
                arrayList.add(new a(string, j, j2, i, i2, i3, i4));
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r13 = Result.m102exceptionOrNullimpl(obj);
            if (r13 != null) {
                kg8.o("XqipCacheKeyConvert", "convert error", r13);
            }
            return arrayList;
        }
        kg8.K("XqipCacheKeyConvert", "convert cursor is empty!", null);
        return arrayList;
    }
}
