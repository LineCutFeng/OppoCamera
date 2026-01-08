package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class mt2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $isEntranceShow;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mt2(boolean z) {
        super(0);
        this.$isEntranceShow = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        Object obj2;
        a aVar;
        ys2 ys2 = ys2.f12691a;
        int w = pr4.w();
        ys2.getClass();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar2 = new ebi.a();
            aVar2.f6623a = 4;
            aVar2.b = 1;
            aVar2.g = "album_id = " + w;
            aVar2.f = ys2.i;
            aVar2.m = new qf0();
            List list = (List) new ebi(aVar2).a();
            if (list != null) {
                Intrinsics.checkNotNull(list);
                aVar = (a) CollectionsKt.firstOrNull((List<? extends Object>) list);
            } else {
                aVar = null;
            }
            obj = Result.m99constructorimpl(aVar);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.m("CacheAlbumHelper", 3, r5, ct2.INSTANCE);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        a aVar3 = (a) obj;
        if (aVar3 != null) {
            boolean z = this.$isEntranceShow;
            ys2 ys22 = ys2.f12691a;
            int i = aVar3.d;
            ys22.getClass();
            int i2 = i & 4;
            boolean z2 = false;
            boolean z3 = i2 == 4;
            if (z && !z3) {
                ys2.m(pr4.y(), CollectionsKt.listOf(new a(pr4.w(), 0, null, "/.CloudShareAlbumSet")), true, true);
            }
            if (!z) {
                int i3 = aVar3.d;
                if ((i3 & 4) == 4) {
                    z2 = true;
                }
                if (z2) {
                    int i4 = i3 & -5;
                    int i5 = aVar3.f13970a;
                    try {
                        h6n.a aVar4 = new h6n.a();
                        aVar4.f6623a = 4;
                        aVar4.b = 1;
                        aVar4.g = "album_id = " + i5;
                        aVar4.f = new s7a(i4) { // from class: com.oplus.aiunit.vision.vs2

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ int f11391a;

                            {
                                this.f11391a = r1;
                            }

                            @Override // com.oplus.aiunit.vision.s7a
                            public final Object convert(Object obj3) {
                                Void r2 = (Void) obj3;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(Downloads.Impl.COLUMN_FLAGS, Integer.valueOf(this.f11391a));
                                return contentValues;
                            }
                        };
                        aVar4.e.put("no-notify", "1");
                        kg8.c("CacheAlbumHelper", 3, new nt2(i5, i4, new h6n(aVar4).a()));
                        obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable r11 = Result.m102exceptionOrNullimpl(obj2);
                    if (r11 != null) {
                        kg8.m("CacheAlbumHelper", 3, r11, ot2.INSTANCE);
                    }
                }
            }
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/shared_album_switch"), (ContentObserver) null, 32768);
        }
    }
}
