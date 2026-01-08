package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.andes.photos.kit.search.db.AndesRoomDatabase;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaDataRepository.kt */
@SourceDebugExtension({"SMAP\nMediaDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDataRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/MediaDataRepository\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,199:1\n17#2,6:200\n17#2,6:206\n*S KotlinDebug\n*F\n+ 1 MediaDataRepository.kt\ncom/oplus/andes/photos/kit/search/db/repository/MediaDataRepository\n*L\n53#1:200,6\n93#1:206,6\n*E\n"})
/* loaded from: classes7.dex */
public final class tjc {

    /* renamed from: a  reason: collision with root package name */
    public final ajc f10377a;

    public tjc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10377a = AndesRoomDatabase.f13208a.b(context).d();
    }

    public final List<gjc> a() {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(this.f10377a.getAll());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            yzb.i("MediaDataRepository", "[getAllEntries] fail", r2);
            obj = CollectionsKt.emptyList();
        }
        List<gjc> list = (List) obj;
        String f = yzb.f(currentTimeMillis);
        int size = list.size();
        yzb.a("MediaDataRepository", "[getAllEntries] finish, " + f + ", entries.size: " + size);
        return list;
    }
}
